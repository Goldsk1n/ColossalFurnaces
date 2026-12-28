// One source tree built for several Minecraft versions and loaders with Stonecutter, laid out as Enchanting Table
// Styles is. Each node is versions/<minecraft>-<loader>, built by build.<loader>.gradle.kts.
pluginManagement {
	repositories {
		mavenCentral()
		gradlePluginPortal()
		maven("https://maven.fabricmc.net/") { name = "Fabric" }
		maven("https://maven.neoforged.net/releases/") { name = "NeoForged" }
		maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
		maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie Snapshots" }
		maven("https://maven.parchmentmc.org") { name = "ParchmentMC" }
	}
}

plugins {
	id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
	id("dev.kikugie.stonecutter") version "0.10"
	id("dev.kikugie.loom-back-compat") version "0.4.3"
}

stonecutter {
	create(rootProject) {
		fun node(name: String, minecraft: String, loader: String) {
			version(name, minecraft).buildscript = "build.$loader.gradle.kts"
		}

		node("1.21.1-neoforge", "1.21.1", "neoforge")
		node("1.20.1-forge", "1.20.1", "forge")
		// One jar for 26.1, 26.1.1 and 26.1.2, compiled against 26.1.2
		node("26.1-neoforge", "26.1.2", "neoforge")
		node("26.2-neoforge", "26.2", "neoforge")
		node("26.3-neoforge", "26.3", "neoforge")
		node("26.3-fabric", "26.3", "fabric")
		node("26.2-fabric", "26.2", "fabric")
		node("1.21.1-fabric", "1.21.1", "fabric")
		// One jar each for 26.4 and 26.4.1, built against 26.4.1
		node("26.4-neoforge", "26.4", "neoforge")
		node("26.4-fabric", "26.4", "fabric")

		// The node the shared src/ tree is written for (the main version)
		vcsVersion = "1.21.1-neoforge"
	}
}

rootProject.name = "colossalfurnaces"
