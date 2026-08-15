plugins {
    id("mintlab.server.infrastructure")
}

dependencies {
    api(project(":product-mint-talk:server:chat:infrastructure:api"))
    api(project(":product-mint-talk:api-model:chat"))
}
