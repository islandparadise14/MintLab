plugins {
    id("mintlab.server.infrastructure")
}

dependencies {
    api(project(":product-mint-talk:server:auth-infrastructure:api"))
    api(project(":product-mint-talk:api-model:auth"))
}
