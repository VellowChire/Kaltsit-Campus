package com.amap.api.services.route;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.col.p094s.C4157bn;
import com.amap.api.col.p094s.C4249j;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.IRouteSearchV2;
import com.amap.api.services.route.RouteSearch;
import com.beizi.fusion.widget.ScrollClickView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class RouteSearchV2 {

    /* JADX INFO: renamed from: a */
    private IRouteSearchV2 f9938a;

    public static class BusMode {
        public static final int BUS_COMFORTABLE = 4;
        public static final int BUS_DEFAULT = 0;
        public static final int BUS_LEASE_CHANGE = 2;
        public static final int BUS_LEASE_WALK = 3;
        public static final int BUS_NO_SUBWAY = 5;
        public static final int BUS_SAVE_MONEY = 1;
        public static final int BUS_SUBWAY = 6;
        public static final int BUS_SUBWAY_FIRST = 7;
        public static final int BUS_WASTE_LESS = 8;
    }

    public interface OnRoutePlanSearchListener {
        void onDriveRoutePlanSearched(DriveRoutePlanResult driveRoutePlanResult, int i);
    }

    public interface OnRouteSearchListener {
        void onBusRouteSearched(BusRouteResultV2 busRouteResultV2, int i);

        void onDriveRouteSearched(DriveRouteResultV2 driveRouteResultV2, int i);

        void onRideRouteSearched(RideRouteResultV2 rideRouteResultV2, int i);

        void onWalkRouteSearched(WalkRouteResultV2 walkRouteResultV2, int i);
    }

    public interface OnTruckRouteSearchListener {
        void onTruckRouteSearched(TruckRouteRestult truckRouteRestult, int i);
    }

    public static class ShowFields {
        public static final int ALL = -1;
        public static final int CHARGE_STATION_INFO = 64;
        public static final int CITIES = 8;
        public static final int COST = 1;
        public static final int ELEC_COSUME_INFO = 32;
        public static final int NAVI = 4;
        public static final int POLINE = 16;
        public static final int TMCS = 2;
    }

    public enum DrivingStrategy {
        DEFAULT(32),
        AVOID_CONGESTION(33),
        HIGHWAY_PRIORITY(34),
        AVOID_HIGHWAY(35),
        LESS_CHARGE(36),
        ROAD_PRIORITY(37),
        SPEED_PRIORITY(38),
        AVOID_CONGESTION_HIGHWAY_PRIORITY(39),
        AVOID_CONGESTION_AVOID_HIGHWAY(40),
        AVOID_CONGESTION_LESS_CHARGE(41),
        LESS_CHARGE_AVOID_HIGHWAY(42),
        AVOID_CONGESTION_LESS_CHARGE_AVOID_HIGHWAY(43),
        AVOID_CONGESTION_ROAD_PRIORITY(44),
        AVOID_CONGESTION_SPEED_PRIORITY(45);


        /* JADX INFO: renamed from: a */
        int f9975a;

        DrivingStrategy(int i) {
            this.f9975a = i;
        }

        public final int getValue() {
            return this.f9975a;
        }

        public static DrivingStrategy fromValue(int i) {
            return values()[i - 32];
        }
    }

    public RouteSearchV2(Context context) throws AMapException {
        if (this.f9938a == null) {
            try {
                this.f9938a = new C4157bn(context);
            } catch (Exception e) {
                e.printStackTrace();
                if (e instanceof AMapException) {
                    throw ((AMapException) e);
                }
            }
        }
    }

    public void setRouteSearchListener(OnRouteSearchListener onRouteSearchListener) {
        IRouteSearchV2 iRouteSearchV2 = this.f9938a;
        if (iRouteSearchV2 != null) {
            iRouteSearchV2.setRouteSearchListener(onRouteSearchListener);
        }
    }

    public DriveRouteResultV2 calculateDriveRoute(DriveRouteQuery driveRouteQuery) throws AMapException {
        IRouteSearchV2 iRouteSearchV2 = this.f9938a;
        if (iRouteSearchV2 != null) {
            return iRouteSearchV2.calculateDriveRoute(driveRouteQuery);
        }
        return null;
    }

    public void calculateDriveRouteAsyn(DriveRouteQuery driveRouteQuery) {
        IRouteSearchV2 iRouteSearchV2 = this.f9938a;
        if (iRouteSearchV2 != null) {
            iRouteSearchV2.calculateDriveRouteAsyn(driveRouteQuery);
        }
    }

    public WalkRouteResultV2 calculateWalkRoute(WalkRouteQuery walkRouteQuery) throws AMapException {
        IRouteSearchV2 iRouteSearchV2 = this.f9938a;
        if (iRouteSearchV2 != null) {
            return iRouteSearchV2.calculateWalkRoute(walkRouteQuery);
        }
        return null;
    }

    public void calculateWalkRouteAsyn(WalkRouteQuery walkRouteQuery) {
        IRouteSearchV2 iRouteSearchV2 = this.f9938a;
        if (iRouteSearchV2 != null) {
            iRouteSearchV2.calculateWalkRouteAsyn(walkRouteQuery);
        }
    }

    public void calculateRideRouteAsyn(RideRouteQuery rideRouteQuery) {
        IRouteSearchV2 iRouteSearchV2 = this.f9938a;
        if (iRouteSearchV2 != null) {
            iRouteSearchV2.calculateRideRouteAsyn(rideRouteQuery);
        }
    }

    public RideRouteResultV2 calculateRideRoute(RideRouteQuery rideRouteQuery) throws AMapException {
        IRouteSearchV2 iRouteSearchV2 = this.f9938a;
        if (iRouteSearchV2 != null) {
            return iRouteSearchV2.calculateRideRoute(rideRouteQuery);
        }
        return null;
    }

    public BusRouteResultV2 calculateBusRoute(BusRouteQuery busRouteQuery) throws AMapException {
        IRouteSearchV2 iRouteSearchV2 = this.f9938a;
        if (iRouteSearchV2 != null) {
            return iRouteSearchV2.calculateBusRoute(busRouteQuery);
        }
        return null;
    }

    public void calculateBusRouteAsyn(BusRouteQuery busRouteQuery) {
        IRouteSearchV2 iRouteSearchV2 = this.f9938a;
        if (iRouteSearchV2 != null) {
            iRouteSearchV2.calculateBusRouteAsyn(busRouteQuery);
        }
    }

    public static class FromAndTo implements Parcelable, Cloneable {
        public static final Parcelable.Creator<FromAndTo> CREATOR = new Parcelable.Creator<FromAndTo>() { // from class: com.amap.api.services.route.RouteSearchV2.FromAndTo.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromAndTo createFromParcel(Parcel parcel) {
                return m7115a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromAndTo[] newArray(int i) {
                return m7116a(i);
            }

            /* JADX INFO: renamed from: a */
            private static FromAndTo m7115a(Parcel parcel) {
                return new FromAndTo(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static FromAndTo[] m7116a(int i) {
                return new FromAndTo[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private LatLonPoint f9976a;

        /* JADX INFO: renamed from: b */
        private LatLonPoint f9977b;

        /* JADX INFO: renamed from: c */
        private String f9978c;

        /* JADX INFO: renamed from: d */
        private String f9979d;

        /* JADX INFO: renamed from: e */
        private String f9980e;

        /* JADX INFO: renamed from: f */
        private String f9981f;

        /* JADX INFO: renamed from: g */
        private String f9982g;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public FromAndTo(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f9976a = latLonPoint;
            this.f9977b = latLonPoint2;
        }

        public LatLonPoint getFrom() {
            return this.f9976a;
        }

        public LatLonPoint getTo() {
            return this.f9977b;
        }

        public String getStartPoiID() {
            return this.f9978c;
        }

        public void setStartPoiID(String str) {
            this.f9978c = str;
        }

        public String getDestinationPoiID() {
            return this.f9979d;
        }

        public void setDestinationPoiID(String str) {
            this.f9979d = str;
        }

        public String getOriginType() {
            return this.f9980e;
        }

        public void setOriginType(String str) {
            this.f9980e = str;
        }

        public String getDestinationType() {
            return this.f9981f;
        }

        public void setDestinationType(String str) {
            this.f9981f = str;
        }

        public String getPlateNumber() {
            return this.f9982g;
        }

        public void setPlateNumber(String str) {
            this.f9982g = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9976a, i);
            parcel.writeParcelable(this.f9977b, i);
            parcel.writeString(this.f9978c);
            parcel.writeString(this.f9979d);
            parcel.writeString(this.f9980e);
            parcel.writeString(this.f9981f);
        }

        public FromAndTo(Parcel parcel) {
            this.f9976a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
            this.f9977b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
            this.f9978c = parcel.readString();
            this.f9979d = parcel.readString();
            this.f9980e = parcel.readString();
            this.f9981f = parcel.readString();
        }

        public FromAndTo() {
        }

        public int hashCode() {
            String str = this.f9979d;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            LatLonPoint latLonPoint = this.f9976a;
            int iHashCode2 = (iHashCode + (latLonPoint == null ? 0 : latLonPoint.hashCode())) * 31;
            String str2 = this.f9978c;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            LatLonPoint latLonPoint2 = this.f9977b;
            int iHashCode4 = (iHashCode3 + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
            String str3 = this.f9980e;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f9981f;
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
            String str = this.f9979d;
            if (str == null) {
                if (fromAndTo.f9979d != null) {
                    return false;
                }
            } else if (!str.equals(fromAndTo.f9979d)) {
                return false;
            }
            LatLonPoint latLonPoint = this.f9976a;
            if (latLonPoint == null) {
                if (fromAndTo.f9976a != null) {
                    return false;
                }
            } else if (!latLonPoint.equals(fromAndTo.f9976a)) {
                return false;
            }
            String str2 = this.f9978c;
            if (str2 == null) {
                if (fromAndTo.f9978c != null) {
                    return false;
                }
            } else if (!str2.equals(fromAndTo.f9978c)) {
                return false;
            }
            LatLonPoint latLonPoint2 = this.f9977b;
            if (latLonPoint2 == null) {
                if (fromAndTo.f9977b != null) {
                    return false;
                }
            } else if (!latLonPoint2.equals(fromAndTo.f9977b)) {
                return false;
            }
            String str3 = this.f9980e;
            if (str3 == null) {
                if (fromAndTo.f9980e != null) {
                    return false;
                }
            } else if (!str3.equals(fromAndTo.f9980e)) {
                return false;
            }
            String str4 = this.f9981f;
            if (str4 == null) {
                if (fromAndTo.f9981f != null) {
                    return false;
                }
            } else if (!str4.equals(fromAndTo.f9981f)) {
                return false;
            }
            return true;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public FromAndTo m86971clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearchV2", "FromAndToclone");
            }
            FromAndTo fromAndTo = new FromAndTo(this.f9976a, this.f9977b);
            fromAndTo.setStartPoiID(this.f9978c);
            fromAndTo.setDestinationPoiID(this.f9979d);
            fromAndTo.setOriginType(this.f9980e);
            fromAndTo.setDestinationType(this.f9981f);
            return fromAndTo;
        }
    }

    public static class SpeedCost {

        /* JADX INFO: renamed from: a */
        private int f9998a;

        /* JADX INFO: renamed from: b */
        private float f9999b;

        public int getSpeed() {
            return this.f9998a;
        }

        public void setSpeed(int i) {
            this.f9998a = i;
        }

        public float getValue() {
            return this.f9999b;
        }

        public void setValue(float f) {
            this.f9999b = f;
        }
    }

    public static class CurveCost {

        /* JADX INFO: renamed from: a */
        private float f9955a;

        /* JADX INFO: renamed from: b */
        private float f9956b;

        public float getAccess() {
            return this.f9955a;
        }

        public void setAccess(float f) {
            this.f9955a = f;
        }

        public float getValue() {
            return this.f9956b;
        }

        public void setValue(float f) {
            this.f9956b = f;
        }
    }

    public static class SlopeCost {

        /* JADX INFO: renamed from: a */
        private float f9996a;

        /* JADX INFO: renamed from: b */
        private float f9997b;

        public float getUp() {
            return this.f9996a;
        }

        public void setUp(float f) {
            this.f9996a = f;
        }

        public float getDown() {
            return this.f9997b;
        }

        public void setDown(float f) {
            this.f9997b = f;
        }
    }

    public static class TransCost {

        /* JADX INFO: renamed from: a */
        private float f10000a;

        /* JADX INFO: renamed from: b */
        private float f10001b;

        public float getAccess() {
            return this.f10000a;
        }

        public void setAccess(float f) {
            this.f10000a = f;
        }

        public float getDecess() {
            return this.f10001b;
        }

        public void setDecess(float f) {
            this.f10001b = f;
        }
    }

    public static class PowerTrainLoss {

        /* JADX INFO: renamed from: a */
        private int f9990a;

        /* JADX INFO: renamed from: b */
        private float f9991b;

        /* JADX INFO: renamed from: c */
        private int f9992c;

        /* JADX INFO: renamed from: d */
        private int f9993d;

        public int getPowerDemand() {
            return this.f9990a;
        }

        public void setPowerDemand(int i) {
            this.f9990a = i;
        }

        public float getPowerDemandValue() {
            return this.f9991b;
        }

        public void setPowerDemandValue(float f) {
            this.f9991b = f;
        }

        public int getSpeed() {
            return this.f9992c;
        }

        public void setSpeed(int i) {
            this.f9992c = i;
        }

        public int getSpeedValue() {
            return this.f9993d;
        }

        public void setSpeedValue(int i) {
            this.f9993d = i;
        }
    }

    public static class CustomCostMode {

        /* JADX INFO: renamed from: a */
        private List<SpeedCost> f9957a;

        /* JADX INFO: renamed from: b */
        private CurveCost f9958b;

        /* JADX INFO: renamed from: c */
        private SlopeCost f9959c;

        /* JADX INFO: renamed from: d */
        private float f9960d;

        /* JADX INFO: renamed from: e */
        private TransCost f9961e;

        /* JADX INFO: renamed from: f */
        private float f9962f;

        /* JADX INFO: renamed from: g */
        private PowerTrainLoss f9963g;

        public List<SpeedCost> getSpeedCosts() {
            return this.f9957a;
        }

        public void setSpeedCosts(List<SpeedCost> list) {
            this.f9957a = list;
        }

        public CurveCost getCurveCost() {
            return this.f9958b;
        }

        public void setCurveCost(CurveCost curveCost) {
            this.f9958b = curveCost;
        }

        public SlopeCost getSlopeCost() {
            return this.f9959c;
        }

        public void setSlopeCost(SlopeCost slopeCost) {
            this.f9959c = slopeCost;
        }

        public float getAuxCost() {
            return this.f9960d;
        }

        public void setAuxCost(float f) {
            this.f9960d = f;
        }

        public TransCost getTransCost() {
            return this.f9961e;
        }

        public void setTransCost(TransCost transCost) {
            this.f9961e = transCost;
        }

        public float getFerryCost() {
            return this.f9962f;
        }

        public void setFerryCost(float f) {
            this.f9962f = f;
        }

        public PowerTrainLoss getPowerTrainLosses() {
            return this.f9963g;
        }

        public void setPowerTrainLosses(PowerTrainLoss powerTrainLoss) {
            this.f9963g = powerTrainLoss;
        }

        public String toJson() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                List<SpeedCost> list = this.f9957a;
                if (list != null) {
                    for (SpeedCost speedCost : list) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("speed", speedCost.getSpeed());
                        jSONObject2.put("value", speedCost.getValue());
                        jSONArray.put(jSONObject2);
                    }
                    jSONObject.put("speed_cost", jSONArray);
                }
                if (this.f9958b != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("access", this.f9958b.getAccess());
                    jSONObject3.put("value", this.f9958b.getValue());
                    jSONObject.put("curve_cost", jSONObject3);
                }
                if (this.f9959c != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(ScrollClickView.DIR_UP, this.f9959c.getUp());
                    jSONObject4.put(ScrollClickView.DIR_DOWN, this.f9959c.getDown());
                    jSONObject.put("slope_cost", jSONObject4);
                }
                jSONObject.put("aux_cost", this.f9960d);
                if (this.f9961e != null) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("access", this.f9961e.getAccess());
                    jSONObject5.put("decess", this.f9961e.getDecess());
                    jSONObject.put("trans_cost", jSONObject5);
                }
                jSONObject.put("ferry_cost", this.f9962f);
                if (this.f9963g != null) {
                    JSONArray jSONArray2 = new JSONArray();
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("powerdemand", this.f9963g.getPowerDemand());
                    jSONObject6.put("value", this.f9963g.getPowerDemandValue());
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("speed", this.f9963g.getSpeed());
                    jSONObject7.put("value", this.f9963g.getSpeedValue());
                    jSONArray2.put(jSONObject6);
                    jSONArray2.put(jSONObject7);
                    jSONObject.put("powertrain_loss", jSONArray2);
                }
                return jSONObject.toString();
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static class NewEnergy {

        /* JADX INFO: renamed from: a */
        private String f9983a;

        /* JADX INFO: renamed from: b */
        private CustomCostMode f9984b;

        /* JADX INFO: renamed from: c */
        private float f9985c = -1.0f;

        /* JADX INFO: renamed from: d */
        private float f9986d = -1.0f;

        /* JADX INFO: renamed from: e */
        private float f9987e = 1.5f;

        /* JADX INFO: renamed from: f */
        private float f9988f = 100.0f;

        /* JADX INFO: renamed from: g */
        private float f9989g = 0.0f;

        public String getKey() {
            return this.f9983a;
        }

        public void setKey(String str) {
            this.f9983a = str;
        }

        public CustomCostMode getCustomCostMode() {
            return this.f9984b;
        }

        public void setCustomCostMode(CustomCostMode customCostMode) {
            this.f9984b = customCostMode;
        }

        public float getMaxVehicleCharge() {
            return this.f9985c;
        }

        public void setMaxVehicleCharge(float f) {
            this.f9985c = f;
        }

        public float getVehicleCharge() {
            return this.f9986d;
        }

        public void setVehicleCharge(float f) {
            this.f9986d = f;
        }

        public float getLoad() {
            return this.f9987e;
        }

        public void setLoad(float f) {
            this.f9987e = f;
        }

        public float getLeavingPercent() {
            return this.f9988f;
        }

        public void setLeavingPercent(float f) {
            this.f9988f = f;
        }

        public float getArrivingPercent() {
            return this.f9989g;
        }

        public void setArrivingPercent(float f) {
            this.f9989g = f;
        }

        public String buildParam() {
            StringBuilder sb = new StringBuilder();
            if (this.f9983a != null) {
                sb.append("&key=");
                sb.append(this.f9983a);
            }
            if (this.f9984b != null) {
                sb.append("&custom_cost_mode=");
                sb.append(this.f9984b.toJson());
            }
            if (this.f9985c > 0.0f) {
                sb.append("&max_vehicle_charge=");
                sb.append(this.f9985c);
            }
            if (this.f9986d > 0.0f) {
                sb.append("&vehicle_charge=");
                sb.append(this.f9986d);
            }
            sb.append("&load=");
            sb.append(this.f9987e);
            sb.append("&leaving_percent=");
            sb.append(this.f9988f);
            sb.append("&arriving_percent=");
            sb.append(this.f9989g);
            return sb.toString();
        }
    }

    public class AlternativeRoute {
        public static final int ALTERNATIVE_ROUTE_ONE = 1;
        public static final int ALTERNATIVE_ROUTE_THREE = 3;
        public static final int ALTERNATIVE_ROUTE_TWO = 2;

        public AlternativeRoute() {
        }
    }

    public static class WalkRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<WalkRouteQuery> CREATOR = new Parcelable.Creator<WalkRouteQuery>() { // from class: com.amap.api.services.route.RouteSearchV2.WalkRouteQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ WalkRouteQuery createFromParcel(Parcel parcel) {
                return m7120a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ WalkRouteQuery[] newArray(int i) {
                return m7121a(i);
            }

            /* JADX INFO: renamed from: a */
            private static WalkRouteQuery m7120a(Parcel parcel) {
                return new WalkRouteQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static WalkRouteQuery[] m7121a(int i) {
                return new WalkRouteQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private FromAndTo f10002a;

        /* JADX INFO: renamed from: b */
        private int f10003b;

        /* JADX INFO: renamed from: c */
        private boolean f10004c;

        /* JADX INFO: renamed from: d */
        private int f10005d;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public WalkRouteQuery(FromAndTo fromAndTo) {
            this.f10003b = 1;
            this.f10004c = false;
            this.f10005d = 1;
            this.f10002a = fromAndTo;
        }

        public FromAndTo getFromAndTo() {
            return this.f10002a;
        }

        public boolean isIndoor() {
            return this.f10004c;
        }

        public void setIndoor(boolean z) {
            this.f10004c = z;
        }

        public int getAlternativeRoute() {
            return this.f10005d;
        }

        public void setAlternativeRoute(int i) {
            this.f10005d = i;
        }

        public int getShowFields() {
            return this.f10003b;
        }

        public void setShowFields(int i) {
            this.f10003b = i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f10002a, i);
            parcel.writeBoolean(this.f10004c);
            parcel.writeInt(this.f10005d);
            parcel.writeInt(this.f10003b);
        }

        public WalkRouteQuery(Parcel parcel) {
            this.f10003b = 1;
            this.f10004c = false;
            this.f10005d = 1;
            this.f10002a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f10004c = parcel.readBoolean();
            this.f10005d = parcel.readInt();
            this.f10003b = parcel.readInt();
        }

        public WalkRouteQuery() {
            this.f10003b = 1;
            this.f10004c = false;
            this.f10005d = 1;
        }

        public int hashCode() {
            return (((((this.f10002a.hashCode() * 31) + this.f10003b) * 31) + (this.f10004c ? 1 : 0)) * 31) + this.f10005d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            WalkRouteQuery walkRouteQuery = (WalkRouteQuery) obj;
            if (this.f10003b == walkRouteQuery.f10003b && this.f10004c == walkRouteQuery.f10004c && this.f10005d == walkRouteQuery.f10005d) {
                return this.f10002a.equals(walkRouteQuery.f10002a);
            }
            return false;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public WalkRouteQuery m86973clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearchV2", "WalkRouteQueryclone");
            }
            WalkRouteQuery walkRouteQuery = new WalkRouteQuery(this.f10002a);
            walkRouteQuery.setShowFields(this.f10003b);
            walkRouteQuery.setIndoor(this.f10004c);
            walkRouteQuery.setAlternativeRoute(this.f10005d);
            return walkRouteQuery;
        }
    }

    public static class DriveRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<DriveRouteQuery> CREATOR = new Parcelable.Creator<DriveRouteQuery>() { // from class: com.amap.api.services.route.RouteSearchV2.DriveRouteQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DriveRouteQuery createFromParcel(Parcel parcel) {
                return m7113a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DriveRouteQuery[] newArray(int i) {
                return m7114a(i);
            }

            /* JADX INFO: renamed from: a */
            private static DriveRouteQuery m7113a(Parcel parcel) {
                return new DriveRouteQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static DriveRouteQuery[] m7114a(int i) {
                return new DriveRouteQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private FromAndTo f9964a;

        /* JADX INFO: renamed from: b */
        private NewEnergy f9965b;

        /* JADX INFO: renamed from: c */
        private int f9966c;

        /* JADX INFO: renamed from: d */
        private List<LatLonPoint> f9967d;

        /* JADX INFO: renamed from: e */
        private List<List<LatLonPoint>> f9968e;

        /* JADX INFO: renamed from: f */
        private String f9969f;

        /* JADX INFO: renamed from: g */
        private boolean f9970g;

        /* JADX INFO: renamed from: h */
        private int f9971h;

        /* JADX INFO: renamed from: i */
        private String f9972i;

        /* JADX INFO: renamed from: j */
        private int f9973j;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DriveRouteQuery(FromAndTo fromAndTo, DrivingStrategy drivingStrategy, List<LatLonPoint> list, List<List<LatLonPoint>> list2, String str) {
            this.f9966c = DrivingStrategy.DEFAULT.getValue();
            this.f9970g = true;
            this.f9971h = 0;
            this.f9972i = null;
            this.f9973j = 1;
            this.f9964a = fromAndTo;
            this.f9966c = drivingStrategy.getValue();
            this.f9967d = list;
            this.f9968e = list2;
            this.f9969f = str;
        }

        public NewEnergy getNewEnergy() {
            return this.f9965b;
        }

        public void setNewEnergy(NewEnergy newEnergy) {
            this.f9965b = newEnergy;
        }

        public FromAndTo getFromAndTo() {
            return this.f9964a;
        }

        public DrivingStrategy getMode() {
            return DrivingStrategy.fromValue(this.f9966c);
        }

        public int getCarType() {
            return this.f9971h;
        }

        public List<LatLonPoint> getPassedByPoints() {
            return this.f9967d;
        }

        public List<List<LatLonPoint>> getAvoidpolygons() {
            return this.f9968e;
        }

        public String getAvoidRoad() {
            return this.f9969f;
        }

        public String getPassedPointStr() {
            StringBuffer stringBuffer = new StringBuffer();
            List<LatLonPoint> list = this.f9967d;
            if (list == null || list.size() == 0) {
                return null;
            }
            for (int i = 0; i < this.f9967d.size(); i++) {
                LatLonPoint latLonPoint = this.f9967d.get(i);
                stringBuffer.append(latLonPoint.getLongitude());
                stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer.append(latLonPoint.getLatitude());
                if (i < this.f9967d.size() - 1) {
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
            List<List<LatLonPoint>> list = this.f9968e;
            if (list == null || list.size() == 0) {
                return null;
            }
            for (int i = 0; i < this.f9968e.size(); i++) {
                List<LatLonPoint> list2 = this.f9968e.get(i);
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    LatLonPoint latLonPoint = list2.get(i2);
                    stringBuffer.append(latLonPoint.getLongitude());
                    stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                    stringBuffer.append(latLonPoint.getLatitude());
                    if (i2 < list2.size() - 1) {
                        stringBuffer.append(";");
                    }
                }
                if (i < this.f9968e.size() - 1) {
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
            return this.f9972i;
        }

        public void setExclude(String str) {
            this.f9972i = str;
        }

        public int getShowFields() {
            return this.f9973j;
        }

        public void setShowFields(int i) {
            this.f9973j = i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9964a, i);
            parcel.writeInt(this.f9966c);
            parcel.writeTypedList(this.f9967d);
            List<List<LatLonPoint>> list = this.f9968e;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(list.size());
                Iterator<List<LatLonPoint>> it = this.f9968e.iterator();
                while (it.hasNext()) {
                    parcel.writeTypedList(it.next());
                }
            }
            parcel.writeString(this.f9969f);
            parcel.writeInt(this.f9970g ? 1 : 0);
            parcel.writeInt(this.f9971h);
            parcel.writeString(this.f9972i);
            parcel.writeInt(this.f9973j);
        }

        public DriveRouteQuery(Parcel parcel) {
            this.f9966c = DrivingStrategy.DEFAULT.getValue();
            this.f9970g = true;
            this.f9971h = 0;
            this.f9972i = null;
            this.f9973j = 1;
            this.f9964a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f9966c = parcel.readInt();
            this.f9967d = parcel.createTypedArrayList(LatLonPoint.CREATOR);
            int i = parcel.readInt();
            if (i == 0) {
                this.f9968e = null;
            } else {
                this.f9968e = new ArrayList();
            }
            for (int i2 = 0; i2 < i; i2++) {
                this.f9968e.add(parcel.createTypedArrayList(LatLonPoint.CREATOR));
            }
            this.f9969f = parcel.readString();
            this.f9970g = parcel.readInt() == 1;
            this.f9971h = parcel.readInt();
            this.f9972i = parcel.readString();
            this.f9973j = parcel.readInt();
        }

        public DriveRouteQuery() {
            this.f9966c = DrivingStrategy.DEFAULT.getValue();
            this.f9970g = true;
            this.f9971h = 0;
            this.f9972i = null;
            this.f9973j = 1;
        }

        public int hashCode() {
            String str = this.f9969f;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            List<List<LatLonPoint>> list = this.f9968e;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            FromAndTo fromAndTo = this.f9964a;
            int iHashCode3 = (((iHashCode2 + (fromAndTo == null ? 0 : fromAndTo.hashCode())) * 31) + this.f9966c) * 31;
            List<LatLonPoint> list2 = this.f9967d;
            return ((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.f9971h;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            DriveRouteQuery driveRouteQuery = (DriveRouteQuery) obj;
            String str = this.f9969f;
            if (str == null) {
                if (driveRouteQuery.f9969f != null) {
                    return false;
                }
            } else if (!str.equals(driveRouteQuery.f9969f)) {
                return false;
            }
            List<List<LatLonPoint>> list = this.f9968e;
            if (list == null) {
                if (driveRouteQuery.f9968e != null) {
                    return false;
                }
            } else if (!list.equals(driveRouteQuery.f9968e)) {
                return false;
            }
            FromAndTo fromAndTo = this.f9964a;
            if (fromAndTo == null) {
                if (driveRouteQuery.f9964a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(driveRouteQuery.f9964a)) {
                return false;
            }
            if (this.f9966c != driveRouteQuery.f9966c) {
                return false;
            }
            List<LatLonPoint> list2 = this.f9967d;
            if (list2 == null) {
                if (driveRouteQuery.f9967d != null) {
                    return false;
                }
            } else if (!list2.equals(driveRouteQuery.f9967d) || this.f9970g != driveRouteQuery.isUseFerry() || this.f9971h != driveRouteQuery.f9971h || this.f9973j != driveRouteQuery.f9973j) {
                return false;
            }
            return true;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public DriveRouteQuery m86970clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearchV2", "DriveRouteQueryclone");
            }
            DriveRouteQuery driveRouteQuery = new DriveRouteQuery(this.f9964a, DrivingStrategy.fromValue(this.f9966c), this.f9967d, this.f9968e, this.f9969f);
            driveRouteQuery.setUseFerry(this.f9970g);
            driveRouteQuery.setCarType(this.f9971h);
            driveRouteQuery.setExclude(this.f9972i);
            driveRouteQuery.setShowFields(this.f9973j);
            driveRouteQuery.setNewEnergy(this.f9965b);
            return driveRouteQuery;
        }

        public boolean isUseFerry() {
            return this.f9970g;
        }

        public void setUseFerry(boolean z) {
            this.f9970g = z;
        }

        public void setCarType(int i) {
            this.f9971h = i;
        }
    }

    public static class RideRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<RideRouteQuery> CREATOR = new Parcelable.Creator<RideRouteQuery>() { // from class: com.amap.api.services.route.RouteSearchV2.RideRouteQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ RideRouteQuery createFromParcel(Parcel parcel) {
                return m7117a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ RideRouteQuery[] newArray(int i) {
                return m7118a(i);
            }

            /* JADX INFO: renamed from: a */
            private static RideRouteQuery m7117a(Parcel parcel) {
                return new RideRouteQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static RideRouteQuery[] m7118a(int i) {
                return new RideRouteQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private FromAndTo f9994a;

        /* JADX INFO: renamed from: b */
        private int f9995b;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public RideRouteQuery(FromAndTo fromAndTo) {
            this.f9995b = 1;
            this.f9994a = fromAndTo;
        }

        public FromAndTo getFromAndTo() {
            return this.f9994a;
        }

        public int getShowFields() {
            return this.f9995b;
        }

        public void setShowFields(int i) {
            this.f9995b = i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9994a, i);
            parcel.writeInt(this.f9995b);
        }

        public RideRouteQuery(Parcel parcel) {
            this.f9995b = 1;
            this.f9994a = (FromAndTo) parcel.readParcelable(RouteSearch.FromAndTo.class.getClassLoader());
            this.f9995b = parcel.readInt();
        }

        public RideRouteQuery() {
            this.f9995b = 1;
        }

        public int hashCode() {
            FromAndTo fromAndTo = this.f9994a;
            return (((fromAndTo == null ? 0 : fromAndTo.hashCode()) + 31) * 31) + this.f9995b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            RideRouteQuery rideRouteQuery = (RideRouteQuery) obj;
            FromAndTo fromAndTo = this.f9994a;
            if (fromAndTo == null) {
                if (rideRouteQuery.f9994a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(rideRouteQuery.f9994a)) {
                return false;
            }
            return this.f9995b == rideRouteQuery.f9995b;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public RideRouteQuery m86972clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearchV2", "RideRouteQueryclone");
            }
            RideRouteQuery rideRouteQuery = new RideRouteQuery(this.f9994a);
            rideRouteQuery.setShowFields(this.f9995b);
            return rideRouteQuery;
        }
    }

    public static class BusRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<BusRouteQuery> CREATOR = new Parcelable.Creator<BusRouteQuery>() { // from class: com.amap.api.services.route.RouteSearchV2.BusRouteQuery.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BusRouteQuery createFromParcel(Parcel parcel) {
                return m7111a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BusRouteQuery[] newArray(int i) {
                return m7112a(i);
            }

            /* JADX INFO: renamed from: a */
            private static BusRouteQuery m7111a(Parcel parcel) {
                return new BusRouteQuery(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static BusRouteQuery[] m7112a(int i) {
                return new BusRouteQuery[i];
            }
        };

        /* JADX INFO: renamed from: a */
        private FromAndTo f9940a;

        /* JADX INFO: renamed from: b */
        private int f9941b;

        /* JADX INFO: renamed from: c */
        private String f9942c;

        /* JADX INFO: renamed from: d */
        private String f9943d;

        /* JADX INFO: renamed from: e */
        private String f9944e;

        /* JADX INFO: renamed from: f */
        private String f9945f;

        /* JADX INFO: renamed from: g */
        private int f9946g;

        /* JADX INFO: renamed from: h */
        private String f9947h;

        /* JADX INFO: renamed from: i */
        private String f9948i;

        /* JADX INFO: renamed from: j */
        private String f9949j;

        /* JADX INFO: renamed from: k */
        private String f9950k;

        /* JADX INFO: renamed from: l */
        private int f9951l;

        /* JADX INFO: renamed from: m */
        private int f9952m;

        /* JADX INFO: renamed from: n */
        private int f9953n;

        /* JADX INFO: renamed from: o */
        private int f9954o;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public BusRouteQuery(FromAndTo fromAndTo, int i, String str, int i2) {
            this.f9951l = 5;
            this.f9952m = 0;
            this.f9953n = 4;
            this.f9954o = 1;
            this.f9940a = fromAndTo;
            this.f9941b = i;
            this.f9942c = str;
            this.f9946g = i2;
        }

        public FromAndTo getFromAndTo() {
            return this.f9940a;
        }

        public int getMode() {
            return this.f9941b;
        }

        public String getCity() {
            return this.f9942c;
        }

        public int getNightFlag() {
            return this.f9946g;
        }

        public String getCityd() {
            return this.f9943d;
        }

        public void setCityd(String str) {
            this.f9943d = str;
        }

        public int getShowFields() {
            return this.f9954o;
        }

        public void setShowFields(int i) {
            this.f9954o = i;
        }

        public String getDate() {
            return this.f9944e;
        }

        public void setDate(String str) {
            this.f9944e = str;
        }

        public String getTime() {
            return this.f9945f;
        }

        public void setTime(String str) {
            this.f9945f = str;
        }

        public String getOriginPoiId() {
            return this.f9947h;
        }

        public void setOriginPoiId(String str) {
            this.f9947h = str;
        }

        public String getDestinationPoiId() {
            return this.f9948i;
        }

        public void setDestinationPoiId(String str) {
            this.f9948i = str;
        }

        public String getAd1() {
            return this.f9949j;
        }

        public void setAd1(String str) {
            this.f9949j = str;
        }

        public String getAd2() {
            return this.f9950k;
        }

        public void setAd2(String str) {
            this.f9950k = str;
        }

        public int getAlternativeRoute() {
            return this.f9951l;
        }

        public void setAlternativeRoute(int i) {
            this.f9951l = i;
        }

        public int getMultiExport() {
            return this.f9952m;
        }

        public void setMultiExport(int i) {
            this.f9952m = i;
        }

        public int getMaxTrans() {
            return this.f9953n;
        }

        public void setMaxTrans(int i) {
            this.f9953n = i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f9940a, i);
            parcel.writeInt(this.f9941b);
            parcel.writeString(this.f9942c);
            parcel.writeInt(this.f9946g);
            parcel.writeString(this.f9943d);
            parcel.writeInt(this.f9954o);
            parcel.writeString(this.f9947h);
            parcel.writeString(this.f9948i);
            parcel.writeString(this.f9949j);
            parcel.writeString(this.f9950k);
            parcel.writeInt(this.f9951l);
            parcel.writeInt(this.f9953n);
            parcel.writeInt(this.f9952m);
            parcel.writeString(this.f9944e);
            parcel.writeString(this.f9945f);
        }

        public BusRouteQuery(Parcel parcel) {
            this.f9941b = 0;
            this.f9946g = 0;
            this.f9951l = 5;
            this.f9952m = 0;
            this.f9953n = 4;
            this.f9954o = 1;
            this.f9940a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f9941b = parcel.readInt();
            this.f9942c = parcel.readString();
            this.f9946g = parcel.readInt();
            this.f9943d = parcel.readString();
            this.f9954o = parcel.readInt();
            this.f9947h = parcel.readString();
            this.f9948i = parcel.readString();
            this.f9944e = parcel.readString();
            this.f9945f = parcel.readString();
            this.f9953n = parcel.readInt();
            this.f9952m = parcel.readInt();
            this.f9951l = parcel.readInt();
            this.f9949j = parcel.readString();
            this.f9950k = parcel.readString();
        }

        public BusRouteQuery() {
            this.f9941b = 0;
            this.f9946g = 0;
            this.f9951l = 5;
            this.f9952m = 0;
            this.f9953n = 4;
            this.f9954o = 1;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((this.f9940a.hashCode() * 31) + this.f9941b) * 31) + this.f9942c.hashCode()) * 31) + this.f9943d.hashCode()) * 31) + this.f9944e.hashCode()) * 31) + this.f9945f.hashCode()) * 31) + this.f9946g) * 31) + this.f9947h.hashCode()) * 31) + this.f9948i.hashCode()) * 31) + this.f9949j.hashCode()) * 31) + this.f9950k.hashCode()) * 31) + this.f9951l) * 31) + this.f9952m) * 31) + this.f9953n) * 31) + this.f9954o;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            BusRouteQuery busRouteQuery = (BusRouteQuery) obj;
            if (this.f9941b == busRouteQuery.f9941b && this.f9946g == busRouteQuery.f9946g && this.f9947h.equals(busRouteQuery.f9947h) && this.f9948i.equals(busRouteQuery.f9948i) && this.f9951l == busRouteQuery.f9951l && this.f9952m == busRouteQuery.f9952m && this.f9953n == busRouteQuery.f9953n && this.f9954o == busRouteQuery.f9954o && this.f9940a.equals(busRouteQuery.f9940a) && this.f9942c.equals(busRouteQuery.f9942c) && this.f9943d.equals(busRouteQuery.f9943d) && this.f9944e.equals(busRouteQuery.f9944e) && this.f9945f.equals(busRouteQuery.f9945f) && this.f9949j.equals(busRouteQuery.f9949j)) {
                return this.f9950k.equals(busRouteQuery.f9950k);
            }
            return false;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public BusRouteQuery m86969clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C4249j.m6618a(e, "RouteSearchV2", "BusRouteQueryclone");
            }
            BusRouteQuery busRouteQuery = new BusRouteQuery(this.f9940a, this.f9941b, this.f9942c, this.f9946g);
            busRouteQuery.setCityd(this.f9943d);
            busRouteQuery.setShowFields(this.f9954o);
            busRouteQuery.setDate(this.f9944e);
            busRouteQuery.setTime(this.f9945f);
            busRouteQuery.setAd1(this.f9949j);
            busRouteQuery.setAd2(this.f9950k);
            busRouteQuery.setOriginPoiId(this.f9947h);
            busRouteQuery.setDestinationPoiId(this.f9948i);
            busRouteQuery.setMaxTrans(this.f9953n);
            busRouteQuery.setMultiExport(this.f9952m);
            busRouteQuery.setAlternativeRoute(this.f9951l);
            return busRouteQuery;
        }
    }
}
