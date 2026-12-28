// Fabric nodes (versions/<minecraft>-fabric): Fabric Loom through loom-back-compat, which picks the remapping Loom for
// obfuscated versions (1.21.x) and the plain one for 26.x. The shared code plus the Fabric layer (package fabric) and
// the stand-ins for NeoForge's item handlers, registers and config (package platform).
import java.text.SimpleDateFormat
import java.util.Date

plugins {
	id("dev.kikugie.loom-back-compat")
}

fun prop(name: String) = property(name).toString()
fun flag(name: String) = providers.gradleProperty(name).getOrElse("false").toBoolean()

val modern = sc.current.parsed >= "26"
// 26.x renamed ResourceLocation to Identifier (the source is written for 1.21.1)
sc.replacements.string(modern) { replace("ResourceLocation", "Identifier") }
// 26.4 only moved or renamed these; what it reworked is under "//? if >=26.4" in the code
sc.replacements.string(sc.current.parsed >= "26.4") {
	replace("net.minecraft.client.renderer.RenderPipelines", "net.minecraft.client.renderer.pipeline.RenderPipelines")
	replace("RenderPipelines.GUI_TEXTURED", "GuiPipeline.TEXTURED")
	replace("net.minecraft.core.HolderLookup", "net.minecraft.core.HolderGetter")
	replace("HolderLookup.Provider", "HolderGetter.Provider")
	replace("net.minecraft.world.level.block.SoundType", "net.minecraft.world.level.block.sounds.BlockSoundSets")
	replace("(SoundType.", "(BlockSoundSets.")
	replace("Mth.clamp(", "Math.clamp(")
}
// NeoForge's item handlers, registers and config have stand-ins of the same shape here
sc.replacements.string(true) {
	replace("net.neoforged.neoforge.items.", "com.colossalfurnaces.platform.items.")
	replace("net.neoforged.neoforge.registries.", "com.colossalfurnaces.platform.registries.")
	replace("net.neoforged.neoforge.common.ModConfigSpec", "com.colossalfurnaces.platform.config.ModConfigSpec")
	// The game tests' item access: stand-ins of NeoForge's transfer classes over Fabric's (fabric/gametest)
	replace("net.neoforged.neoforge.transfer.ResourceHandler", "com.colossalfurnaces.fabric.gametest.ResourceHandler")
	replace("net.neoforged.neoforge.transfer.item.ItemResource", "com.colossalfurnaces.fabric.gametest.ItemResource")
	replace("net.neoforged.neoforge.transfer.transaction.Transaction", "com.colossalfurnaces.fabric.gametest.Transaction")
}

val modId = prop("mod.id")
version = prop("mod.version")
group = prop("mod.group")
base.archivesName = "$modId-fabric-${sc.current.version}"
java.toolchain.languageVersion = JavaLanguageVersion.of(prop("java").toInt())

repositories {
	maven("https://maven.parchmentmc.org") { name = "ParchmentMC" }
}

sourceSets.main {
	java {
		exclude("com/colossalfurnaces/neoforge/**", "com/colossalfurnaces/forge/**",
			"com/colossalfurnaces/util/LegacyItemHandlerAdapter.java")
		// 26.3 made fuel an item component
		if (sc.current.parsed < "26.3") exclude("com/colossalfurnaces/util/CookingFuels.java")
		// The game tests' registry mixin is for 26.x, where Fabric finds only annotated test methods
		if (!modern) exclude("com/colossalfurnaces/fabric/mixin/**")
	}
	resources {
		srcDir(rootProject.file("src/variants/${prop("era")}/resources"))
		exclude("META-INF/neoforge.mods.toml", "META-INF/mods.toml", "pack.mcmeta")
		// The flame particle's constructor opened: an access widener before 26.x, a class tweaker on 26.x
		exclude(if (modern) "colossalfurnaces.accesswidener" else "colossalfurnaces.classtweaker")
		if (!modern) exclude("colossalfurnaces.fabric26.mixins.json")
	}
}

