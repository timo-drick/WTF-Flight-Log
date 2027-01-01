import dev.nucleusframework.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.nucleus)
}

kotlin {
    jvm()
    
    sourceSets {
        jvmMain.dependencies {
            implementation(project(":mainUi"))
            implementation(libs.kotlinx.coroutines.swing)
            implementation(compose.desktop.currentOs)
            implementation(libs.nucleus.application)
        }
    }
}

nucleus.application {
    mainClass = "de.drick.flightlog.MainKt"

    nativeDistributions {
        targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
        packageName = "de.drick.flightlog"
        packageVersion = "1.0.0"
        homepage = "https://github.com/timo-drick/WTF-Flight-Log"
    }
}
