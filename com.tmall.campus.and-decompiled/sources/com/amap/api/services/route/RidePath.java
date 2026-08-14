package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RidePath extends Path implements Parcelable {
    public static final Parcelable.Creator<RidePath> CREATOR = new Parcelable.Creator<RidePath>() { // from class: com.amap.api.services.route.RidePath.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RidePath[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RidePath createFromParcel(Parcel parcel) {
            return m7081a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RidePath m7081a(Parcel parcel) {
            return new RidePath(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private List<RideStep> f9855a;

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<RideStep> getSteps() {
        return this.f9855a;
    }

    public void setSteps(List<RideStep> list) {
        this.f9855a = list;
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f9855a);
    }

    public RidePath(Parcel parcel) {
        super(parcel);
        this.f9855a = new ArrayList();
        this.f9855a = parcel.createTypedArrayList(RideStep.CREATOR);
    }

    public RidePath() {
        this.f9855a = new ArrayList();
    }
}
