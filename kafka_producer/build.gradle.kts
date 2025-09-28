plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    implementation("org.springframework.kafka:spring-kafka:3.3.10")
    implementation("org.springframework.boot:spring-boot-starter-web:3.5.6")
}

tasks.test {
    useJUnitPlatform()
}