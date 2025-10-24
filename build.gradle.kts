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

    // Selenium
    implementation("org.seleniumhq.selenium:selenium-java:4.21.0")
// WebDriverManager (автоматически скачивает ChromeDriver)
    implementation("io.github.bonigarcia:webdrivermanager:5.8.0")
// AssertJ — удобные ассёрты
    testImplementation("org.assertj:assertj-core:3.25.3")
// Allure — для красивых отчётов (если используешь)
    testImplementation("io.qameta.allure:allure-junit5:2.27.0")

}

tasks.test {
    useJUnitPlatform()
}