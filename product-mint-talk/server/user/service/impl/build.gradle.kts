plugins {
    id("mintlab.server.service")
}

dependencies {
    api(project(":product-mint-talk:server:user:service:api"))
    api(project(":product-mint-talk:server:user:infrastructure:api"))
    api(project(":product-mint-talk:api-model:user"))
}
