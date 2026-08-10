import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    id("mintlab.desktop.app")
}

kotlin {
    sourceSets {
        val jvmMain by getting {
            dependencies {
                implementation(compose.desktop.currentOs)
                implementation(project(":product-storybook:ui"))
                implementation(project(":product-storybook:navigation:impl"))
                implementation(project(":product-storybook:feature-home:impl"))
                implementation(project(":product-storybook:feature-detail:impl"))
            }
        }
    }
}

compose.desktop {
    application {
        mainClass = "com.mintlab.storybook.desktop.MainKt"
        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "storybook-desktop"
            packageVersion = "1.0.0"
        }
    }
}
