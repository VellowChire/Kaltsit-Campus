package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearchV2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DriveRouteResultV2 extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<DriveRouteResultV2> CREATOR = new Parcelable.Creator<DriveRouteResultV2>() { // from class: com.amap.api.services.route.DriveRouteResultV2.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveRouteResultV2 createFromParcel(Parcel parcel) {
            return m7070a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveRouteResultV2[] newArray(int i) {
            return m7071a(i);
        }

        /* JADX INFO: renamed from: a */
        private static DriveRouteResultV2 m7070a(Parcel parcel) {
            return new DriveRouteResultV2(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DriveRouteResultV2[] m7071a(int i) {
            return new DriveRouteResultV2[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private float f9808a;

    /* JADX INFO: renamed from: b */
    private List<DrivePathV2> f9809b;

    /* JADX INFO: renamed from: c */
    private RouteSearchV2.DriveRouteQuery f9810c;

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getTaxiCost() {
        return this.f9808a;
    }

    public void setTaxiCost(float f) {
        this.f9808a = f;
    }

    public List<DrivePathV2> getPaths() {
        return this.f9809b;
    }

    public void setPaths(List<DrivePathV2> list) {
        this.f9809b = list;
    }

    public RouteSearchV2.DriveRouteQuery getDriveQuery() {
        return this.f9810c;
    }

    public void setDriveQuery(RouteSearchV2.DriveRouteQuery driveRouteQuery) {
        this.f9810c = driveRouteQuery;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.f9808a);
        parcel.writeTypedList(this.f9809b);
        parcel.writeParcelable(this.f9810c, i);
    }

    public DriveRouteResultV2(Parcel parcel) {
        super(parcel);
        this.f9809b = new ArrayList();
        this.f9808a = parcel.readFloat();
        this.f9809b = parcel.createTypedArrayList(DrivePathV2.CREATOR);
        this.f9810c = (RouteSearchV2.DriveRouteQuery) parcel.readParcelable(RouteSearchV2.DriveRouteQuery.class.getClassLoader());
    }

    public DriveRouteResultV2() {
        this.f9809b = new ArrayList();
    }
}
