package com.amap.api.services.weather;

import com.amap.api.col.p094s.C4249j;

/* JADX INFO: loaded from: classes2.dex */
public class WeatherSearchQuery implements Cloneable {
    public static final int WEATHER_TYPE_FORECAST = 2;
    public static final int WEATHER_TYPE_LIVE = 1;

    /* JADX INFO: renamed from: a */
    private String f10131a;

    /* JADX INFO: renamed from: b */
    private int f10132b;

    public WeatherSearchQuery(String str, int i) {
        this.f10131a = str;
        this.f10132b = i;
    }

    public WeatherSearchQuery() {
        this.f10132b = 1;
    }

    public String getCity() {
        return this.f10131a;
    }

    public int getType() {
        return this.f10132b;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public WeatherSearchQuery m86975clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            C4249j.m6618a(e, "WeatherSearchQuery", "clone");
        }
        return new WeatherSearchQuery(this.f10131a, this.f10132b);
    }
}
