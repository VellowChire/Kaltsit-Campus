package com.amap.api.services.weather;

/* JADX INFO: loaded from: classes2.dex */
public class LocalWeatherForecastResult {

    /* JADX INFO: renamed from: a */
    private WeatherSearchQuery f10117a;

    /* JADX INFO: renamed from: b */
    private LocalWeatherForecast f10118b;

    public static LocalWeatherForecastResult createPagedResult(WeatherSearchQuery weatherSearchQuery, LocalWeatherForecast localWeatherForecast) {
        return new LocalWeatherForecastResult(weatherSearchQuery, localWeatherForecast);
    }

    private LocalWeatherForecastResult(WeatherSearchQuery weatherSearchQuery, LocalWeatherForecast localWeatherForecast) {
        this.f10117a = weatherSearchQuery;
        this.f10118b = localWeatherForecast;
    }

    public WeatherSearchQuery getWeatherForecastQuery() {
        return this.f10117a;
    }

    public LocalWeatherForecast getForecastResult() {
        return this.f10118b;
    }
}
