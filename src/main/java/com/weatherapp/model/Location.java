package com.weatherapp.model;


public record Location(String name, String country, double latitude, double longitude) {
    @Override
    public String toString() {
        return country == null || country.isBlank() ? name : name + ", " + country;
    }
}
