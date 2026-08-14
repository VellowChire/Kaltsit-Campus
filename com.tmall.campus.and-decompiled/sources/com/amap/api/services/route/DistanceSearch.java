package com.amap.api.services.route;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.col.p094s.C4148be;
import com.amap.api.col.p094s.C4249j;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.IDistanceSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DistanceSearch {
    public static final String EXTENSIONS_ALL = "all";
    public static final String EXTENSIONS_BASE = "base";
    public static final int TYPE_DISTANCE = 0;
    public static final int TYPE_DRIVING_DISTANCE = 1;
    public static final int TYPE_WALK_DISTANCE = 3;

    /* JADX INFO: renamed from: a */
    private IDistanceSearch f9772a;

    public interface OnDistanceSearchListener {
        void onDistanceSearched(DistanceResult distanceResult, int i);
    }

    public DistanceSearch(Context context) throws AMapException {
        if (this.f9772a == null) {
            try {
                this.f9772a = new C4148be(context);
            } catch (Exception e) {
                e.printStackTrace();
                if (e instanceof AMapException) {
                    throw ((AMapException) e);
                }
            }
        }
    }

    public void setDistanceSearchListener(OnDistanceSearchListener onDistanceSearchListener) {
        IDistanceSearch iDistanceSearch = this.f9772a;
        if (iDistanceSearch != null) {
            iDistanceSearch.setDistanceSearchListener(onDistanceSearchListener);
        }
    }

    public DistanceResult calculateRouteDistance(DistanceQuery distanceQuery) throws AMapException {
        IDistanceSearch iDistanceSearch = this.f9772a;
        if (iDistanceSearch != null) {
            return iDistanceSearch.calculateRouteDistance(distanceQuery);
        }
        return null;
    }

    public void calculateRouteDistanceAsyn(DistanceQuery distanceQuery) {
        IDistanceSearch iDistanceSearch = this.f9772a;
        if (iDistanceSearch != null) {
            iDistanceSearch.calculateRouteDistanceAsyn(distanceQuery);
        }
    }

    public static class DistanceQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<DistanceQuery> CREATOR = new Parcelable.Creator<DistanceQuery>() { // from class: com.amap.api.services.route.DistanceSearch.DistanceQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DistanceQuery createFromParcel(Parcel parcel) {
                return m7058a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DistanceQuery[] newArray(int i) {
                return m7059a(i);
            }

            /* JADX INFO: renamed from: a */
            private static DistanceQuery m7058a(Parcel parcel) {
                return new DistanceQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static DistanceQuery[] m7059a(int i) {
                return new DistanceQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private int f9773a;

        /* JADX INFO: renamed from: b */
        private List<LatLonPoint> f9774b;

        /* JADX INFO: renamed from: c */
        private LatLonPoint f9775c;

        /* JADX INFO: renamed from: d */
        private String f9776d;

        /* JADX INFO: renamed from: e */
        private int f9777e;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DistanceQuery() {
            this.f9773a = 1;
            this.f9774b = new ArrayList();
            this.f9776d = "base";
            this.f9777e = 4;
        }

        public DistanceQuery(Parcel parcel) {
            this.f9773a = 1;
            this.f9774b = new ArrayList();
            this.f9776d = "base";
            this.f9777e = 4;
            this.f9773a = parcel.readInt();
            this.f9774b = parcel.createTypedArrayList(LatLonPoint.CREATOR);
            this.f9775c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
            this.f9776d = parcel.readString();
            this.f9777e = parcel.readInt();
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public DistanceQuery m86961clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "DistanceSearch", "DistanceQueryclone");
            }
            DistanceQuery distanceQuery = new DistanceQuery();
            distanceQuery.setType(this.f9773a);
            distanceQuery.setOrigins(this.f9774b);
            distanceQuery.setDestination(this.f9775c);
            distanceQuery.setExtensions(this.f9776d);
            distanceQuery.setMode(this.f9777e);
            return distanceQuery;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f9773a);
            parcel.writeTypedList(this.f9774b);
            parcel.writeParcelable(this.f9775c, i);
            parcel.writeString(this.f9776d);
            parcel.writeInt(this.f9777e);
        }

        public int getType() {
            return this.f9773a;
        }

        public List<LatLonPoint> getOrigins() {
            return this.f9774b;
        }

        public LatLonPoint getDestination() {
            return this.f9775c;
        }

        public void setType(int i) {
            this.f9773a = i;
        }

        public void setOrigins(List<LatLonPoint> list) {
            if (list != null) {
                this.f9774b = list;
            }
        }

        public void addOrigins(LatLonPoint... latLonPointArr) {
            for (LatLonPoint latLonPoint : latLonPointArr) {
                if (latLonPoint != null) {
                    this.f9774b.add(latLonPoint);
                }
            }
        }

        public void setDestination(LatLonPoint latLonPoint) {
            this.f9775c = latLonPoint;
        }

        public String getExtensions() {
            return this.f9776d;
        }

        public void setExtensions(String str) {
            this.f9776d = str;
        }

        public int getMode() {
            return this.f9777e;
        }

        public void setMode(int i) {
            this.f9777e = i;
        }
    }
}
