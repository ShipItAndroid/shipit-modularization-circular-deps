pluginManagement {
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories { google(); mavenCentral() }
}
rootProject.name = "shipit-demo"
include(":app")

// Broken graph: feature modules depend on each other directly.
include(
    ":broken:profile",
    ":broken:cart",
    ":broken:checkout",
    ":broken:orders",
    ":broken:search",
)

// Fixed graph: each feature split into a small api and an impl.
include(
    ":fixed:profile-api",
    ":fixed:profile-impl",
    ":fixed:cart-api",
    ":fixed:cart-impl",
    ":fixed:checkout-api",
    ":fixed:checkout-impl",
    ":fixed:orders-api",
    ":fixed:orders-impl",
    ":fixed:search-impl",
)
