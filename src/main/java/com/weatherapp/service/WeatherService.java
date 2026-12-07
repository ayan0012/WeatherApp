package com.weatherapp.service;

import com.weatherapp.model.WeatherReport;

/** What the controller needs from the backend. Any provider can implement this. */
public interface WeatherService {
    WeatherReport getWeather(String cityName) throws WeatherException;
}
