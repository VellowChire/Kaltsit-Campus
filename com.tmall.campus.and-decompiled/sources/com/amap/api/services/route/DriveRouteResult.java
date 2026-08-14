package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DriveRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<DriveRouteResult> CREATOR = new Parcelable.Creator<DriveRouteResult>() { // from class: com.amap.api.services.route.DriveRouteResult.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveRouteResult createFromParcel(Parcel parcel) {
            return m7068a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveRouteResult[] newArray(int i) {
            return m7069a(i);
        }

        /* JADX INFO: renamed from: a */
        private static DriveRouteResult m7068a(Parcel parcel) {
            return new DriveRouteResult(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DriveRouteResult[] m7069a(int i) {
            return new DriveRouteResult[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private float f9805a;

    /* JADX INFO: renamed from: b */
    private List<DrivePath> f9806b;

    /* JADX INFO: renamed from: c */
    private RouteSearch.DriveRouteQuery f9807c;

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getTaxiCost() {
        return this.f9805a;
    }

    public void setTaxiCost(float f) {
        this.f9805a = f;
    }

    public List<DrivePath> getPaths() {
        return this.f9806b;
    }

    public void setPaths(List<DrivePath> list) {
        this.f9806b = list;
    }

    public RouteSearch.DriveRouteQuery getDriveQuery() {
        return this.f9807c;
    }

    public void setDriveQuery(RouteSearch.DriveRouteQuery driveRouteQuery) {
        this.f9807c = driveRouteQuery;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.f9805a);
        parcel.writeTypedList(this.f9806b);
        parcel.writeParcelable(this.f9807c, i);
    }

    public DriveRouteResult(Parcel parcel) {
        super(parcel);
        this.f9806b = new ArrayList();
        this.f9805a = parcel.readFloat();
        this.f9806b = parcel.createTypedArrayList(DrivePath.CREATOR);
        this.f9807c = (RouteSearch.DriveRouteQuery) parcel.readParcelable(RouteSearch.DriveRouteQuery.class.getClassLoader());
    }

    public DriveRouteResult() {
        this.f9806b = new ArrayList();
    }
}
