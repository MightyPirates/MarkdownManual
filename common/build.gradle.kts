val enabledPlatforms: String by project

architectury {
    common(enabledPlatforms.split(","))
}

dependencies {
    implementation(libs.fabric.loader)
    api(libs.architectury.api)
}

tasks {
    register<Jar>("apiJar") {
        from(sourceSets.main.get().allSource)
        from(sourceSets.main.get().output)
        archiveClassifier.set("api")
        include("li/cil/manual/api/**")
    }

    jar {
        dependsOn("apiJar")
    }
}
