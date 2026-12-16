val minecraftVersion: String = libs.versions.minecraft.get()
val fabricApiVersion: String = libs.versions.fabric.api.get()
val architecturyVersion: String = libs.versions.architectury.get()

val devOnlyMods = configurations.create("devOnlyMods")

loom {
    runs {
        named("client") { runDirectory.set(file("run/client")) }
        named("server") { runDirectory.set(file("run/server")) }
    }
}

configurations.named("runtimeOnly") { extendsFrom(devOnlyMods) }

dependencies {
    implementation(libs.fabric.loader)
    api(libs.fabric.api)
    api(libs.fabric.architectury)

    // Not used by mod, just for dev convenience.
    devOnlyMods(libs.jei.fabric) {
        exclude(group = "net.fabricmc")
        exclude(group = "net.fabricmc.fabric-api")
    }
}

tasks {
    processResources {
        val properties = mapOf(
            "version" to project.version,
            "minecraftVersion" to minecraftVersion,
            "fabricApiVersion" to fabricApiVersion,
            "architecturyVersion" to architecturyVersion
        )
        inputs.properties(properties)
        filesMatching("fabric.mod.json") {
            expand(properties)
        }
    }
}
