# Weather App (JavaFX + MVC)

This repository contains two apps that share the same Open-Meteo backend logic:

- **Desktop** — JavaFX (root project, Maven)
- **Android** — native Android app in [`android/`](android/) (Gradle)

## Desktop

Requirements: JDK 17+ and Maven.

Run:   mvn clean javafx:run

Structure
- model/       data classes (Location, CurrentWeather, DailyForecast, WeatherReport)
- service/     backend: WeatherService (interface), OpenMeteoWeatherService, WeatherException
- controller/  WeatherController (connects view and service)
- resources/.../view/weather-view.fxml   the screen (View)
- util/        WeatherCodeMapper

## Android

A signed debug APK is included at [`WeatherApp-debug.apk`](WeatherApp-debug.apk)
(package `com.weatherapp`, minSdk 26, targetSdk 35). Install with:

```powershell
adb install -r WeatherApp-debug.apk
```

To build from source, open the [`android`](android/) folder in Android Studio and
run it on a device or emulator (API 26+), or use the command-line instructions in
[`android/README.md`](android/README.md), including how the JavaFX controller/view
were ported to an `Activity` + XML layout.
