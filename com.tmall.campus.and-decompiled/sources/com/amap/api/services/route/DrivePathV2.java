package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DrivePathV2 extends Path implements Parcelable {
    public static final Parcelable.Creator<DrivePathV2> CREATOR = new Parcelable.Creator<DrivePathV2>() { // from class: com.amap.api.services.route.DrivePathV2.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DrivePathV2[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DrivePathV2 createFromParcel(Parcel parcel) {
            return m7063a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DrivePathV2 m7063a(Parcel parcel) {
            return new DrivePathV2(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9788a;

    /* JADX INFO: renamed from: b */
    private List<DriveStepV2> f9789b;

    /* JADX INFO: renamed from: c */
    private int f9790c;

    /* JADX INFO: renamed from: d */
    private Cost f9791d;

    /* JADX INFO: renamed from: e */
    private ElecConsumeInfo f9792e;

    /* JADX INFO: renamed from: f */
    private List<ChargeStationInfo> f9793f;

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ElecConsumeInfo getElecConsumeInfo() {
        return this.f9792e;
    }

    public void setElecConsumeInfo(ElecConsumeInfo elecConsumeInfo) {
        this.f9792e = elecConsumeInfo;
    }

    public List<ChargeStationInfo> getChargeStationInfo() {
        return this.f9793f;
    }

    public void setChargeStationInfo(List<ChargeStationInfo> list) {
        this.f9793f = list;
    }

    public Cost getCost() {
        return this.f9791d;
    }

    public void setCost(Cost cost) {
        this.f9791d = cost;
    }

    public String getStrategy() {
        return this.f9788a;
    }

    public void setStrategy(String str) {
        this.f9788a = str;
    }

    public List<DriveStepV2> getSteps() {
        return this.f9789b;
    }

    public void setSteps(List<DriveStepV2> list) {
        this.f9789b = list;
    }

    public int getRestriction() {
        return this.f9790c;
    }

    public void setRestriction(int i) {
        this.f9790c = i;
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f9789b);
    }

    public DrivePathV2(Parcel parcel) {
        super(parcel);
        this.f9789b = new ArrayList();
        this.f9793f = new ArrayList();
        this.f9788a = parcel.readString();
        this.f9789b = parcel.createTypedArrayList(DriveStepV2.CREATOR);
    }

    public DrivePathV2() {
        this.f9789b = new ArrayList();
        this.f9793f = new ArrayList();
    }
}
