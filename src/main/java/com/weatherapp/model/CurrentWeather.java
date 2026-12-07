package com.weatherapp.model;


public record CurrentWeather(double temperatureC,
                             double feelsLikeC,
                             int humidityPercent,
                             double windSpeedKmh,
                             int weatherCode,
                             String description) {
}
