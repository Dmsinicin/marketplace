plugins {
    kotlin("jvm")

}

dependencies {
    // Project "app" depends on project "utils". (Project paths are separated with ":", so ":utils" refers to the top-level "utils" project.)
    testImplementation(kotlin("test-junit"))
}



