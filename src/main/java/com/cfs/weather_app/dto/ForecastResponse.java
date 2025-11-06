package com.cfs.weather_app.dto;

import java.util.ArrayList;

public class ForecastResponse {

    //using our weatherResponse as it is
    private WeatherResponse weatherResponse;
    private ArrayList<MyDay> myDayArrayList = new ArrayList<>();

    public WeatherResponse getWeatherResponse() {
        return weatherResponse;
    }

    public void setWeatherResponse(WeatherResponse weatherResponse) {
        this.weatherResponse = weatherResponse;
    }

    public ArrayList<MyDay> getMyDayArrayList() {
        return myDayArrayList;
    }

    public void setMyDayArrayList(ArrayList<MyDay> myDayArrayList) {
        this.myDayArrayList = myDayArrayList;
    }
}