dependencies {
	minecraft("com.mojang:minecraft:${prop("deps.minecraft")}")
	if (!modern) {
		mappings(loom.layered {
			officialMojangMappings()
			if (hasProperty("deps.parchment")) {
				val (mc, ver) = prop("deps.parchment").split(':')
				parchment("org.parchmentmc.data:parchment-$mc:$ver@zip")
			}
		})
	}
	// -Pfabric_floor=true runs dev on the oldest loader and Fabric API players may have, to check the floors hold
	val floor = flag("fabric_floor")
	modImplementation("net.fabricmc:fabric-loader:${prop(if (floor) "deps.fabric_loader_floor" else "deps.fabric_loader")}")
	// Compiled against the oldest Fabric API players may run (the floor in fabric.mod.json), run on the newest
	modCompileOnly("net.fabricmc.fabric-api:fabric-api:${prop("deps.fabric_api_floor")}")
	modRuntimeOnly("net.fabricmc.fabric-api:fabric-api:${prop(if (floor) "deps.fabric_api_floor" else "deps.fabric_api")}")
}

val accessFile = if (modern) "colossalfurnaces.classtweaker" else "colossalfurnaces.accesswidener"

loom {
	accessWidenerPath = rootProject.file("src/main/resources/$accessFile")
	runs {
		named("client") {
			val (w, h) = providers.gradleProperty("window").getOrElse("1280x720").split("x")
			programArgs("--width", w, "--height", h)
			providers.gradleProperty("quickplay").orNull?.let { programArgs("--quickPlaySingleplayer", it) }
			providers.gradleProperty("quickplay_server").orNull?.let { programArgs("--quickPlayMultiplayer", it) }
			// -Pdev_player=<name> plays as someone else (a second client for multiplayer checks), in its own folder
			providers.gradleProperty("dev_player").orNull?.let { programArgs("--username", it); runDir("run-$it") }
		}
		named("server") { runDir("run-server") }
		// Fabric's game test server: every test, then exit with the result
		register("gameTestServer") {
			server()
			name("Game Test Server")
			runDir("run-gametest")
			vmArg("-Dfabric-api.gametest")
			vmArg("-Dfabric-api.gametest.report-file=${project.layout.buildDirectory.file("gametest-report.xml").get().asFile}")
		}
	}
}

tasks.processResources {
	val props = mapOf(
		"mod_id" to modId, "mod_name" to prop("mod.name"), "mod_version" to version.toString(), "mod_license" to prop("mod.license"),
		"mod_authors" to prop("mod.authors"), "mod_description" to prop("mod.description"),
		"minecraft_range" to prop("deps.minecraft_range"), "fabric_loader" to prop("deps.fabric_loader_floor"),
		"fabric_api" to prop("deps.fabric_api_floor"), "java" to prop("java"), "access_file" to accessFile
	)
	inputs.properties(props)
	filesMatching("fabric.mod.json") {
		expand(props)
		// 26.x: the tests come from the registry mixin, not Fabric's annotation scan of the test class
		if (modern) filter { line -> when {
			line.contains("\"fabric-gametest\"") -> ""
			line.contains("\"client\": [") -> line.trimEnd().removeSuffix(",")
			line.contains("\"accessWidener\"") -> "$line\n\t\"mixins\": [\"colossalfurnaces.fabric26.mixins.json\"],"
			else -> line
		} }
	}
	dependsOn("stonecutterGenerate")
}

tasks.withType<JavaCompile>().configureEach {
	options.encoding = "UTF-8"
	options.release = prop("java").toInt()
}

tasks.withType<Jar>().configureEach {
	from(rootProject.file("LICENSE")) { into("META-INF") }
}

tasks.jar {
	manifest.attributes(
		"Specification-Title" to modId, "Specification-Vendor" to prop("mod.authors"), "Specification-Version" to "1",
		"Implementation-Title" to project.name, "Implementation-Version" to version, "Implementation-Vendor" to prop("mod.authors"),
		"Implementation-Timestamp" to SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ").format(Date())
	)
}

// Game tests start from a fresh world: items dropped by earlier runs were counted by the drop tests
tasks.matching { it.name == "runGameTestServer" }.configureEach {
	doFirst { listOf("world", "gametestserver").forEach { delete(file("run-gametest/$it")) } }
}

// Developer additions kept outside this repository: -Pcolossalfurnaces_dev_extras=<folder> (empty: none)
providers.gradleProperty("colossalfurnaces_dev_extras").orNull?.takeIf { it.isNotBlank() }?.let { apply(from = "$it/dev-extras-fabric.gradle") }
