package com.amap.api.services.weather;

/* JADX INFO: loaded from: classes2.dex */
public class LocalWeatherLiveResult {

    /* JADX INFO: renamed from: a */
    private WeatherSearchQuery f10128a;

    /* JADX INFO: renamed from: b */
    private LocalWeatherLive f10129b;

    public static LocalWeatherLiveResult createPagedResult(WeatherSearchQuery weatherSearchQuery, LocalWeatherLive localWeatherLive) {
        return new LocalWeatherLiveResult(weatherSearchQuery, localWeatherLive);
    }

    private LocalWeatherLiveResult(WeatherSearchQuery weatherSearchQuery, LocalWeatherLive localWeatherLive) {
        this.f10128a = weatherSearchQuery;
        this.f10129b = localWeatherLive;
    }

    public WeatherSearchQuery getWeatherLiveQuery() {
        return this.f10128a;
    }

    public LocalWeatherLive getLiveResult() {
        return this.f10129b;
    }
}
