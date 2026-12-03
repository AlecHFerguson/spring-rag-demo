plugins {
    kotlin("jvm")
}

dependencies {
    implementation("org.jsoup:jsoup:1.23.2")
    implementation("io.xberg:html-to-markdown:3.24.0")
}

group = "ai.smartalec.rag.scraper"
version = "0.0.1-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}