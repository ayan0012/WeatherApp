package com.weatherapp.model;

import java.util.List;


public record WeatherReport(Location location,
                            CurrentWeather current,
                            List<DailyForecast> forecast) {
}
