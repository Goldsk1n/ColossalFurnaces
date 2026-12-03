import java.text.SimpleDateFormat
import java.util.Date

// Forge nodes (versions/<minecraft>-forge): ModDevGradle's legacy Forge plugin (the per-loader folder used ForgeGradle 6).
plugins {
	`java-library`
	id("net.neoforged.moddev.legacyforge")
}

fun prop(name: String) = property(name).toString()
fun flag(name: String) = providers.gradleProperty(name).getOrElse("false").toBoolean()

val modId = prop("mod.id")
version = prop("mod.version")
group = prop("mod.group")
base.archivesName = "$modId-forge-${sc.current.version}"
java.toolchain.languageVersion = JavaLanguageVersion.of(prop("java").toInt())

repositories {
	mavenCentral()
	maven("https://maven.blamejared.com") { name = "BlameJared"; content { includeGroup("mezz.jei") } }
	exclusiveContent {
		forRepository { maven("https://cursemaven.com") { name = "CurseMaven" } }
		filter { includeGroup("curse.maven") }
	}
}

sourceSets.main {
	java {
		exclude("com/colossalfurnaces/fabric/**", "com/colossalfurnaces/neoforge/**",
			"com/colossalfurnaces/util/LegacyItemHandlerAdapter.java", "com/colossalfurnaces/util/CookingFuels.java",
			"com/colossalfurnaces/platform/**")
	}
	resources {
		srcDir(rootProject.file("src/variants/${prop("era")}/resources"))
		exclude("fabric.mod.json", "colossalfurnaces.accesswidener", "colossalfurnaces.classtweaker", "colossalfurnaces.fabric26.mixins.json", "META-INF/neoforge.mods.toml")
	}
}

legacyForge {
	version = "${prop("deps.minecraft")}-${prop("deps.forge")}"
	runs {
		register("client") {
			client()
			systemProperty("forge.enabledGameTestNamespaces", modId)
			val (w, h) = providers.gradleProperty("window").getOrElse("1280x720").split("x")
			programArguments.addAll("--width", w, "--height", h)
			// -Pquickplay=<world> joins that save straight from launch (boot and multiplayer checks)
			providers.gradleProperty("quickplay").orNull?.let { programArguments.addAll("--quickPlaySingleplayer", it) }
		}
		register("server") {
			server()
			programArgument("--nogui")
			systemProperty("forge.enabledGameTestNamespaces", modId)
		}
		register("gameTestServer") {
			type = "gameTestServer"
			systemProperty("forge.enabledGameTestNamespaces", modId)
		}
		configureEach {
			gameDirectory = file(when (name) { "server" -> "run-server"; "gameTestServer" -> "run-gametest"; else -> "run" })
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
		modRuntimeOnly("mezz.jei:jei-1.20.1-forge:${prop("dev.jei_maven")}")
		modRuntimeOnly("curse.maven:the-one-probe-245211:${prop("dev.the_one_probe")}")
		modRuntimeOnly("curse.maven:cyclops-core-232758:${prop("dev.cyclops_core")}")
		modRuntimeOnly("curse.maven:colossal-chests-237875:${prop("dev.colossal_chests")}")
		modRuntimeOnly("curse.maven:iron-furnaces-237664:${prop("dev.iron_furnaces")}")
	}
}

tasks.processResources {
	val props = mapOf(
		"minecraft_version" to prop("deps.minecraft"), "minecraft_version_range" to prop("deps.minecraft_range"),
		"forge_version" to prop("deps.forge"), "forge_version_range" to prop("deps.forge_range"),
		"loader_version_range" to prop("deps.loader_range"), "mod_id" to modId, "mod_name" to prop("mod.name"),
		"mod_license" to prop("mod.license"), "mod_version" to version.toString(), "mod_authors" to prop("mod.authors"),
		"mod_description" to prop("mod.description")
	)
	inputs.properties(props)
	filteringCharset = "UTF-8"
	filesMatching("META-INF/mods.toml") { expand(props) }
	// 1.20.1 reads data from the plural folders (1.21 renamed them)
	filesMatching(listOf("data/*/recipe/**", "data/*/loot_table/**", "data/*/structure/**", "data/*/tags/block/**")) {
		path = path.replace("/recipe/", "/recipes/").replace("/loot_table/", "/loot_tables/")
			.replace("/structure/", "/structures/").replace("/tags/block/", "/tags/blocks/")
	}
	includeEmptyDirs = false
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
providers.gradleProperty("colossalfurnaces_dev_extras").orNull?.takeIf { it.isNotBlank() }?.let { apply(from = "$it/dev-extras-forge.gradle") }
