plugins {
    id("mintlab.server.service")
}

dependencies {
    api(project(":product-mint-talk:server:auth:service:api"))
    api(project(":product-mint-talk:server:auth:infrastructure:api"))
    api(project(":product-mint-talk:api-model:auth"))
}
