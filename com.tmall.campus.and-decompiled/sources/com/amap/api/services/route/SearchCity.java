package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class SearchCity implements Parcelable {
    public static final Parcelable.Creator<SearchCity> CREATOR = new Parcelable.Creator<SearchCity>() { // from class: com.amap.api.services.route.SearchCity.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SearchCity[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SearchCity createFromParcel(Parcel parcel) {
            return m7122a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static SearchCity m7122a(Parcel parcel) {
            return new SearchCity(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f10006a;

    /* JADX INFO: renamed from: b */
    private String f10007b;

    /* JADX INFO: renamed from: c */
    private String f10008c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getSearchCityName() {
        return this.f10006a;
    }

    public void setSearchCityName(String str) {
        this.f10006a = str;
    }

    public String getSearchCitycode() {
        return this.f10007b;
    }

    public void setSearchCitycode(String str) {
        this.f10007b = str;
    }

    public String getSearchCityAdCode() {
        return this.f10008c;
    }

    public void setSearchCityhAdCode(String str) {
        this.f10008c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10006a);
        parcel.writeString(this.f10007b);
        parcel.writeString(this.f10008c);
    }

    public SearchCity(Parcel parcel) {
        this.f10006a = parcel.readString();
        this.f10007b = parcel.readString();
        this.f10008c = parcel.readString();
    }

    public SearchCity() {
    }
}
