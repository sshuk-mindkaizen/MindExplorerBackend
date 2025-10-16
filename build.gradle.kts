plugins {
    java
    application
}

application {
    mainClass.set("com.mindkaizengames.mindexplorer.Main")
}

group = "com.mindkaizengames.mindexplorer"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

repositories {
    mavenCentral()
}

// Configure Java compilation
tasks.withType<JavaCompile>().configureEach {
    options.release.set(21)
}

dependencies {
    // Include KaizenServ as a project dependency
    implementation(project(":KaizenServ"))
    // Include Nadron as a project dependency (for direct access)
    implementation(project(":Nadron"))

    // Google Protocol Buffers (transitive from Nadron, but explicit for clarity)
    implementation("com.google.protobuf:protobuf-java:4.31.1")
    implementation("com.google.protobuf:protobuf-java-util:4.31.1")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}
