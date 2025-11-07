package com.cfs.weather_app.controller;

import com.cfs.weather_app.dto.ForecastResponse;
import com.cfs.weather_app.dto.Root;
import com.cfs.weather_app.dto.WeatherResponse;
import com.cfs.weather_app.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin
public class Controller {

    @Autowired
    private WeatherService service;

    @GetMapping("/{city}")
    public WeatherResponse getWeatherData(@PathVariable String city){
        return service.getData(city);
    }

    @GetMapping("/forecast")
    public ForecastResponse getForecastData(@RequestParam String city, @RequestParam int days){
        return service.getForecastData(city,days);
    }
}
