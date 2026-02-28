import org.gradle.kotlin.dsl.runtimeOnly

plugins {
    java
    id("org.springframework.boot") version "3.4.1"
    id("io.spring.dependency-management") version "1.1.7"
}

// Descripción básica del proyecto.
group = "co.edu.uniquindio"
version = "1.0-SNAPSHOT"
extra["author"]= "lAUMI"


java{
    toolchain{
        // Se define la versión de Java a utilizar (Java 21).
        languageVersion.set(JavaLanguageVersion.of(22))
    }
}

configurations {
    compileOnly {
        //  Asegura que los procesadores de anotaciones solo se incluyan en tiempo de compilación.
        extendsFrom(configurations.annotationProcessor.get())
    }
}


repositories {
    mavenCentral()
}



dependencies {

    // ==== Core Spring Boot ====
    // Starter Web de Spring Boot: Proporciona funcionalidades web básicas (REST, Tomcat embebido, JSON).
    implementation("org.springframework.boot:spring-boot-starter-web")
    // Starter de validación: Anotaciones como @Email, @NotNull, etc.
    implementation("org.springframework.boot:spring-boot-starter-validation")
    // Starter de seguridad: Autenticación y autorización básica.

    // ==== Utilidades ====
    // Lombok: Reduce el código repetitivo (Getters, Setters, etc.).
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
    testCompileOnly("org.projectlombok:lombok")
    testAnnotationProcessor("org.projectlombok:lombok")

    // Para la persistencia de datos y mapeo objeto-relacional (ORM)
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    // Base de datos en memoria para pruebas
    runtimeOnly("com.h2database:h2")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}