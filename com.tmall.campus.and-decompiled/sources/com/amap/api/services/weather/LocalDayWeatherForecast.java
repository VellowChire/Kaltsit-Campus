package com.amap.api.services.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class LocalDayWeatherForecast implements Parcelable {
    public static final Parcelable.Creator<LocalDayWeatherForecast> CREATOR = new Parcelable.Creator<LocalDayWeatherForecast>() { // from class: com.amap.api.services.weather.LocalDayWeatherForecast.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LocalDayWeatherForecast[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LocalDayWeatherForecast createFromParcel(Parcel parcel) {
            return m7144a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static LocalDayWeatherForecast m7144a(Parcel parcel) {
            return new LocalDayWeatherForecast(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f10102a;

    /* JADX INFO: renamed from: b */
    private String f10103b;

    /* JADX INFO: renamed from: c */
    private String f10104c;

    /* JADX INFO: renamed from: d */
    private String f10105d;

    /* JADX INFO: renamed from: e */
    private String f10106e;

    /* JADX INFO: renamed from: f */
    private String f10107f;

    /* JADX INFO: renamed from: g */
    private String f10108g;

    /* JADX INFO: renamed from: h */
    private String f10109h;

    /* JADX INFO: renamed from: i */
    private String f10110i;

    /* JADX INFO: renamed from: j */
    private String f10111j;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LocalDayWeatherForecast() {
    }

    public String getDate() {
        return this.f10102a;
    }

    public void setDate(String str) {
        this.f10102a = str;
    }

    public String getWeek() {
        return this.f10103b;
    }

    public void setWeek(String str) {
        this.f10103b = str;
    }

    public String getDayWeather() {
        return this.f10104c;
    }

    public void setDayWeather(String str) {
        this.f10104c = str;
    }

    public String getNightWeather() {
        return this.f10105d;
    }

    public void setNightWeather(String str) {
        this.f10105d = str;
    }

    public String getDayTemp() {
        return this.f10106e;
    }

    public void setDayTemp(String str) {
        this.f10106e = str;
    }

    public String getNightTemp() {
        return this.f10107f;
    }

    public void setNightTemp(String str) {
        this.f10107f = str;
    }

    public String getDayWindDirection() {
        return this.f10108g;
    }

    public void setDayWindDirection(String str) {
        this.f10108g = str;
    }

    public String getNightWindDirection() {
        return this.f10109h;
    }

    public void setNightWindDirection(String str) {
        this.f10109h = str;
    }

    public String getDayWindPower() {
        return this.f10110i;
    }

    public void setDayWindPower(String str) {
        this.f10110i = str;
    }

    public String getNightWindPower() {
        return this.f10111j;
    }

    public void setNightWindPower(String str) {
        this.f10111j = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10102a);
        parcel.writeString(this.f10103b);
        parcel.writeString(this.f10104c);
        parcel.writeString(this.f10105d);
        parcel.writeString(this.f10106e);
        parcel.writeString(this.f10107f);
        parcel.writeString(this.f10108g);
        parcel.writeString(this.f10109h);
        parcel.writeString(this.f10110i);
        parcel.writeString(this.f10111j);
    }

    public LocalDayWeatherForecast(Parcel parcel) {
        this.f10102a = parcel.readString();
        this.f10103b = parcel.readString();
        this.f10104c = parcel.readString();
        this.f10105d = parcel.readString();
        this.f10106e = parcel.readString();
        this.f10107f = parcel.readString();
        this.f10108g = parcel.readString();
        this.f10109h = parcel.readString();
        this.f10110i = parcel.readString();
        this.f10111j = parcel.readString();
    }
}
