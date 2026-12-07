package com.weatherapp.model;

import java.time.LocalDate;


public record DailyForecast(LocalDate date,
                            double maxTempC,
                            double minTempC,
                            int weatherCode,
                            String description) {
}
