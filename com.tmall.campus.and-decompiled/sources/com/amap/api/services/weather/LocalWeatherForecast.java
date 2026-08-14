package com.amap.api.services.weather;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LocalWeatherForecast implements Parcelable {
    public static final Parcelable.Creator<LocalWeatherForecast> CREATOR = new Parcelable.Creator<LocalWeatherForecast>() { // from class: com.amap.api.services.weather.LocalWeatherForecast.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LocalWeatherForecast[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LocalWeatherForecast createFromParcel(Parcel parcel) {
            return m7145a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static LocalWeatherForecast m7145a(Parcel parcel) {
            return new LocalWeatherForecast(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f10112a;

    /* JADX INFO: renamed from: b */
    private String f10113b;

    /* JADX INFO: renamed from: c */
    private String f10114c;

    /* JADX INFO: renamed from: d */
    private String f10115d;

    /* JADX INFO: renamed from: e */
    private List<LocalDayWeatherForecast> f10116e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LocalWeatherForecast() {
        this.f10116e = new ArrayList();
    }

    public String getProvince() {
        return this.f10112a;
    }

    public void setProvince(String str) {
        this.f10112a = str;
    }

    public String getCity() {
        return this.f10113b;
    }

    public void setCity(String str) {
        this.f10113b = str;
    }

    public String getAdCode() {
        return this.f10114c;
    }

    public void setAdCode(String str) {
        this.f10114c = str;
    }

    public String getReportTime() {
        return this.f10115d;
    }

    public void setReportTime(String str) {
        this.f10115d = str;
    }

    public List<LocalDayWeatherForecast> getWeatherForecast() {
        return this.f10116e;
    }

    public void setWeatherForecast(List<LocalDayWeatherForecast> list) {
        this.f10116e = list;
    }

    public LocalWeatherForecast(Parcel parcel) {
        this.f10116e = new ArrayList();
        this.f10112a = parcel.readString();
        this.f10113b = parcel.readString();
        this.f10114c = parcel.readString();
        this.f10115d = parcel.readString();
        this.f10116e = parcel.readArrayList(LocalWeatherForecast.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10112a);
        parcel.writeString(this.f10113b);
        parcel.writeString(this.f10114c);
        parcel.writeString(this.f10115d);
        parcel.writeList(this.f10116e);
    }
}
