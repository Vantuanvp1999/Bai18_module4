package com.baitap1.service;

import com.baitap1.entity.Weather;
import com.baitap1.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {
    @Autowired
    private WeatherRepository weatherRepository;

    public String getForecast(String location) {
        return weatherRepository.findByLocation(location.toLowerCase().trim()).map(Weather::getForecast).orElseThrow(() -> new IllegalArgumentException("Location not found"));
    }
}
