plugins {
    id("java")
    id("io.qameta.allure") version "2.12.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

val junitVersion = "5.8.1"
val seleniumVersion = "4.51.0"
val assertjVersion = "3.27.7"
val restAssuredVersion = "5.5.6"
val allureAdapterVersion = "2.29.1"
val selenideVersion = "7.18.1"
val ownerVersion = "1.0.12"

allure {
    version.set("2.29.0")
    adapter {
        allureJavaVersion.set(allureAdapterVersion)
        aspectjVersion.set("1.9.22.1")
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter-api:$junitVersion")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:$junitVersion")
    implementation("org.seleniumhq.selenium:selenium-java:$seleniumVersion")
    testImplementation("org.assertj:assertj-core:$assertjVersion")
    testImplementation("io.rest-assured:rest-assured:$restAssuredVersion")
    testImplementation("io.qameta.allure:allure-selenide:$allureAdapterVersion")
    implementation("com.codeborne:selenide:$selenideVersion")
    implementation("org.aeonbits.owner:owner:$ownerVersion")
}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}
