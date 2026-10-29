plugins {
    java
    id("org.springframework.boot") version "4.0.3"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.example"
version = "0.0.1"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
    // Локальный Maven-репозиторий (~/.m2), куда стартер кладёт команда publishToMavenLocal.
    // Из него берём только стартер, всё остальное — из Maven Central
    mavenLocal {
        content {
            includeGroup("org.artyomlbch")
        }
    }
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.artyomlbch:bean-graph-visualizer-spring-boot-starter:1.0.0")

    // Раскомментируй, чтобы проверить ответ в XML (?format=xml)
    // implementation("tools.jackson.dataformat:jackson-dataformat-xml")
}
