plugins {
    id("mintlab.server.service")
}

dependencies {
    implementation(project(":product-mint-talk:server:chat-service:api"))
    implementation(project(":product-mint-talk:server:chat-infrastructure:api"))
    implementation(project(":product-mint-talk:api-model:chat"))
}
