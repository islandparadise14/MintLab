plugins {
    id("mintlab.server.infrastructure")
}

dependencies {
    implementation(project(":product-mint-talk:server:user-infrastructure:api"))
    implementation(project(":product-mint-talk:api-model:user"))
}
