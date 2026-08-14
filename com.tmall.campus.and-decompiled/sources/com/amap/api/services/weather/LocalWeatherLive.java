package com.amap.api.services.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class LocalWeatherLive implements Parcelable {
    public static final Parcelable.Creator<LocalWeatherLive> CREATOR = new Parcelable.Creator<LocalWeatherLive>() { // from class: com.amap.api.services.weather.LocalWeatherLive.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LocalWeatherLive[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LocalWeatherLive createFromParcel(Parcel parcel) {
            return m7146a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static LocalWeatherLive m7146a(Parcel parcel) {
            return new LocalWeatherLive(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f10119a;

    /* JADX INFO: renamed from: b */
    private String f10120b;

    /* JADX INFO: renamed from: c */
    private String f10121c;

    /* JADX INFO: renamed from: d */
    private String f10122d;

    /* JADX INFO: renamed from: e */
    private String f10123e;

    /* JADX INFO: renamed from: f */
    private String f10124f;

    /* JADX INFO: renamed from: g */
    private String f10125g;

    /* JADX INFO: renamed from: h */
    private String f10126h;

    /* JADX INFO: renamed from: i */
    private String f10127i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LocalWeatherLive() {
    }

    public LocalWeatherLive(Parcel parcel) {
        this.f10119a = parcel.readString();
        this.f10120b = parcel.readString();
        this.f10121c = parcel.readString();
        this.f10122d = parcel.readString();
        this.f10123e = parcel.readString();
        this.f10124f = parcel.readString();
        this.f10125g = parcel.readString();
        this.f10126h = parcel.readString();
        this.f10127i = parcel.readString();
    }

    public String getProvince() {
        return this.f10119a;
    }

    public String getCity() {
        return this.f10120b;
    }

    public String getAdCode() {
        return this.f10121c;
    }

    public String getWeather() {
        return this.f10122d;
    }

    public String getTemperature() {
        return this.f10123e;
    }

    public String getWindDirection() {
        return this.f10124f;
    }

    public String getWindPower() {
        return this.f10125g;
    }

    public String getHumidity() {
        return this.f10126h;
    }

    public String getReportTime() {
        return this.f10127i;
    }

    public void setProvince(String str) {
        this.f10119a = str;
    }

    public void setCity(String str) {
        this.f10120b = str;
    }

    public void setAdCode(String str) {
        this.f10121c = str;
    }

    public void setWeather(String str) {
        this.f10122d = str;
    }

    public void setTemperature(String str) {
        this.f10123e = str;
    }

    public void setWindDirection(String str) {
        this.f10124f = str;
    }

    public void setWindPower(String str) {
        this.f10125g = str;
    }

    public void setHumidity(String str) {
        this.f10126h = str;
    }

    public void setReportTime(String str) {
        this.f10127i = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10119a);
        parcel.writeString(this.f10120b);
        parcel.writeString(this.f10121c);
        parcel.writeString(this.f10122d);
        parcel.writeString(this.f10123e);
        parcel.writeString(this.f10124f);
        parcel.writeString(this.f10125g);
        parcel.writeString(this.f10126h);
        parcel.writeString(this.f10127i);
    }
}
