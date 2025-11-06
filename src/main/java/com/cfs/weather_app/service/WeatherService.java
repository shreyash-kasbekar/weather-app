package com.cfs.weather_app.service;

import com.cfs.weather_app.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;

@Service
public class WeatherService {

    @Value("${weather.api.key}")//this is used to consume data from application.properties
    private String apiKey;
    @Value("${weather.api.url}")
    private String apiUrl;
    @Value("${weather.forecast.url}")
    private String forecastUrl;

    private RestTemplate template = new RestTemplate();

    public String test(){
        return "good";
    }

    public WeatherResponse getData(String city){
        //follow we are building this url::::
        // http://api.weatherapi.com/v1/current.json?key=1427919a4880497e92d162128232009&q=London

        String url = apiUrl +"?key="+ apiKey +"&q="+ city;
        Root response = template.getForObject(url, Root.class);

        WeatherResponse weatherResponse = new WeatherResponse();

        //Setting data for weatherResponse
        weatherResponse.setCity(response.getLocation().name);
        weatherResponse.setRegion(response.getLocation().region);
        weatherResponse.setCountry(response.getLocation().country);
        weatherResponse.setCondition(response.getCurrent().getCondition().text);
        weatherResponse.setTemperature(response.getCurrent().temp_c);

        return weatherResponse;

    }

    public ForecastResponse getForecastData(String city, int fordays){
        //follow we are building this url::::
        // https://api.weatherapi.com/v1/forecast.json?key=1427919a4880497e92d162128232009&q=London&days=3
        String url = forecastUrl +"?key="+ apiKey +"&q="+ city +"&days="+ fordays;
        Root response = template.getForObject(url, Root.class);
        Forecast forecastResponseFromMainAPI = response.getForecast(); //this is the arrayList of Forecastday

        ForecastResponse forecastResponse = new ForecastResponse();

        //setting data for forecast Response
        //setting first variable of forecastResponse
        forecastResponse.setWeatherResponse(getData(city));

        //created Arraylist of MyDay so we can get data from "forecastResponseFromMainAPI" and set it to this list
        //and then we have to add this list in our "forecastResponse"
        ArrayList<MyDay> myDayArrayList = new ArrayList<>();
        for (Forecastday forecastday : forecastResponseFromMainAPI.forecastday) {

            MyDay myDay = new MyDay();
            myDay.setDate(forecastday.date);
            myDay.setMintemp_c(forecastday.day.mintemp_c);
            myDay.setMaxtemp_c(forecastday.day.maxtemp_c);
            myDay.setAvgtemp_c(forecastday.day.avgtemp_c);
            myDay.setSunrise(forecastday.astro.sunrise);
            myDay.setSunset(forecastday.astro.sunset);

            myDayArrayList.add(myDay);
        }

        //Setting Second variable of forecastResponse
        forecastResponse.setMyDayArrayList(myDayArrayList);
        return forecastResponse;
    }
}
