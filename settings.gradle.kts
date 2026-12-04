rootProject.name = "SandalS"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        mavenCentral()
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        gradlePluginPortal()
    }
}
include(":data")
include(":feature:admin_panel")
include(":feature:admin_panel:manage_product")

include(":feature:home")
include(":feature:home:products_overview")
include(":feature:details")
include(":feature:auth")
include(":navigation")
include(":composeApp")
include(":shared")
include("di")
