application { mainClass = "no.ssb.kostra.program.KostraKontrollprogramCommand" }

plugins {
    application
    alias(libs.plugins.shadow)
}

dependencies {
    implementation(project(":kontroller"))
    implementation(libs.picocli)
    runtimeOnly(libs.logback.classic)
}

tasks.test {
    @Suppress("UNNECESSARY_SAFE_CALL")
    jvmArgs?.add("-Dkotest.framework.config.fqn=no.ssb.kostra.program.ProjectConfig")
}

tasks.shadowJar {
    archiveBaseName.set("kostra-kontrollprogram")
    archiveClassifier.set("all")
    archiveVersion.set("")
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
}
