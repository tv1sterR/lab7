plugins {
    application
}

group = "ru.university"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {
    // внешних зависимостей не нужно
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

application {
    mainClass.set("ru.university.echo.EchoClient")
}



//application {
//    // по умолчанию будем запускать сервер
//    mainClass.set("ru.university.echo.EchoServer")
//}