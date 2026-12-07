# Weather App (JavaFX + MVC)

Requirements: JDK 17+ and Maven.

Run:   mvn clean javafx:run

Structure
- model/       data classes (Location, CurrentWeather, DailyForecast, WeatherReport)
- service/     backend: WeatherService (interface), OpenMeteoWeatherService, WeatherException
- controller/  WeatherController (connects view and service)
- resources/.../view/weather-view.fxml   the screen (View)
- util/        WeatherCodeMapper
