plugins {
    id("mintlab.server.service")
}

dependencies {
    implementation(project(":product-mint-talk:server:auth-service:api"))
    implementation(project(":product-mint-talk:server:auth-infrastructure:api"))
    implementation(project(":product-mint-talk:api-model:auth"))
}
