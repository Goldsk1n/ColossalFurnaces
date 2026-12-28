import java.text.SimpleDateFormat
import java.util.Date

// NeoForge nodes (versions/<minecraft>-neoforge): ModDevGradle.
plugins {
	`java-library`
	id("net.neoforged.moddev")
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
// NeoForge removed its slot item handlers after 26.1; from 26.2 the mod's stand-ins of the same shape take their place
val ownItemHandlers = sc.current.parsed >= "26.2"
sc.replacements.string(ownItemHandlers) { replace("net.neoforged.neoforge.items.", "com.colossalfurnaces.platform.items.") }

val modId = prop("mod.id")
version = prop("mod.version")
group = prop("mod.group")
// colossalfurnaces-neoforge-<minecraft>-<version>.jar, as the per-loader folders named theirs
base.archivesName = "$modId-neoforge-${findProperty("jar_minecraft") ?: sc.current.version}"
java.toolchain.languageVersion = JavaLanguageVersion.of(prop("java").toInt())

repositories {
	mavenCentral()
	exclusiveContent {
		forRepository { maven("https://cursemaven.com") { name = "CurseMaven" } }
		filter { includeGroup("curse.maven") }
	}
}

sourceSets.main {
	java {
		exclude("com/colossalfurnaces/fabric/**", "com/colossalfurnaces/forge/**")
		// Fabric's stand-ins for NeoForge's registers and config; the item handler stand-ins from 26.2 on
		exclude("com/colossalfurnaces/platform/registries/**", "com/colossalfurnaces/platform/config/**")
		if (!ownItemHandlers) exclude("com/colossalfurnaces/platform/items/**")
		// 26.x's transfer API adapter
		if (!modern) exclude("com/colossalfurnaces/util/LegacyItemHandlerAdapter.java")
		// 26.3 made fuel an item component
		if (sc.current.parsed < "26.3") exclude("com/colossalfurnaces/util/CookingFuels.java")
	}
	resources {
		srcDir(rootProject.file("src/variants/${prop("era")}/resources"))
		exclude("fabric.mod.json", "colossalfurnaces.accesswidener", "colossalfurnaces.classtweaker", "colossalfurnaces.fabric26.mixins.json", "META-INF/mods.toml")
	}
}

neoForge {
	version = prop("deps.neoforge")
	runs {
		register("client") {
			client()
			systemProperty("neoforge.enabledGameTestNamespaces", modId)
			jvmArgument("-Xmx4G")
			val (w, h) = providers.gradleProperty("window").getOrElse("1280x720").split("x")
			programArguments.addAll("--width", w, "--height", h)
			// -Pquickplay=<world> joins that save straight from launch (boot and multiplayer checks)
			providers.gradleProperty("quickplay").orNull?.let { programArguments.addAll("--quickPlaySingleplayer", it) }
			// -Pquickplay_server=<host:port> joins a server; -Pdev_player=<name> plays as someone else in run-<name> (two-player checks)
			providers.gradleProperty("quickplay_server").orNull?.let { programArguments.addAll("--quickPlayMultiplayer", it) }
			providers.gradleProperty("dev_player").orNull?.let { programArguments.addAll("--username", it) }
		}
		register("server") {
			server()
			programArgument("--nogui")
			systemProperty("neoforge.enabledGameTestNamespaces", modId)
		}
		register("gameTestServer") {
			type = "gameTestServer"
			systemProperty("neoforge.enabledGameTestNamespaces", modId)
		}
		configureEach {
			gameDirectory = file(when (name) { "server" -> "run-server"; "gameTestServer" -> "run-gametest"
				else -> providers.gradleProperty("dev_player").orNull?.let { "run-$it" } ?: "run" })
			systemProperty("forge.logging.markers", "REGISTRIES")
			logLevel = org.slf4j.event.Level.INFO
		}
	}
	mods {
		register(modId) {
			sourceSet(sourceSets.main.get())
		}
	}
}

dependencies {
	// Comparison and inspection mods, dev runs only with -Pdev_tools=true; never shipped
	if (flag("dev_tools")) {
		runtimeOnly("curse.maven:jei-238222:${prop("dev.jei")}")
		runtimeOnly("curse.maven:the-one-probe-245211:${prop("dev.the_one_probe")}")
		runtimeOnly("curse.maven:cyclops-core-232758:${prop("dev.cyclops_core")}")
		runtimeOnly("curse.maven:colossal-chests-237875:${prop("dev.colossal_chests")}")
		findProperty("dev.iron_furnaces")?.let { runtimeOnly("curse.maven:iron-furnaces-237664:$it") }
	}
}

tasks.processResources {
	val props = mapOf(
		"minecraft_version" to prop("deps.minecraft"), "minecraft_version_range" to prop("deps.minecraft_range"),
		"neo_version" to prop("deps.neoforge"), "neo_version_range" to prop("deps.neoforge_range"),
		"loader_version_range" to prop("deps.loader_range"), "mod_id" to modId, "mod_name" to prop("mod.name"),
		"mod_license" to prop("mod.license"), "mod_version" to version.toString(), "mod_authors" to prop("mod.authors"),
		"mod_description" to prop("mod.description")
	)
	inputs.properties(props)
	// The logo line's rewrite below is part of the output
	inputs.property("icon_file", ownItemHandlers)
	filesMatching("META-INF/neoforge.mods.toml") {
		expand(props)
		// NeoForge from 26.2 warns on logoFile at every launch; the logo is square, so it is the icon
		if (ownItemHandlers) filter { line -> if (line.startsWith("logoFile")) line.replace("logoFile", "iconFile") else line }
	}
	dependsOn("stonecutterGenerate")
}

tasks.withType<JavaCompile>().configureEach {
	options.encoding = "UTF-8"
	options.release = prop("java").toInt()
}

tasks.named("createMinecraftArtifacts") {
	dependsOn("stonecutterGenerate")
}

tasks.jar {
	from(rootProject.file("LICENSE")) { into("META-INF") }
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
providers.gradleProperty("colossalfurnaces_dev_extras").orNull?.takeIf { it.isNotBlank() }?.let { apply(from = "$it/dev-extras-neoforge.gradle") }
