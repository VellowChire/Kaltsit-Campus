package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DrivePath extends Path implements Parcelable {
    public static final Parcelable.Creator<DrivePath> CREATOR = new Parcelable.Creator<DrivePath>() { // from class: com.amap.api.services.route.DrivePath.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DrivePath[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DrivePath createFromParcel(Parcel parcel) {
            return m7062a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DrivePath m7062a(Parcel parcel) {
            return new DrivePath(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9782a;

    /* JADX INFO: renamed from: b */
    private float f9783b;

    /* JADX INFO: renamed from: c */
    private float f9784c;

    /* JADX INFO: renamed from: d */
    private int f9785d;

    /* JADX INFO: renamed from: e */
    private List<DriveStep> f9786e;

    /* JADX INFO: renamed from: f */
    private int f9787f;

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getStrategy() {
        return this.f9782a;
    }

    public void setStrategy(String str) {
        this.f9782a = str;
    }

    public float getTolls() {
        return this.f9783b;
    }

    public void setTolls(float f) {
        this.f9783b = f;
    }

    public float getTollDistance() {
        return this.f9784c;
    }

    public void setTollDistance(float f) {
        this.f9784c = f;
    }

    public int getTotalTrafficlights() {
        return this.f9785d;
    }

    public void setTotalTrafficlights(int i) {
        this.f9785d = i;
    }

    public List<DriveStep> getSteps() {
        return this.f9786e;
    }

    public void setSteps(List<DriveStep> list) {
        this.f9786e = list;
    }

    public int getRestriction() {
        return this.f9787f;
    }

    public void setRestriction(int i) {
        this.f9787f = i;
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f9782a);
        parcel.writeFloat(this.f9783b);
        parcel.writeFloat(this.f9784c);
        parcel.writeTypedList(this.f9786e);
        parcel.writeInt(this.f9785d);
    }

    public DrivePath(Parcel parcel) {
        super(parcel);
        this.f9786e = new ArrayList();
        this.f9782a = parcel.readString();
        this.f9783b = parcel.readFloat();
        this.f9784c = parcel.readFloat();
        this.f9786e = parcel.createTypedArrayList(DriveStep.CREATOR);
        this.f9785d = parcel.readInt();
    }

    public DrivePath() {
        this.f9786e = new ArrayList();
    }
}
