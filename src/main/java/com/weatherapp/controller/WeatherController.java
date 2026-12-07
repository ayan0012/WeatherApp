package com.weatherapp.controller;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

import com.weatherapp.model.CurrentWeather;
import com.weatherapp.model.DailyForecast;
import com.weatherapp.model.WeatherReport;
import com.weatherapp.service.OpenMeteoWeatherService;
import com.weatherapp.service.WeatherService;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextField;



public class WeatherController {

    private static final DateTimeFormatter DAY_FORMAT =
            DateTimeFormatter.ofPattern("EEE, d MMM", Locale.ENGLISH);

    @FXML private TextField cityField;
    @FXML private Button searchButton;
    @FXML private ProgressIndicator loadingIndicator;
    @FXML private Label statusLabel;
    @FXML private Label locationLabel;
    @FXML private Label temperatureLabel;
    @FXML private Label descriptionLabel;
    @FXML private Label feelsLikeLabel;
    @FXML private Label humidityLabel;
    @FXML private Label windLabel;
    @FXML private ListView<String> forecastList;

    private WeatherService weatherService = new OpenMeteoWeatherService();


    public void setWeatherService(WeatherService weatherService) {
        this.weatherService = weatherService;
    }


    @FXML
    private void initialize() {
        loadingIndicator.setVisible(false);
        cityField.setOnAction(e -> onSearch());
    }

    @FXML
    private void onSearch() {
        String city = cityField.getText();
        setLoading(true);
        statusLabel.setText("");


        Task<WeatherReport> task = new Task<>() {
            @Override
            protected WeatherReport call() throws Exception {
                return weatherService.getWeather(city);
            }
        };

        task.setOnSucceeded(e -> {
            showReport(task.getValue());
            setLoading(false);
        });
        task.setOnFailed(e -> {
            statusLabel.setText(task.getException().getMessage());
            setLoading(false);
        });

        Thread thread = new Thread(task, "weather-fetch");
        thread.setDaemon(true);
        thread.start();
    }

    private void showReport(WeatherReport report) {
        CurrentWeather c = report.current();
        locationLabel.setText(report.location().toString());
        temperatureLabel.setText(String.format("%.1f°C", c.temperatureC()));
        descriptionLabel.setText(c.description());
        feelsLikeLabel.setText(String.format("Feels like: %.1f°C", c.feelsLikeC()));
        humidityLabel.setText("Humidity: " + c.humidityPercent() + "%");
        windLabel.setText(String.format("Wind: %.1f km/h", c.windSpeedKmh()));

        forecastList.getItems().clear();
        for (DailyForecast d : report.forecast()) {
            forecastList.getItems().add(String.format("%s   %.0f° / %.0f°   %s",
                    d.date().format(DAY_FORMAT), d.maxTempC(), d.minTempC(), d.description()));
        }
    }

    private void setLoading(boolean loading) {
        loadingIndicator.setVisible(loading);
        searchButton.setDisable(loading);
        cityField.setDisable(loading);
    }
}
