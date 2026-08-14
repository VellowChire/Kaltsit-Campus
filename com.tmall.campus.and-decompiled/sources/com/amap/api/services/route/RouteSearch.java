package com.amap.api.services.route;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.col.p094s.C4156bm;
import com.amap.api.col.p094s.C4249j;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.IRouteSearch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class RouteSearch {
    public static final int BUS_COMFORTABLE = 4;
    public static final int BUS_DEFAULT = 0;
    public static final int BUS_LEASE_CHANGE = 2;
    public static final int BUS_LEASE_WALK = 3;
    public static final int BUS_NO_SUBWAY = 5;
    public static final int BUS_SAVE_MONEY = 1;
    public static final int BusComfortable = 4;
    public static final int BusDefault = 0;
    public static final int BusLeaseChange = 2;
    public static final int BusLeaseWalk = 3;
    public static final int BusNoSubway = 5;
    public static final int BusSaveMoney = 1;
    public static final int DRIVEING_PLAN_AVOID_CONGESTION_CHOICE_HIGHWAY = 9;
    public static final int DRIVEING_PLAN_AVOID_CONGESTION_FASTEST_SAVE_MONEY = 11;
    public static final int DRIVEING_PLAN_AVOID_CONGESTION_NO_HIGHWAY = 4;
    public static final int DRIVEING_PLAN_AVOID_CONGESTION_SAVE_MONEY = 6;
    public static final int DRIVEING_PLAN_AVOID_CONGESTION_SAVE_MONEY_NO_HIGHWAY = 7;
    public static final int DRIVEING_PLAN_CHOICE_HIGHWAY = 8;
    public static final int DRIVEING_PLAN_DEFAULT = 1;
    public static final int DRIVEING_PLAN_FASTEST_SHORTEST = 10;
    public static final int DRIVEING_PLAN_NO_HIGHWAY = 2;
    public static final int DRIVEING_PLAN_SAVE_MONEY = 3;
    public static final int DRIVEING_PLAN_SAVE_MONEY_NO_HIGHWAY = 5;
    public static final String DRIVING_EXCLUDE_FERRY = "ferry";
    public static final String DRIVING_EXCLUDE_MOTORWAY = "motorway";
    public static final String DRIVING_EXCLUDE_TOLL = "toll";
    public static final int DRIVING_MULTI_CHOICE_AVOID_CONGESTION = 12;
    public static final int DRIVING_MULTI_CHOICE_AVOID_CONGESTION_NO_HIGHWAY = 15;
    public static final int DRIVING_MULTI_CHOICE_AVOID_CONGESTION_NO_HIGHWAY_SAVE_MONEY = 18;
    public static final int DRIVING_MULTI_CHOICE_AVOID_CONGESTION_SAVE_MONEY = 17;
    public static final int DRIVING_MULTI_CHOICE_HIGHWAY = 19;
    public static final int DRIVING_MULTI_CHOICE_HIGHWAY_AVOID_CONGESTION = 20;
    public static final int DRIVING_MULTI_CHOICE_NO_HIGHWAY = 13;
    public static final int DRIVING_MULTI_CHOICE_SAVE_MONEY = 14;
    public static final int DRIVING_MULTI_CHOICE_SAVE_MONEY_NO_HIGHWAY = 16;
    public static final int DRIVING_MULTI_STRATEGY_FASTEST_SAVE_MONEY_SHORTEST = 5;
    public static final int DRIVING_MULTI_STRATEGY_FASTEST_SHORTEST = 11;
    public static final int DRIVING_MULTI_STRATEGY_FASTEST_SHORTEST_AVOID_CONGESTION = 10;
    public static final int DRIVING_NORMAL_CAR = 0;
    public static final int DRIVING_PLUGIN_HYBRID_CAR = 2;
    public static final int DRIVING_PURE_ELECTRIC_VEHICLE = 1;
    public static final int DRIVING_SINGLE_AVOID_CONGESTION = 4;
    public static final int DRIVING_SINGLE_DEFAULT = 0;
    public static final int DRIVING_SINGLE_NO_EXPRESSWAYS = 3;
    public static final int DRIVING_SINGLE_NO_HIGHWAY = 6;
    public static final int DRIVING_SINGLE_NO_HIGHWAY_SAVE_MONEY = 7;
    public static final int DRIVING_SINGLE_NO_HIGHWAY_SAVE_MONEY_AVOID_CONGESTION = 9;
    public static final int DRIVING_SINGLE_SAVE_MONEY = 1;
    public static final int DRIVING_SINGLE_SAVE_MONEY_AVOID_CONGESTION = 8;
    public static final int DRIVING_SINGLE_SHORTEST = 2;
    public static final int DrivingAvoidCongestion = 4;
    public static final int DrivingDefault = 0;
    public static final int DrivingMultiStrategy = 5;
    public static final int DrivingNoExpressways = 3;
    public static final int DrivingNoHighAvoidCongestionSaveMoney = 9;
    public static final int DrivingNoHighWay = 6;
    public static final int DrivingNoHighWaySaveMoney = 7;
    public static final int DrivingSaveMoney = 1;
    public static final int DrivingSaveMoneyAvoidCongestion = 8;
    public static final int DrivingShortDistance = 2;
    public static final String EXTENSIONS_ALL = "all";
    public static final String EXTENSIONS_BASE = "base";
    public static final int RIDING_DEFAULT = 0;
    public static final int RIDING_FAST = 2;
    public static final int RIDING_RECOMMEND = 1;
    public static final int RidingDefault = 0;
    public static final int RidingFast = 2;
    public static final int RidingRecommend = 1;
    public static final int TRUCK_AVOID_CONGESTION = 1;
    public static final int TRUCK_AVOID_CONGESTION_CHOICE_HIGHWAY = 9;
    public static final int TRUCK_AVOID_CONGESTION_NO_HIGHWAY = 4;
    public static final int TRUCK_AVOID_CONGESTION__SAVE_MONEY = 6;
    public static final int TRUCK_AVOID_CONGESTION__SAVE_MONEY_NO_HIGHWAY = 7;
    public static final int TRUCK_CHOICE_HIGHWAY = 8;
    public static final int TRUCK_NO_HIGHWAY = 2;
    public static final int TRUCK_SAVE_MONEY = 3;
    public static final int TRUCK_SAVE_MONEY_NO_HIGHWAY = 5;
    public static final int TRUCK_SIZE_HEAVY = 4;
    public static final int TRUCK_SIZE_LIGHT = 2;
    public static final int TRUCK_SIZE_MEDIUM = 3;
    public static final int TRUCK_SIZE_MINI = 1;
    public static final int WALK_DEFAULT = 0;
    public static final int WALK_MULTI_PATH = 1;
    public static final int WalkDefault = 0;
    public static final int WalkMultipath = 1;

    /* JADX INFO: renamed from: a */
    private IRouteSearch f9890a;

    public interface OnRoutePlanSearchListener {
        void onDriveRoutePlanSearched(DriveRoutePlanResult driveRoutePlanResult, int i);
    }

    public interface OnRouteSearchListener {
        void onBusRouteSearched(BusRouteResult busRouteResult, int i);

        void onDriveRouteSearched(DriveRouteResult driveRouteResult, int i);

        void onRideRouteSearched(RideRouteResult rideRouteResult, int i);

        void onWalkRouteSearched(WalkRouteResult walkRouteResult, int i);
    }

    public interface OnTruckRouteSearchListener {
        void onTruckRouteSearched(TruckRouteRestult truckRouteRestult, int i);
    }

    public RouteSearch(Context context) throws AMapException {
        if (this.f9890a == null) {
            try {
                this.f9890a = new C4156bm(context);
            } catch (Exception e) {
                e.printStackTrace();
                if (e instanceof AMapException) {
                    throw ((AMapException) e);
                }
            }
        }
    }

    public void setRouteSearchListener(OnRouteSearchListener onRouteSearchListener) {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            iRouteSearch.setRouteSearchListener(onRouteSearchListener);
        }
    }

    public void setOnTruckRouteSearchListener(OnTruckRouteSearchListener onTruckRouteSearchListener) {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            iRouteSearch.setOnTruckRouteSearchListener(onTruckRouteSearchListener);
        }
    }

    public void setOnRoutePlanSearchListener(OnRoutePlanSearchListener onRoutePlanSearchListener) {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            iRouteSearch.setOnRoutePlanSearchListener(onRoutePlanSearchListener);
        }
    }

    public WalkRouteResult calculateWalkRoute(WalkRouteQuery walkRouteQuery) throws AMapException {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            return iRouteSearch.calculateWalkRoute(walkRouteQuery);
        }
        return null;
    }

    public void calculateWalkRouteAsyn(WalkRouteQuery walkRouteQuery) {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            iRouteSearch.calculateWalkRouteAsyn(walkRouteQuery);
        }
    }

    public BusRouteResult calculateBusRoute(BusRouteQuery busRouteQuery) throws AMapException {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            return iRouteSearch.calculateBusRoute(busRouteQuery);
        }
        return null;
    }

    public void calculateBusRouteAsyn(BusRouteQuery busRouteQuery) {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            iRouteSearch.calculateBusRouteAsyn(busRouteQuery);
        }
    }

    public DriveRouteResult calculateDriveRoute(DriveRouteQuery driveRouteQuery) throws AMapException {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            return iRouteSearch.calculateDriveRoute(driveRouteQuery);
        }
        return null;
    }

    public void calculateDriveRouteAsyn(DriveRouteQuery driveRouteQuery) {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            iRouteSearch.calculateDriveRouteAsyn(driveRouteQuery);
        }
    }

    public void calculateRideRouteAsyn(RideRouteQuery rideRouteQuery) {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            iRouteSearch.calculateRideRouteAsyn(rideRouteQuery);
        }
    }

    public RideRouteResult calculateRideRoute(RideRouteQuery rideRouteQuery) throws AMapException {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            return iRouteSearch.calculateRideRoute(rideRouteQuery);
        }
        return null;
    }

    public TruckRouteRestult calculateTruckRoute(TruckRouteQuery truckRouteQuery) throws AMapException {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            return iRouteSearch.calculateTruckRoute(truckRouteQuery);
        }
        return null;
    }

    public void calculateTruckRouteAsyn(TruckRouteQuery truckRouteQuery) {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            iRouteSearch.calculateTruckRouteAsyn(truckRouteQuery);
        }
    }

    public DriveRoutePlanResult calculateDrivePlan(DrivePlanQuery drivePlanQuery) throws AMapException {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            return iRouteSearch.calculateDrivePlan(drivePlanQuery);
        }
        return null;
    }

    public void calculateDrivePlanAsyn(DrivePlanQuery drivePlanQuery) {
        IRouteSearch iRouteSearch = this.f9890a;
        if (iRouteSearch != null) {
            iRouteSearch.calculateDrivePlanAsyn(drivePlanQuery);
        }
    }

    public static class FromAndTo implements Parcelable, Cloneable {
        public static final Parcelable.Creator<FromAndTo> CREATOR = new Parcelable.Creator<FromAndTo>() { // from class: com.amap.api.services.route.RouteSearch.FromAndTo.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromAndTo createFromParcel(Parcel parcel) {
                return m7102a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromAndTo[] newArray(int i) {
                return m7103a(i);
            }

            /* JADX INFO: renamed from: a */
            private static FromAndTo m7102a(Parcel parcel) {
                return new FromAndTo(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static FromAndTo[] m7103a(int i) {
                return new FromAndTo[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private LatLonPoint f9913a;

        /* JADX INFO: renamed from: b */
        private LatLonPoint f9914b;

        /* JADX INFO: renamed from: c */
        private String f9915c;

        /* JADX INFO: renamed from: d */
        private String f9916d;

        /* JADX INFO: renamed from: e */
        private String f9917e;

        /* JADX INFO: renamed from: f */
        private String f9918f;

        /* JADX INFO: renamed from: g */
        private String f9919g;

        /* JADX INFO: renamed from: h */
        private String f9920h;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public FromAndTo(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f9913a = latLonPoint;
            this.f9914b = latLonPoint2;
        }

        public LatLonPoint getFrom() {
            return this.f9913a;
        }

        public LatLonPoint getTo() {
            return this.f9914b;
        }

        public String getStartPoiID() {
            return this.f9915c;
        }

        public void setStartPoiID(String str) {
            this.f9915c = str;
        }

        public String getDestinationPoiID() {
            return this.f9916d;
        }

        public void setDestinationPoiID(String str) {
            this.f9916d = str;
        }

        public String getOriginType() {
            return this.f9917e;
        }

        public void setOriginType(String str) {
            this.f9917e = str;
        }

        public String getDestinationType() {
            return this.f9918f;
        }

        public void setDestinationType(String str) {
            this.f9918f = str;
        }

        public String getPlateProvince() {
            return this.f9919g;
        }

        public void setPlateProvince(String str) {
            this.f9919g = str;
        }

        public String getPlateNumber() {
            return this.f9920h;
        }

        public void setPlateNumber(String str) {
            this.f9920h = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9913a, i);
            parcel.writeParcelable(this.f9914b, i);
            parcel.writeString(this.f9915c);
            parcel.writeString(this.f9916d);
            parcel.writeString(this.f9917e);
            parcel.writeString(this.f9918f);
        }

        public FromAndTo(Parcel parcel) {
            this.f9913a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
            this.f9914b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
            this.f9915c = parcel.readString();
            this.f9916d = parcel.readString();
            this.f9917e = parcel.readString();
            this.f9918f = parcel.readString();
        }

        public FromAndTo() {
        }

        public int hashCode() {
            String str = this.f9916d;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            LatLonPoint latLonPoint = this.f9913a;
            int iHashCode2 = (iHashCode + (latLonPoint == null ? 0 : latLonPoint.hashCode())) * 31;
            String str2 = this.f9915c;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            LatLonPoint latLonPoint2 = this.f9914b;
            int iHashCode4 = (iHashCode3 + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
            String str3 = this.f9917e;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f9918f;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            FromAndTo fromAndTo = (FromAndTo) obj;
            String str = this.f9916d;
            if (str == null) {
                if (fromAndTo.f9916d != null) {
                    return false;
                }
            } else if (!str.equals(fromAndTo.f9916d)) {
                return false;
            }
            LatLonPoint latLonPoint = this.f9913a;
            if (latLonPoint == null) {
                if (fromAndTo.f9913a != null) {
                    return false;
                }
            } else if (!latLonPoint.equals(fromAndTo.f9913a)) {
                return false;
            }
            String str2 = this.f9915c;
            if (str2 == null) {
                if (fromAndTo.f9915c != null) {
                    return false;
                }
            } else if (!str2.equals(fromAndTo.f9915c)) {
                return false;
            }
            LatLonPoint latLonPoint2 = this.f9914b;
            if (latLonPoint2 == null) {
                if (fromAndTo.f9914b != null) {
                    return false;
                }
            } else if (!latLonPoint2.equals(fromAndTo.f9914b)) {
                return false;
            }
            String str3 = this.f9917e;
            if (str3 == null) {
                if (fromAndTo.f9917e != null) {
                    return false;
                }
            } else if (!str3.equals(fromAndTo.f9917e)) {
                return false;
            }
            String str4 = this.f9918f;
            if (str4 == null) {
                if (fromAndTo.f9918f != null) {
                    return false;
                }
            } else if (!str4.equals(fromAndTo.f9918f)) {
                return false;
            }
            return true;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public FromAndTo m86965clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearch", "FromAndToclone");
            }
            FromAndTo fromAndTo = new FromAndTo(this.f9913a, this.f9914b);
            fromAndTo.setStartPoiID(this.f9915c);
            fromAndTo.setDestinationPoiID(this.f9916d);
            fromAndTo.setOriginType(this.f9917e);
            fromAndTo.setDestinationType(this.f9918f);
            return fromAndTo;
        }
    }

    public static class BusRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<BusRouteQuery> CREATOR = new Parcelable.Creator<BusRouteQuery>() { // from class: com.amap.api.services.route.RouteSearch.BusRouteQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BusRouteQuery createFromParcel(Parcel parcel) {
                return m7096a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BusRouteQuery[] newArray(int i) {
                return m7097a(i);
            }

            /* JADX INFO: renamed from: a */
            private static BusRouteQuery m7096a(Parcel parcel) {
                return new BusRouteQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static BusRouteQuery[] m7097a(int i) {
                return new BusRouteQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private FromAndTo f9891a;

        /* JADX INFO: renamed from: b */
        private int f9892b;

        /* JADX INFO: renamed from: c */
        private String f9893c;

        /* JADX INFO: renamed from: d */
        private String f9894d;

        /* JADX INFO: renamed from: e */
        private int f9895e;

        /* JADX INFO: renamed from: f */
        private String f9896f;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public BusRouteQuery(FromAndTo fromAndTo, int i, String str, int i2) {
            this.f9896f = "base";
            this.f9891a = fromAndTo;
            this.f9892b = i;
            this.f9893c = str;
            this.f9895e = i2;
        }

        public FromAndTo getFromAndTo() {
            return this.f9891a;
        }

        public int getMode() {
            return this.f9892b;
        }

        public String getCity() {
            return this.f9893c;
        }

        public int getNightFlag() {
            return this.f9895e;
        }

        public String getCityd() {
            return this.f9894d;
        }

        public void setCityd(String str) {
            this.f9894d = str;
        }

        public String getExtensions() {
            return this.f9896f;
        }

        public void setExtensions(String str) {
            this.f9896f = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9891a, i);
            parcel.writeInt(this.f9892b);
            parcel.writeString(this.f9893c);
            parcel.writeInt(this.f9895e);
            parcel.writeString(this.f9894d);
            parcel.writeString(this.f9896f);
        }

        public BusRouteQuery(Parcel parcel) {
            this.f9896f = "base";
            this.f9891a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f9892b = parcel.readInt();
            this.f9893c = parcel.readString();
            this.f9895e = parcel.readInt();
            this.f9894d = parcel.readString();
            this.f9896f = parcel.readString();
        }

        public BusRouteQuery() {
            this.f9896f = "base";
        }

        public int hashCode() {
            String str = this.f9893c;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            FromAndTo fromAndTo = this.f9891a;
            int iHashCode2 = (((((iHashCode + (fromAndTo == null ? 0 : fromAndTo.hashCode())) * 31) + this.f9892b) * 31) + this.f9895e) * 31;
            String str2 = this.f9894d;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            BusRouteQuery busRouteQuery = (BusRouteQuery) obj;
            String str = this.f9893c;
            if (str == null) {
                if (busRouteQuery.f9893c != null) {
                    return false;
                }
            } else if (!str.equals(busRouteQuery.f9893c)) {
                return false;
            }
            String str2 = this.f9894d;
            if (str2 == null) {
                if (busRouteQuery.f9894d != null) {
                    return false;
                }
            } else if (!str2.equals(busRouteQuery.f9894d)) {
                return false;
            }
            String str3 = this.f9896f;
            if (str3 == null) {
                if (busRouteQuery.f9896f != null) {
                    return false;
                }
            } else if (!str3.equals(busRouteQuery.f9896f)) {
                return false;
            }
            FromAndTo fromAndTo = this.f9891a;
            if (fromAndTo == null) {
                if (busRouteQuery.f9891a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(busRouteQuery.f9891a)) {
                return false;
            }
            return this.f9892b == busRouteQuery.f9892b && this.f9895e == busRouteQuery.f9895e;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public BusRouteQuery m86962clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearch", "BusRouteQueryclone");
            }
            BusRouteQuery busRouteQuery = new BusRouteQuery(this.f9891a, this.f9892b, this.f9893c, this.f9895e);
            busRouteQuery.setCityd(this.f9894d);
            busRouteQuery.setExtensions(this.f9896f);
            return busRouteQuery;
        }
    }

    public static class WalkRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<WalkRouteQuery> CREATOR = new Parcelable.Creator<WalkRouteQuery>() { // from class: com.amap.api.services.route.RouteSearch.WalkRouteQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ WalkRouteQuery createFromParcel(Parcel parcel) {
                return m7108a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ WalkRouteQuery[] newArray(int i) {
                return m7109a(i);
            }

            /* JADX INFO: renamed from: a */
            private static WalkRouteQuery m7108a(Parcel parcel) {
                return new WalkRouteQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static WalkRouteQuery[] m7109a(int i) {
                return new WalkRouteQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private FromAndTo f9934a;

        /* JADX INFO: renamed from: b */
        private int f9935b;

        /* JADX INFO: renamed from: c */
        private String f9936c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public WalkRouteQuery(FromAndTo fromAndTo, int i) {
            this.f9936c = "base";
            this.f9934a = fromAndTo;
            this.f9935b = i;
        }

        public WalkRouteQuery(FromAndTo fromAndTo) {
            this.f9936c = "base";
            this.f9934a = fromAndTo;
        }

        public FromAndTo getFromAndTo() {
            return this.f9934a;
        }

        public int getMode() {
            return this.f9935b;
        }

        public String getExtensions() {
            return this.f9936c;
        }

        public void setExtensions(String str) {
            this.f9936c = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9934a, i);
            parcel.writeInt(this.f9935b);
            parcel.writeString(this.f9936c);
        }

        public WalkRouteQuery(Parcel parcel) {
            this.f9936c = "base";
            this.f9934a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f9935b = parcel.readInt();
            this.f9936c = parcel.readString();
        }

        public WalkRouteQuery() {
            this.f9936c = "base";
        }

        public int hashCode() {
            FromAndTo fromAndTo = this.f9934a;
            return (((fromAndTo == null ? 0 : fromAndTo.hashCode()) + 31) * 31) + this.f9935b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            WalkRouteQuery walkRouteQuery = (WalkRouteQuery) obj;
            FromAndTo fromAndTo = this.f9934a;
            if (fromAndTo == null) {
                if (walkRouteQuery.f9934a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(walkRouteQuery.f9934a)) {
                return false;
            }
            String str = this.f9936c;
            if (str == null) {
                if (walkRouteQuery.f9936c != null) {
                    return false;
                }
            } else if (!str.equals(walkRouteQuery.f9936c)) {
                return false;
            }
            return this.f9935b == walkRouteQuery.f9935b;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public WalkRouteQuery m86968clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearch", "WalkRouteQueryclone");
            }
            WalkRouteQuery walkRouteQuery = new WalkRouteQuery(this.f9934a);
            walkRouteQuery.setExtensions(this.f9936c);
            return walkRouteQuery;
        }
    }

    public static class DriveRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<DriveRouteQuery> CREATOR = new Parcelable.Creator<DriveRouteQuery>() { // from class: com.amap.api.services.route.RouteSearch.DriveRouteQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DriveRouteQuery createFromParcel(Parcel parcel) {
                return m7100a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DriveRouteQuery[] newArray(int i) {
                return m7101a(i);
            }

            /* JADX INFO: renamed from: a */
            private static DriveRouteQuery m7100a(Parcel parcel) {
                return new DriveRouteQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static DriveRouteQuery[] m7101a(int i) {
                return new DriveRouteQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private FromAndTo f9904a;

        /* JADX INFO: renamed from: b */
        private int f9905b;

        /* JADX INFO: renamed from: c */
        private List<LatLonPoint> f9906c;

        /* JADX INFO: renamed from: d */
        private List<List<LatLonPoint>> f9907d;

        /* JADX INFO: renamed from: e */
        private String f9908e;

        /* JADX INFO: renamed from: f */
        private boolean f9909f;

        /* JADX INFO: renamed from: g */
        private int f9910g;

        /* JADX INFO: renamed from: h */
        private String f9911h;

        /* JADX INFO: renamed from: i */
        private String f9912i;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DriveRouteQuery(FromAndTo fromAndTo, int i, List<LatLonPoint> list, List<List<LatLonPoint>> list2, String str) {
            this.f9909f = true;
            this.f9910g = 0;
            this.f9911h = null;
            this.f9912i = "base";
            this.f9904a = fromAndTo;
            this.f9905b = i;
            this.f9906c = list;
            this.f9907d = list2;
            this.f9908e = str;
        }

        public FromAndTo getFromAndTo() {
            return this.f9904a;
        }

        public int getMode() {
            return this.f9905b;
        }

        public int getCarType() {
            return this.f9910g;
        }

        public List<LatLonPoint> getPassedByPoints() {
            return this.f9906c;
        }

        public List<List<LatLonPoint>> getAvoidpolygons() {
            return this.f9907d;
        }

        public String getAvoidRoad() {
            return this.f9908e;
        }

        public String getPassedPointStr() {
            StringBuffer stringBuffer = new StringBuffer();
            List<LatLonPoint> list = this.f9906c;
            if (list == null || list.size() == 0) {
                return null;
            }
            for (int i = 0; i < this.f9906c.size(); i++) {
                LatLonPoint latLonPoint = this.f9906c.get(i);
                stringBuffer.append(latLonPoint.getLongitude());
                stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer.append(latLonPoint.getLatitude());
                if (i < this.f9906c.size() - 1) {
                    stringBuffer.append(";");
                }
            }
            return stringBuffer.toString();
        }

        public boolean hasPassPoint() {
            return !C4249j.m6619a(getPassedPointStr());
        }

        public String getAvoidpolygonsStr() {
            StringBuffer stringBuffer = new StringBuffer();
            List<List<LatLonPoint>> list = this.f9907d;
            if (list == null || list.size() == 0) {
                return null;
            }
            for (int i = 0; i < this.f9907d.size(); i++) {
                List<LatLonPoint> list2 = this.f9907d.get(i);
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    LatLonPoint latLonPoint = list2.get(i2);
                    stringBuffer.append(latLonPoint.getLongitude());
                    stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                    stringBuffer.append(latLonPoint.getLatitude());
                    if (i2 < list2.size() - 1) {
                        stringBuffer.append(";");
                    }
                }
                if (i < this.f9907d.size() - 1) {
                    stringBuffer.append("|");
                }
            }
            return stringBuffer.toString();
        }

        public boolean hasAvoidpolygons() {
            return !C4249j.m6619a(getAvoidpolygonsStr());
        }

        public boolean hasAvoidRoad() {
            return !C4249j.m6619a(getAvoidRoad());
        }

        public String getExclude() {
            return this.f9911h;
        }

        public void setExclude(String str) {
            this.f9911h = str;
        }

        public String getExtensions() {
            return this.f9912i;
        }

        public void setExtensions(String str) {
            this.f9912i = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9904a, i);
            parcel.writeInt(this.f9905b);
            parcel.writeTypedList(this.f9906c);
            List<List<LatLonPoint>> list = this.f9907d;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(list.size());
                Iterator<List<LatLonPoint>> it = this.f9907d.iterator();
                while (it.hasNext()) {
                    parcel.writeTypedList(it.next());
                }
            }
            parcel.writeString(this.f9908e);
            parcel.writeInt(this.f9909f ? 1 : 0);
            parcel.writeInt(this.f9910g);
            parcel.writeString(this.f9911h);
            parcel.writeString(this.f9912i);
        }

        public DriveRouteQuery(Parcel parcel) {
            this.f9909f = true;
            this.f9910g = 0;
            this.f9911h = null;
            this.f9912i = "base";
            this.f9904a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f9905b = parcel.readInt();
            this.f9906c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
            int i = parcel.readInt();
            if (i == 0) {
                this.f9907d = null;
            } else {
                this.f9907d = new ArrayList();
            }
            for (int i2 = 0; i2 < i; i2++) {
                this.f9907d.add(parcel.createTypedArrayList(LatLonPoint.CREATOR));
            }
            this.f9908e = parcel.readString();
            this.f9909f = parcel.readInt() == 1;
            this.f9910g = parcel.readInt();
            this.f9911h = parcel.readString();
            this.f9912i = parcel.readString();
        }

        public DriveRouteQuery() {
            this.f9909f = true;
            this.f9910g = 0;
            this.f9911h = null;
            this.f9912i = "base";
        }

        public int hashCode() {
            String str = this.f9908e;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            List<List<LatLonPoint>> list = this.f9907d;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            FromAndTo fromAndTo = this.f9904a;
            int iHashCode3 = (((iHashCode2 + (fromAndTo == null ? 0 : fromAndTo.hashCode())) * 31) + this.f9905b) * 31;
            List<LatLonPoint> list2 = this.f9906c;
            return ((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.f9910g;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            DriveRouteQuery driveRouteQuery = (DriveRouteQuery) obj;
            String str = this.f9908e;
            if (str == null) {
                if (driveRouteQuery.f9908e != null) {
                    return false;
                }
            } else if (!str.equals(driveRouteQuery.f9908e)) {
                return false;
            }
            List<List<LatLonPoint>> list = this.f9907d;
            if (list == null) {
                if (driveRouteQuery.f9907d != null) {
                    return false;
                }
            } else if (!list.equals(driveRouteQuery.f9907d)) {
                return false;
            }
            FromAndTo fromAndTo = this.f9904a;
            if (fromAndTo == null) {
                if (driveRouteQuery.f9904a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(driveRouteQuery.f9904a)) {
                return false;
            }
            if (this.f9905b != driveRouteQuery.f9905b) {
                return false;
            }
            List<LatLonPoint> list2 = this.f9906c;
            if (list2 == null) {
                if (driveRouteQuery.f9906c != null) {
                    return false;
                }
            } else if (!list2.equals(driveRouteQuery.f9906c) || this.f9909f != driveRouteQuery.isUseFerry() || this.f9910g != driveRouteQuery.f9910g) {
                return false;
            }
            String str2 = this.f9912i;
            if (str2 == null) {
                if (driveRouteQuery.f9912i != null) {
                    return false;
                }
            } else if (!str2.equals(driveRouteQuery.f9912i)) {
                return false;
            }
            return true;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public DriveRouteQuery m86964clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearch", "DriveRouteQueryclone");
            }
            DriveRouteQuery driveRouteQuery = new DriveRouteQuery(this.f9904a, this.f9905b, this.f9906c, this.f9907d, this.f9908e);
            driveRouteQuery.setUseFerry(this.f9909f);
            driveRouteQuery.setCarType(this.f9910g);
            driveRouteQuery.setExclude(this.f9911h);
            driveRouteQuery.setExtensions(this.f9912i);
            return driveRouteQuery;
        }

        public boolean isUseFerry() {
            return this.f9909f;
        }

        public void setUseFerry(boolean z) {
            this.f9909f = z;
        }

        public void setCarType(int i) {
            this.f9910g = i;
        }
    }

    public static class RideRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<RideRouteQuery> CREATOR = new Parcelable.Creator<RideRouteQuery>() { // from class: com.amap.api.services.route.RouteSearch.RideRouteQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ RideRouteQuery createFromParcel(Parcel parcel) {
                return m7104a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ RideRouteQuery[] newArray(int i) {
                return m7105a(i);
            }

            /* JADX INFO: renamed from: a */
            private static RideRouteQuery m7104a(Parcel parcel) {
                return new RideRouteQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static RideRouteQuery[] m7105a(int i) {
                return new RideRouteQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private FromAndTo f9921a;

        /* JADX INFO: renamed from: b */
        private int f9922b;

        /* JADX INFO: renamed from: c */
        private String f9923c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public RideRouteQuery(FromAndTo fromAndTo, int i) {
            this.f9923c = "base";
            this.f9921a = fromAndTo;
            this.f9922b = i;
        }

        public RideRouteQuery(FromAndTo fromAndTo) {
            this.f9923c = "base";
            this.f9921a = fromAndTo;
        }

        public FromAndTo getFromAndTo() {
            return this.f9921a;
        }

        public int getMode() {
            return this.f9922b;
        }

        public String getExtensions() {
            return this.f9923c;
        }

        public void setExtensions(String str) {
            this.f9923c = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9921a, i);
            parcel.writeInt(this.f9922b);
            parcel.writeString(this.f9923c);
        }

        public RideRouteQuery(Parcel parcel) {
            this.f9923c = "base";
            this.f9921a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f9922b = parcel.readInt();
            this.f9923c = parcel.readString();
        }

        public RideRouteQuery() {
            this.f9923c = "base";
        }

        public int hashCode() {
            FromAndTo fromAndTo = this.f9921a;
            return (((fromAndTo == null ? 0 : fromAndTo.hashCode()) + 31) * 31) + this.f9922b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            RideRouteQuery rideRouteQuery = (RideRouteQuery) obj;
            FromAndTo fromAndTo = this.f9921a;
            if (fromAndTo == null) {
                if (rideRouteQuery.f9921a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(rideRouteQuery.f9921a)) {
                return false;
            }
            return this.f9922b == rideRouteQuery.f9922b;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public RideRouteQuery m86966clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearch", "RideRouteQueryclone");
            }
            RideRouteQuery rideRouteQuery = new RideRouteQuery(this.f9921a);
            rideRouteQuery.setExtensions(this.f9923c);
            return rideRouteQuery;
        }
    }

    public static class TruckRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<TruckRouteQuery> CREATOR = new Parcelable.Creator<TruckRouteQuery>() { // from class: com.amap.api.services.route.RouteSearch.TruckRouteQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ TruckRouteQuery createFromParcel(Parcel parcel) {
                return m7106a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ TruckRouteQuery[] newArray(int i) {
                return m7107a(i);
            }

            /* JADX INFO: renamed from: a */
            private static TruckRouteQuery m7106a(Parcel parcel) {
                return new TruckRouteQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static TruckRouteQuery[] m7107a(int i) {
                return new TruckRouteQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private FromAndTo f9924a;

        /* JADX INFO: renamed from: b */
        private int f9925b;

        /* JADX INFO: renamed from: c */
        private int f9926c;

        /* JADX INFO: renamed from: d */
        private List<LatLonPoint> f9927d;

        /* JADX INFO: renamed from: e */
        private float f9928e;

        /* JADX INFO: renamed from: f */
        private float f9929f;

        /* JADX INFO: renamed from: g */
        private float f9930g;

        /* JADX INFO: renamed from: h */
        private float f9931h;

        /* JADX INFO: renamed from: i */
        private float f9932i;

        /* JADX INFO: renamed from: j */
        private String f9933j;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public TruckRouteQuery(FromAndTo fromAndTo, int i, List<LatLonPoint> list, int i2) {
            this.f9933j = "base";
            this.f9924a = fromAndTo;
            this.f9926c = i;
            this.f9927d = list;
            this.f9925b = i2;
        }

        public TruckRouteQuery(Parcel parcel) {
            this.f9925b = 2;
            this.f9933j = "base";
            this.f9924a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f9925b = parcel.readInt();
            this.f9926c = parcel.readInt();
            this.f9927d = parcel.createTypedArrayList(LatLonPoint.CREATOR);
            this.f9928e = parcel.readFloat();
            this.f9929f = parcel.readFloat();
            this.f9930g = parcel.readFloat();
            this.f9931h = parcel.readFloat();
            this.f9932i = parcel.readFloat();
            this.f9933j = parcel.readString();
        }

        public void setMode(int i) {
            this.f9926c = i;
        }

        public void setTruckSize(int i) {
            this.f9925b = i;
        }

        public void setTruckHeight(float f) {
            this.f9928e = f;
        }

        public void setTruckWidth(float f) {
            this.f9929f = f;
        }

        public void setTruckLoad(float f) {
            this.f9930g = f;
        }

        public void setTruckWeight(float f) {
            this.f9931h = f;
        }

        public void setTruckAxis(float f) {
            this.f9932i = f;
        }

        public FromAndTo getFromAndTo() {
            return this.f9924a;
        }

        public int getMode() {
            return this.f9926c;
        }

        public String getExtensions() {
            return this.f9933j;
        }

        public void setExtensions(String str) {
            this.f9933j = str;
        }

        public boolean hasPassPoint() {
            return !C4249j.m6619a(getPassedPointStr());
        }

        public List<LatLonPoint> getPassedByPoints() {
            return this.f9927d;
        }

        public String getPassedPointStr() {
            StringBuffer stringBuffer = new StringBuffer();
            List<LatLonPoint> list = this.f9927d;
            if (list == null || list.size() == 0) {
                return null;
            }
            for (int i = 0; i < this.f9927d.size(); i++) {
                LatLonPoint latLonPoint = this.f9927d.get(i);
                stringBuffer.append(latLonPoint.getLongitude());
                stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer.append(latLonPoint.getLatitude());
                if (i < this.f9927d.size() - 1) {
                    stringBuffer.append(";");
                }
            }
            return stringBuffer.toString();
        }

        public int getTruckSize() {
            return this.f9925b;
        }

        public float getTruckHeight() {
            return this.f9928e;
        }

        public float getTruckWidth() {
            return this.f9929f;
        }

        public float getTruckLoad() {
            return this.f9930g;
        }

        public float getTruckWeight() {
            return this.f9931h;
        }

        public float getTruckAxis() {
            return this.f9932i;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public TruckRouteQuery m86967clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearch", "TruckRouteQueryclone");
            }
            TruckRouteQuery truckRouteQuery = new TruckRouteQuery(this.f9924a, this.f9926c, this.f9927d, this.f9925b);
            truckRouteQuery.setExtensions(this.f9933j);
            return truckRouteQuery;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9924a, i);
            parcel.writeInt(this.f9925b);
            parcel.writeInt(this.f9926c);
            parcel.writeTypedList(this.f9927d);
            parcel.writeFloat(this.f9928e);
            parcel.writeFloat(this.f9929f);
            parcel.writeFloat(this.f9930g);
            parcel.writeFloat(this.f9931h);
            parcel.writeFloat(this.f9932i);
            parcel.writeString(this.f9933j);
        }
    }

    public static class DrivePlanQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<DrivePlanQuery> CREATOR = new Parcelable.Creator<DrivePlanQuery>() { // from class: com.amap.api.services.route.RouteSearch.DrivePlanQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DrivePlanQuery createFromParcel(Parcel parcel) {
                return m7098a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DrivePlanQuery[] newArray(int i) {
                return m7099a(i);
            }

            /* JADX INFO: renamed from: a */
            private static DrivePlanQuery m7098a(Parcel parcel) {
                return new DrivePlanQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static DrivePlanQuery[] m7099a(int i) {
                return new DrivePlanQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private FromAndTo f9897a;

        /* JADX INFO: renamed from: b */
        private String f9898b;

        /* JADX INFO: renamed from: c */
        private int f9899c;

        /* JADX INFO: renamed from: d */
        private int f9900d;

        /* JADX INFO: renamed from: e */
        private int f9901e;

        /* JADX INFO: renamed from: f */
        private int f9902f;

        /* JADX INFO: renamed from: g */
        private int f9903g;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DrivePlanQuery(FromAndTo fromAndTo, int i, int i2, int i3) {
            this.f9899c = 1;
            this.f9900d = 0;
            this.f9897a = fromAndTo;
            this.f9901e = i;
            this.f9902f = i2;
            this.f9903g = i3;
        }

        public FromAndTo getFromAndTo() {
            return this.f9897a;
        }

        public String getDestParentPoiID() {
            return this.f9898b;
        }

        public int getMode() {
            return this.f9899c;
        }

        public int getCarType() {
            return this.f9900d;
        }

        public int getFirstTime() {
            return this.f9901e;
        }

        public int getInterval() {
            return this.f9902f;
        }

        public int getCount() {
            return this.f9903g;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9897a, i);
            parcel.writeString(this.f9898b);
            parcel.writeInt(this.f9899c);
            parcel.writeInt(this.f9900d);
            parcel.writeInt(this.f9901e);
            parcel.writeInt(this.f9902f);
            parcel.writeInt(this.f9903g);
        }

        public DrivePlanQuery() {
            this.f9899c = 1;
            this.f9900d = 0;
            this.f9901e = 0;
            this.f9902f = 0;
            this.f9903g = 48;
        }

        public DrivePlanQuery(Parcel parcel) {
            this.f9899c = 1;
            this.f9900d = 0;
            this.f9901e = 0;
            this.f9902f = 0;
            this.f9903g = 48;
            this.f9897a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f9898b = parcel.readString();
            this.f9899c = parcel.readInt();
            this.f9900d = parcel.readInt();
            this.f9901e = parcel.readInt();
            this.f9902f = parcel.readInt();
            this.f9903g = parcel.readInt();
        }

        public int hashCode() {
            FromAndTo fromAndTo = this.f9897a;
            int iHashCode = ((fromAndTo == null ? 0 : fromAndTo.hashCode()) + 31) * 31;
            String str = this.f9898b;
            return ((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f9899c) * 31) + this.f9900d) * 31) + this.f9901e) * 31) + this.f9902f) * 31) + this.f9903g;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            DrivePlanQuery drivePlanQuery = (DrivePlanQuery) obj;
            FromAndTo fromAndTo = this.f9897a;
            if (fromAndTo == null) {
                if (drivePlanQuery.f9897a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(drivePlanQuery.f9897a)) {
                return false;
            }
            String str = this.f9898b;
            if (str == null) {
                if (drivePlanQuery.f9898b != null) {
                    return false;
                }
            } else if (!str.equals(drivePlanQuery.f9898b)) {
                return false;
            }
            return this.f9899c == drivePlanQuery.f9899c && this.f9900d == drivePlanQuery.f9900d && this.f9901e == drivePlanQuery.f9901e && this.f9902f == drivePlanQuery.f9902f && this.f9903g == drivePlanQuery.f9903g;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public DrivePlanQuery m86963clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearch", "DriveRouteQueryclone");
            }
            DrivePlanQuery drivePlanQuery = new DrivePlanQuery(this.f9897a, this.f9901e, this.f9902f, this.f9903g);
            drivePlanQuery.setDestParentPoiID(this.f9898b);
            drivePlanQuery.setMode(this.f9899c);
            drivePlanQuery.setCarType(this.f9900d);
            return drivePlanQuery;
        }

        public void setDestParentPoiID(String str) {
            this.f9898b = str;
        }

        public void setMode(int i) {
            this.f9899c = i;
        }

        public void setCarType(int i) {
            this.f9900d = i;
        }
    }
}
