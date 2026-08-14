package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class PoiItemExtension implements Parcelable {
    public static final Parcelable.Creator<PoiItemExtension> CREATOR = new Parcelable.Creator<PoiItemExtension>() { // from class: com.amap.api.services.poisearch.PoiItemExtension.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItemExtension createFromParcel(Parcel parcel) {
            return m7028a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItemExtension[] newArray(int i) {
            return m7029a(i);
        }

        /* JADX INFO: renamed from: a */
        private static PoiItemExtension m7028a(Parcel parcel) {
            return new PoiItemExtension(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static PoiItemExtension[] m7029a(int i) {
            return new PoiItemExtension[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9631a;

    /* JADX INFO: renamed from: b */
    private String f9632b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PoiItemExtension(String str, String str2) {
        this.f9631a = str;
        this.f9632b = str2;
    }

    public String getOpentime() {
        return this.f9631a;
    }

    public String getmRating() {
        return this.f9632b;
    }

    public PoiItemExtension(Parcel parcel) {
        this.f9631a = parcel.readString();
        this.f9632b = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9631a);
        parcel.writeString(this.f9632b);
    }
}
