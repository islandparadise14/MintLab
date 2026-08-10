pluginManagement {
    includeBuild("build-logic")
    includeBuild("library-mintlab-inject/gradle-plugin")
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

rootProject.name = "MintLab"

// ─── Foundation ───────────────────────────────────────────────────────────────
include(":foundation:resource")
include(":foundation:util")

// ─── Base ─────────────────────────────────────────────────────────────────────
include(":base:client:database")
include(":base:client:network")
include(":base:client:ui")

// ─── Core ─────────────────────────────────────────────────────────────────────
include(":core-design-system")
include(":core-permission")
include(":core-player")
include(":library-mintlab-inject:annotations")
include(":library-mintlab-inject:runtime")
include(":library-mintlab-inject:compiler")

// ─── MintTalk — api-model ─────────────────────────────────────────────────────
include(":product-mint-talk:api-model:auth")
include(":product-mint-talk:api-model:user")
include(":product-mint-talk:api-model:chat")

// ─── MintTalk — server ────────────────────────────────────────────────────────
include(":product-mint-talk:server:app-mint-talk")
include(":product-mint-talk:server:server-core")

include(":product-mint-talk:server:auth-controller")
include(":product-mint-talk:server:auth-service:api")
include(":product-mint-talk:server:auth-service:impl")
include(":product-mint-talk:server:auth-infrastructure:api")
include(":product-mint-talk:server:auth-infrastructure:impl")

include(":product-mint-talk:server:user-controller")
include(":product-mint-talk:server:user-service:api")
include(":product-mint-talk:server:user-service:impl")
include(":product-mint-talk:server:user-infrastructure:api")
include(":product-mint-talk:server:user-infrastructure:impl")

include(":product-mint-talk:server:chat-controller")
include(":product-mint-talk:server:chat-service:api")
include(":product-mint-talk:server:chat-service:impl")
include(":product-mint-talk:server:chat-infrastructure:api")
include(":product-mint-talk:server:chat-infrastructure:impl")

// ─── MintTalk — client apps ───────────────────────────────────────────────────
include(":product-mint-talk:client:app-mint-talk-android")
include(":product-mint-talk:client:app-mint-talk-ios")
include(":product-mint-talk:client:app-home-demo-android")

// ─── MintTalk — client data ───────────────────────────────────────────────────
include(":product-mint-talk:client:data-auth:api")
include(":product-mint-talk:client:data-auth:impl")

include(":product-mint-talk:client:data-user:api")
include(":product-mint-talk:client:data-user:impl")

include(":product-mint-talk:client:data-chat:api")
include(":product-mint-talk:client:data-chat:impl")

// ─── MintTalk — client features ───────────────────────────────────────────────
include(":product-mint-talk:client:feature-home:api")
include(":product-mint-talk:client:feature-home:impl")

include(":product-mint-talk:client:feature-chat-detail:api")
include(":product-mint-talk:client:feature-chat-detail:impl")

// ─── MintTalk — client navigation / initializer ───────────────────────────────
include(":product-mint-talk:client:navigation:api")
include(":product-mint-talk:client:navigation:impl")
include(":product-mint-talk:client:initializer:api")

// ─── MintTalk — client shared ─────────────────────────────────────────────────
include(":product-mint-talk:client:ui")
include(":product-mint-talk:client:resource")
include(":product-mint-talk:client:build-config:api")
include(":product-mint-talk:client:build-config:impl")

// ─── Storybook ────────────────────────────────────────────────────────────────
include(":product-storybook:app-storybook-android")
include(":product-storybook:app-storybook-desktop")
include(":product-storybook:app-storybook-ios")
include(":product-storybook:app-storybook-web")
include(":product-storybook:ui")
include(":product-storybook:navigation:api")
include(":product-storybook:navigation:impl")
include(":product-storybook:feature-home:api")
include(":product-storybook:feature-home:impl")
include(":product-storybook:feature-detail:api")
include(":product-storybook:feature-detail:impl")
