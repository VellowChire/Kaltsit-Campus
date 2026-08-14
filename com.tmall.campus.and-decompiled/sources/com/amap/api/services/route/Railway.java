package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class Railway implements Parcelable {
    public static final Parcelable.Creator<Railway> CREATOR = new Parcelable.Creator<Railway>() { // from class: com.amap.api.services.route.Railway.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Railway createFromParcel(Parcel parcel) {
            return m7075a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Railway[] newArray(int i) {
            return m7076a(i);
        }

        /* JADX INFO: renamed from: a */
        private static Railway m7075a(Parcel parcel) {
            return new Railway(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static Railway[] m7076a(int i) {
            return new Railway[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9843a;

    /* JADX INFO: renamed from: b */
    private String f9844b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Railway() {
    }

    public String getID() {
        return this.f9843a;
    }

    public String getName() {
        return this.f9844b;
    }

    public void setID(String str) {
        this.f9843a = str;
    }

    public void setName(String str) {
        this.f9844b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9843a);
        parcel.writeString(this.f9844b);
    }

    public Railway(Parcel parcel) {
        this.f9843a = parcel.readString();
        this.f9844b = parcel.readString();
    }
}
