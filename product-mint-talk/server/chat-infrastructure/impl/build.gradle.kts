plugins {
    id("mintlab.server.infrastructure")
}

dependencies {
    implementation(project(":product-mint-talk:server:chat-infrastructure:api"))
    implementation(project(":product-mint-talk:api-model:chat"))
}
