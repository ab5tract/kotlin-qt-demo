
plugins {
    kotlin("jvm") version "2.1.21"
}

java.setTargetCompatibility(23)

group = "org.smxlxms"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("io.qtjambi:qtjambi:6.9.1")
    implementation("io.qtjambi:qtjambi-native-linux-x64:6.9.1")
}

tasks.test {
    useJUnitPlatform()
}