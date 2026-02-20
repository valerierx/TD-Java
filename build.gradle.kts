plugins {
    id("java")
    application
}

group = "eu.valerierx.td"
version = "1.0-SNAPSHOT"


application {
    mainClass = "eu.valerierx.td.Main"
}


repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

