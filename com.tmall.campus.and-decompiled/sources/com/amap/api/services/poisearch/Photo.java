package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class Photo implements Parcelable {
    public static final Parcelable.Creator<Photo> CREATOR = new Parcelable.Creator<Photo>() { // from class: com.amap.api.services.poisearch.Photo.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Photo[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Photo createFromParcel(Parcel parcel) {
            return m7027a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static Photo m7027a(Parcel parcel) {
            return new Photo(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9629a;

    /* JADX INFO: renamed from: b */
    private String f9630b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Photo() {
    }

    public Photo(String str, String str2) {
        this.f9629a = str;
        this.f9630b = str2;
    }

    public final String getTitle() {
        return this.f9629a;
    }

    public final void setTitle(String str) {
        this.f9629a = str;
    }

    public final String getUrl() {
        return this.f9630b;
    }

    public final void setUrl(String str) {
        this.f9630b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9629a);
        parcel.writeString(this.f9630b);
    }

    public Photo(Parcel parcel) {
        this.f9629a = parcel.readString();
        this.f9630b = parcel.readString();
    }
}
