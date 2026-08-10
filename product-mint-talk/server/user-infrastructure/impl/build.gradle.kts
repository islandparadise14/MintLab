plugins {
    id("mintlab.server.infrastructure")
}

dependencies {
    api(project(":product-mint-talk:server:user-infrastructure:api"))
    api(project(":product-mint-talk:api-model:user"))
}
