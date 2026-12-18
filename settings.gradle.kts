rootProject.name = "kostra-kontrollprogram"

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include("cli")

include("kontroller")

include("web-api")

include("web-frontend")

include("altinn-api")
