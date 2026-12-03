plugins {
    kotlin("jvm") version "2.3.21"
    kotlin("plugin.spring") version "2.3.21"
    id("org.jlleitschuh.gradle.ktlint") version "14.2.0"
    id("org.springframework.boot") version "4.1.1"
    id("io.spring.dependency-management") version "1.1.7"
    id("org.jetbrains.kotlinx.kover") version "0.9.11"
}

group = "ai.smartalec.rag"
version = "0.0.1-SNAPSHOT"

ktlint {
    android.set(false)
    ignoreFailures.set(false)
    enableExperimentalRules.set(true)
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

extra["springAiVersion"] = "2.0.2"
// Fixes security vulnerability CVE-2026-110879
ext["jackson.version"] = "3.1.8"
// Fixes security vulnerability CVE-2026-107314
ext["postgresql.version"] = "42.7.15"
// Fixes security vulnerability WS-2026-0188
ext["logback.version"] = "1.6.7"
// Fixes security vulnerability CVE-2026-93488
ext["netty.version"] = "4.2.21.Final"

dependencies {
    implementation(platform("org.springframework.ai:spring-ai-bom:2.0.2"))

    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.springframework.ai:spring-ai-markdown-document-reader")
    implementation("org.springframework.ai:spring-ai-starter-model-ollama")
    implementation("org.springframework.ai:spring-ai-starter-vector-store-pgvector")
    implementation("org.springframework.ai:spring-ai-vector-store-advisor")
    implementation("tools.jackson.module:jackson-module-kotlin")
    implementation("org.jsoup:jsoup:1.23.2")
    implementation("io.xberg:html-to-markdown:3.11.6")

    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testImplementation("io.mockk:mockk-jvm:1.14.12")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    constraints {
        implementation("org.apache.tomcat.embed:tomcat-embed-core:11.0.25") {
            because("Fixes security vulnerability CVE-2026-65637")
        }
        testImplementation("org.objenesis:objenesis:3.6") {
            because("Fixes security vulnerability CVE-2026-116486")
        }
        implementation("com.fasterxml.jackson.core:jackson-databind") {
            version {
                strictly("2.22.4")
            }
            because("html-to-markdown requires the old Jackson, not the new one")
        }
        implementation("com.fasterxml.jackson.datatype:jackson-datatype-jdk8") {
            version {
                strictly("2.22.4")
            }
            because("html-to-markdown requires the old Jackson, not the new one")
        }
    }
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}")
    }
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
    }
}

tasks.withType<Test> {
    dependsOn(tasks.named("ktlintCheck"))
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true
    }
}
