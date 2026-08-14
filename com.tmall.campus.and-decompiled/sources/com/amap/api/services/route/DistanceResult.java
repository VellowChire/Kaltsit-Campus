package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.DistanceSearch;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DistanceResult implements Parcelable {
    public static final Parcelable.Creator<DistanceResult> CREATOR = new Parcelable.Creator<DistanceResult>() { // from class: com.amap.api.services.route.DistanceResult.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistanceResult createFromParcel(Parcel parcel) {
            return m7056a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistanceResult[] newArray(int i) {
            return m7057a(i);
        }

        /* JADX INFO: renamed from: a */
        private static DistanceResult m7056a(Parcel parcel) {
            return new DistanceResult(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DistanceResult[] m7057a(int i) {
            return new DistanceResult[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private DistanceSearch.DistanceQuery f9770a;

    /* JADX INFO: renamed from: b */
    private List<DistanceItem> f9771b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DistanceResult() {
        this.f9771b = null;
    }

    public DistanceResult(Parcel parcel) {
        this.f9771b = null;
        this.f9771b = parcel.createTypedArrayList(DistanceItem.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f9771b);
    }

    public void setDistanceQuery(DistanceSearch.DistanceQuery distanceQuery) {
        this.f9770a = distanceQuery;
    }

    public DistanceSearch.DistanceQuery getDistanceQuery() {
        return this.f9770a;
    }

    public List<DistanceItem> getDistanceResults() {
        return this.f9771b;
    }

    public void setDistanceResults(List<DistanceItem> list) {
        this.f9771b = list;
    }
}
