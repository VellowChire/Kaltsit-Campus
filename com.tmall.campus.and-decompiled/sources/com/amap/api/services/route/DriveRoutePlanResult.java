package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DriveRoutePlanResult extends RoutePlanResult implements Parcelable {
    public static final Parcelable.Creator<DriveRoutePlanResult> CREATOR = new Parcelable.Creator<DriveRoutePlanResult>() { // from class: com.amap.api.services.route.DriveRoutePlanResult.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveRoutePlanResult createFromParcel(Parcel parcel) {
            return m7066a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveRoutePlanResult[] newArray(int i) {
            return m7067a(i);
        }

        /* JADX INFO: renamed from: a */
        private static DriveRoutePlanResult m7066a(Parcel parcel) {
            return new DriveRoutePlanResult(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DriveRoutePlanResult[] m7067a(int i) {
            return new DriveRoutePlanResult[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private List<DrivePlanPath> f9802a;

    /* JADX INFO: renamed from: b */
    private List<TimeInfo> f9803b;

    /* JADX INFO: renamed from: c */
    private RouteSearch.DrivePlanQuery f9804c;

    @Override // com.amap.api.services.route.RoutePlanResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<DrivePlanPath> getPaths() {
        return this.f9802a;
    }

    public void setPaths(List<DrivePlanPath> list) {
        this.f9802a = list;
    }

    public List<TimeInfo> getTimeInfos() {
        return this.f9803b;
    }

    public void setTimeInfos(List<TimeInfo> list) {
        this.f9803b = list;
    }

    public void setDrivePlanQuery(RouteSearch.DrivePlanQuery drivePlanQuery) {
        this.f9804c = drivePlanQuery;
        RouteSearch.FromAndTo fromAndTo = drivePlanQuery.getFromAndTo();
        if (fromAndTo != null) {
            setStartPos(fromAndTo.getFrom());
            setTargetPos(fromAndTo.getTo());
        }
    }

    @Override // com.amap.api.services.route.RoutePlanResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f9802a);
        parcel.writeTypedList(this.f9803b);
        parcel.writeParcelable(this.f9804c, i);
    }

    public DriveRoutePlanResult(Parcel parcel) {
        super(parcel);
        this.f9802a = new ArrayList();
        this.f9803b = new ArrayList();
        this.f9802a = parcel.createTypedArrayList(DrivePlanPath.CREATOR);
        this.f9803b = parcel.createTypedArrayList(TimeInfo.CREATOR);
        this.f9804c = (RouteSearch.DrivePlanQuery) parcel.readParcelable(RouteSearch.DrivePlanQuery.class.getClassLoader());
    }

    public DriveRoutePlanResult() {
        this.f9802a = new ArrayList();
        this.f9803b = new ArrayList();
    }
}
