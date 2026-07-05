plugins {
    id("mintlab.server.application")
}

dependencies {
    implementation(project(":product-mint-talk:server:auth-controller"))
    implementation(project(":product-mint-talk:server:user-controller"))
    implementation(project(":product-mint-talk:server:chat-controller"))
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.ktor.server.call.logging)
    implementation(libs.ktor.server.content.negotiation)
    implementation(libs.ktor.serialization.json)
}
