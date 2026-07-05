plugins {
    id("mintlab.server.controller")
}

dependencies {
    implementation(project(":product-mint-talk:server:auth-service:api"))
    implementation(project(":product-mint-talk:api-model:auth"))
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.content.negotiation)
}
