plugins {
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass = "io.github.jeremydang.triangle.cli.TriangleClassifierApp"
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 21
}

tasks.jar {
    archiveFileName = "triangle-classifier.jar"
    manifest.attributes("Main-Class" to application.mainClass)
}

tasks.test {
    useJUnitPlatform()
}
