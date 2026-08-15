plugins {
    id("mintlab.server.application")
}

ktor {
    application {
        mainClass = "com.mintlab.minttalk.server.app.ApplicationKt"
    }
}

dependencies {
    implementation(project(":product-mint-talk:server:auth:controller"))
    implementation(project(":product-mint-talk:server:auth:service:impl"))
    implementation(project(":product-mint-talk:server:auth:infrastructure:impl"))
    implementation(project(":product-mint-talk:server:user:controller"))
    implementation(project(":product-mint-talk:server:user:service:impl"))
    implementation(project(":product-mint-talk:server:user:infrastructure:impl"))
    implementation(project(":product-mint-talk:server:chat:controller"))
    implementation(project(":product-mint-talk:server:chat:service:impl"))
    implementation(project(":product-mint-talk:server:chat:infrastructure:impl"))
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.ktor.server.call.logging)
    implementation(libs.ktor.server.content.negotiation)
    implementation(libs.ktor.serialization.json)
}
