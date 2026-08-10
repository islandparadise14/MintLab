plugins {
    id("mintlab.server.controller")
}

dependencies {
    api(project(":product-mint-talk:server:server-core"))
    implementation(project(":product-mint-talk:server:user-service:api"))
    implementation(project(":product-mint-talk:api-model:user"))
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.content.negotiation)
}
