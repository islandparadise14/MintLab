plugins {
    id("mintlab.server.service")
}

dependencies {
    implementation(project(":product-mint-talk:server:user-service:api"))
    implementation(project(":product-mint-talk:server:user-infrastructure:api"))
    implementation(project(":product-mint-talk:api-model:user"))
}
