package com.amap.api.services.cloud;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class CloudImage implements Parcelable {
    public static final Parcelable.Creator<CloudImage> CREATOR = new Parcelable.Creator<CloudImage>() { // from class: com.amap.api.services.cloud.CloudImage.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CloudImage createFromParcel(Parcel parcel) {
            return m6980a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CloudImage[] newArray(int i) {
            return m6981a(i);
        }

        /* JADX INFO: renamed from: a */
        private static CloudImage m6980a(Parcel parcel) {
            return new CloudImage(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static CloudImage[] m6981a(int i) {
            return new CloudImage[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9402a;

    /* JADX INFO: renamed from: b */
    private String f9403b;

    /* JADX INFO: renamed from: c */
    private String f9404c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudImage(String str, String str2, String str3) {
        this.f9402a = str;
        this.f9403b = str2;
        this.f9404c = str3;
    }

    public CloudImage(Parcel parcel) {
        this.f9402a = parcel.readString();
        this.f9403b = parcel.readString();
        this.f9404c = parcel.readString();
    }

    public String getId() {
        return this.f9402a;
    }

    public void setId(String str) {
        this.f9402a = str;
    }

    public String getPreurl() {
        return this.f9403b;
    }

    public void setPreurl(String str) {
        this.f9403b = str;
    }

    public String getUrl() {
        return this.f9404c;
    }

    public void setUrl(String str) {
        this.f9404c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9402a);
        parcel.writeString(this.f9403b);
        parcel.writeString(this.f9404c);
    }
}
