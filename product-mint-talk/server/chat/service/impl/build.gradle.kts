plugins {
    id("mintlab.server.service")
}

dependencies {
    api(project(":product-mint-talk:server:chat:service:api"))
    api(project(":product-mint-talk:server:chat:infrastructure:api"))
    api(project(":product-mint-talk:api-model:chat"))
}
