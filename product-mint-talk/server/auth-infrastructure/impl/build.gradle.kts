plugins {
    id("mintlab.server.infrastructure")
}

dependencies {
    implementation(project(":product-mint-talk:server:auth-infrastructure:api"))
    implementation(project(":product-mint-talk:api-model:auth"))
}
