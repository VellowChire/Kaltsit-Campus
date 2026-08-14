package com.amap.api.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.services.district.DistrictSearchQuery;
import com.anythink.core.common.p157m.C4902f;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AMapLocation extends Location implements Parcelable, Cloneable {
    public static final String COORD_TYPE_GCJ02 = "GCJ02";
    public static final String COORD_TYPE_WGS84 = "WGS84";
    public static final Parcelable.Creator<AMapLocation> CREATOR = new Parcelable.Creator<AMapLocation>() { // from class: com.amap.api.location.AMapLocation.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AMapLocation createFromParcel(Parcel parcel) {
            return m6809a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AMapLocation[] newArray(int i) {
            return m6810a(i);
        }

        /* JADX INFO: renamed from: a */
        private static AMapLocation m6809a(Parcel parcel) {
            AMapLocation aMapLocation = new AMapLocation((Location) Location.CREATOR.createFromParcel(parcel));
            aMapLocation.f9080h = parcel.readString();
            aMapLocation.f9081i = parcel.readString();
            aMapLocation.f9065B = parcel.readString();
            aMapLocation.f9073a = parcel.readString();
            aMapLocation.f9077e = parcel.readString();
            aMapLocation.f9079g = parcel.readString();
            aMapLocation.f9083k = parcel.readString();
            aMapLocation.f9078f = parcel.readString();
            aMapLocation.f9088p = parcel.readInt();
            aMapLocation.f9089q = parcel.readString();
            aMapLocation.f9074b = parcel.readString();
            aMapLocation.f9069F = parcel.readInt() != 0;
            aMapLocation.f9087o = parcel.readInt() != 0;
            aMapLocation.f9092t = parcel.readDouble();
            aMapLocation.f9090r = parcel.readString();
            aMapLocation.f9091s = parcel.readInt();
            aMapLocation.f9093u = parcel.readDouble();
            aMapLocation.f9067D = parcel.readInt() != 0;
            aMapLocation.f9086n = parcel.readString();
            aMapLocation.f9082j = parcel.readString();
            aMapLocation.f9076d = parcel.readString();
            aMapLocation.f9084l = parcel.readString();
            aMapLocation.f9064A = parcel.readInt();
            aMapLocation.f9066C = parcel.readInt();
            aMapLocation.f9085m = parcel.readString();
            aMapLocation.f9068E = parcel.readString();
            aMapLocation.f9070G = parcel.readString();
            aMapLocation.f9071H = parcel.readInt();
            aMapLocation.f9072I = parcel.readInt();
            return aMapLocation;
        }

        /* JADX INFO: renamed from: a */
        private static AMapLocation[] m6810a(int i) {
            return new AMapLocation[i];
        }
    };
    public static final int ERROR_CODE_AIRPLANEMODE_WIFIOFF = 18;
    public static final int ERROR_CODE_FAILURE_AUTH = 7;
    public static final int ERROR_CODE_FAILURE_CELL = 11;
    public static final int ERROR_CODE_FAILURE_COARSE_LOCATION = 20;
    public static final int ERROR_CODE_FAILURE_CONNECTION = 4;
    public static final int ERROR_CODE_FAILURE_INIT = 9;
    public static final int ERROR_CODE_FAILURE_LOCATION = 6;
    public static final int ERROR_CODE_FAILURE_LOCATION_PARAMETER = 3;
    public static final int ERROR_CODE_FAILURE_LOCATION_PERMISSION = 12;
    public static final int ERROR_CODE_FAILURE_NOENOUGHSATELLITES = 14;
    public static final int ERROR_CODE_FAILURE_NOWIFIANDAP = 13;
    public static final int ERROR_CODE_FAILURE_PARSER = 5;
    public static final int ERROR_CODE_FAILURE_SIMULATION_LOCATION = 15;
    public static final int ERROR_CODE_FAILURE_WIFI_INFO = 2;
    public static final int ERROR_CODE_INVALID_PARAMETER = 1;
    public static final int ERROR_CODE_NOCGI_WIFIOFF = 19;
    public static final int ERROR_CODE_NO_COMPENSATION_CACHE = 33;
    public static final int ERROR_CODE_SERVICE_FAIL = 10;
    public static final int ERROR_CODE_UNKNOWN = 8;
    public static final int GPS_ACCURACY_BAD = 0;
    public static final int GPS_ACCURACY_GOOD = 1;
    public static final int GPS_ACCURACY_UNKNOWN = -1;
    public static final int LOCATION_COMPENSATION = 10;
    public static final int LOCATION_SUCCESS = 0;
    public static final int LOCATION_TYPE_AMAP = 7;
    public static final int LOCATION_TYPE_CELL = 6;
    public static final int LOCATION_TYPE_COARSE_LOCATION = 11;
    public static final int LOCATION_TYPE_FAST = 3;
    public static final int LOCATION_TYPE_FIX_CACHE = 4;
    public static final int LOCATION_TYPE_GPS = 1;
    public static final int LOCATION_TYPE_LAST_LOCATION_CACHE = 9;
    public static final int LOCATION_TYPE_OFFLINE = 8;
    public static final int LOCATION_TYPE_SAME_REQ = 2;
    public static final int LOCATION_TYPE_WIFI = 5;
    public static final int TRUSTED_LEVEL_BAD = 4;
    public static final int TRUSTED_LEVEL_HIGH = 1;
    public static final int TRUSTED_LEVEL_LOW = 3;
    public static final int TRUSTED_LEVEL_NORMAL = 2;

    /* JADX INFO: renamed from: A */
    private int f9064A;

    /* JADX INFO: renamed from: B */
    private String f9065B;

    /* JADX INFO: renamed from: C */
    private int f9066C;

    /* JADX INFO: renamed from: D */
    private boolean f9067D;

    /* JADX INFO: renamed from: E */
    private String f9068E;

    /* JADX INFO: renamed from: F */
    private boolean f9069F;

    /* JADX INFO: renamed from: G */
    private String f9070G;

    /* JADX INFO: renamed from: H */
    private int f9071H;

    /* JADX INFO: renamed from: I */
    private int f9072I;

    /* JADX INFO: renamed from: a */
    protected String f9073a;

    /* JADX INFO: renamed from: b */
    protected String f9074b;

    /* JADX INFO: renamed from: c */
    AMapLocationQualityReport f9075c;

    /* JADX INFO: renamed from: d */
    private String f9076d;

    /* JADX INFO: renamed from: e */
    private String f9077e;

    /* JADX INFO: renamed from: f */
    private String f9078f;

    /* JADX INFO: renamed from: g */
    private String f9079g;

    /* JADX INFO: renamed from: h */
    private String f9080h;

    /* JADX INFO: renamed from: i */
    private String f9081i;

    /* JADX INFO: renamed from: j */
    private String f9082j;

    /* JADX INFO: renamed from: k */
    private String f9083k;

    /* JADX INFO: renamed from: l */
    private String f9084l;

    /* JADX INFO: renamed from: m */
    private String f9085m;

    /* JADX INFO: renamed from: n */
    private String f9086n;

    /* JADX INFO: renamed from: o */
    private boolean f9087o;

    /* JADX INFO: renamed from: p */
    private int f9088p;

    /* JADX INFO: renamed from: q */
    private String f9089q;

    /* JADX INFO: renamed from: r */
    private String f9090r;

    /* JADX INFO: renamed from: s */
    private int f9091s;

    /* JADX INFO: renamed from: t */
    private double f9092t;

    /* JADX INFO: renamed from: u */
    private double f9093u;

    /* JADX INFO: renamed from: v */
    private double f9094v;

    /* JADX INFO: renamed from: w */
    private float f9095w;

    /* JADX INFO: renamed from: x */
    private float f9096x;

    /* JADX INFO: renamed from: y */
    private Bundle f9097y;

    /* JADX INFO: renamed from: z */
    private String f9098z;

    @Override // android.location.Location, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getGpsAccuracyStatus() {
        return this.f9066C;
    }

    public void setGpsAccuracyStatus(int i) {
        this.f9066C = i;
    }

    public AMapLocation(String str) {
        super(str);
        this.f9076d = "";
        this.f9077e = "";
        this.f9078f = "";
        this.f9079g = "";
        this.f9080h = "";
        this.f9081i = "";
        this.f9082j = "";
        this.f9083k = "";
        this.f9084l = "";
        this.f9085m = "";
        this.f9086n = "";
        this.f9087o = true;
        this.f9088p = 0;
        this.f9089q = "success";
        this.f9090r = "";
        this.f9091s = 0;
        this.f9092t = 0.0d;
        this.f9093u = 0.0d;
        this.f9094v = 0.0d;
        this.f9095w = 0.0f;
        this.f9096x = 0.0f;
        this.f9097y = null;
        this.f9064A = 0;
        this.f9065B = "";
        this.f9066C = -1;
        this.f9067D = false;
        this.f9068E = "";
        this.f9069F = false;
        this.f9073a = "";
        this.f9074b = "";
        this.f9075c = new AMapLocationQualityReport();
        this.f9070G = COORD_TYPE_GCJ02;
        this.f9071H = 1;
        this.f9098z = str;
    }

    public AMapLocation(Location location) {
        super(location);
        this.f9076d = "";
        this.f9077e = "";
        this.f9078f = "";
        this.f9079g = "";
        this.f9080h = "";
        this.f9081i = "";
        this.f9082j = "";
        this.f9083k = "";
        this.f9084l = "";
        this.f9085m = "";
        this.f9086n = "";
        this.f9087o = true;
        this.f9088p = 0;
        this.f9089q = "success";
        this.f9090r = "";
        this.f9091s = 0;
        this.f9092t = 0.0d;
        this.f9093u = 0.0d;
        this.f9094v = 0.0d;
        this.f9095w = 0.0f;
        this.f9096x = 0.0f;
        this.f9097y = null;
        this.f9064A = 0;
        this.f9065B = "";
        this.f9066C = -1;
        this.f9067D = false;
        this.f9068E = "";
        this.f9069F = false;
        this.f9073a = "";
        this.f9074b = "";
        this.f9075c = new AMapLocationQualityReport();
        this.f9070G = COORD_TYPE_GCJ02;
        this.f9071H = 1;
        this.f9092t = location.getLatitude();
        this.f9093u = location.getLongitude();
        this.f9094v = location.getAltitude();
        this.f9096x = location.getBearing();
        this.f9095w = location.getSpeed();
        this.f9098z = location.getProvider();
        this.f9097y = location.getExtras() != null ? new Bundle(location.getExtras()) : null;
    }

    public int getLocationType() {
        return this.f9091s;
    }

    public void setLocationType(int i) {
        this.f9091s = i;
    }

    public String getLocationDetail() {
        return this.f9090r;
    }

    public void setLocationDetail(String str) {
        this.f9090r = str;
    }

    public int getErrorCode() {
        return this.f9088p;
    }

    public void setErrorCode(int i) {
        if (this.f9088p != 0) {
            return;
        }
        this.f9089q = C5635i.m17743a(i);
        this.f9088p = i;
    }

    public String getErrorInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9089q);
        if (this.f9088p != 0) {
            sb.append(" 请到http://lbs.amap.com/api/android-location-sdk/guide/utilities/errorcode/查看错误码说明");
            sb.append(",错误详细信息:" + this.f9090r);
        }
        return sb.toString();
    }

    public void setErrorInfo(String str) {
        this.f9089q = str;
    }

    public String getCountry() {
        return this.f9083k;
    }

    public void setCountry(String str) {
        this.f9083k = str;
    }

    public String getRoad() {
        return this.f9084l;
    }

    public void setRoad(String str) {
        this.f9084l = str;
    }

    public String getAddress() {
        return this.f9081i;
    }

    public void setAddress(String str) {
        this.f9081i = str;
    }

    public String getProvince() {
        return this.f9076d;
    }

    public void setProvince(String str) {
        this.f9076d = str;
    }

    public String getCity() {
        return this.f9077e;
    }

    public void setCity(String str) {
        this.f9077e = str;
    }

    public String getDistrict() {
        return this.f9078f;
    }

    public void setDistrict(String str) {
        this.f9078f = str;
    }

    public String getCityCode() {
        return this.f9079g;
    }

    public void setCityCode(String str) {
        this.f9079g = str;
    }

    public String getAdCode() {
        return this.f9080h;
    }

    public void setAdCode(String str) {
        this.f9080h = str;
    }

    public String getPoiName() {
        return this.f9082j;
    }

    public void setPoiName(String str) {
        this.f9082j = str;
    }

    @Override // android.location.Location
    public double getLatitude() {
        return this.f9092t;
    }

    @Override // android.location.Location
    public void setLatitude(double d) {
        this.f9092t = d;
    }

    @Override // android.location.Location
    public double getLongitude() {
        return this.f9093u;
    }

    @Override // android.location.Location
    public void setLongitude(double d) {
        this.f9093u = d;
    }

    public int getSatellites() {
        return this.f9064A;
    }

    public void setSatellites(int i) {
        this.f9064A = i;
    }

    public String getStreet() {
        return this.f9085m;
    }

    public void setStreet(String str) {
        this.f9085m = str;
    }

    public String getStreetNum() {
        return this.f9086n;
    }

    public void setNumber(String str) {
        this.f9086n = str;
    }

    public void setOffset(boolean z) {
        this.f9087o = z;
    }

    public boolean isOffset() {
        return this.f9087o;
    }

    public String getAoiName() {
        return this.f9065B;
    }

    public void setAoiName(String str) {
        this.f9065B = str;
    }

    public String getBuildingId() {
        return this.f9073a;
    }

    public void setBuildingId(String str) {
        this.f9073a = str;
    }

    public String getFloor() {
        return this.f9074b;
    }

    public boolean isFixLastLocation() {
        return this.f9069F;
    }

    public void setFixLastLocation(boolean z) {
        this.f9069F = z;
    }

    public void setFloor(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = str.replace(UTConstant.Args.UT_SUCCESS_F, "");
            try {
                Integer.parseInt(str);
            } catch (Throwable th) {
                C5628b.m17647a(th, "AmapLoc", "setFloor");
                str = null;
            }
        }
        this.f9074b = str;
    }

    @Override // android.location.Location
    public boolean isMock() {
        return this.f9067D;
    }

    @Override // android.location.Location
    public void setMock(boolean z) {
        this.f9067D = z;
    }

    public String getDescription() {
        return this.f9068E;
    }

    public void setDescription(String str) {
        this.f9068E = str;
    }

    @Override // android.location.Location
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("latitude=" + this.f9092t + "#");
            stringBuffer.append("longitude=" + this.f9093u + "#");
            stringBuffer.append("province=" + this.f9076d + "#");
            stringBuffer.append("coordType=" + this.f9070G + "#");
            stringBuffer.append("city=" + this.f9077e + "#");
            stringBuffer.append("district=" + this.f9078f + "#");
            stringBuffer.append("cityCode=" + this.f9079g + "#");
            stringBuffer.append("adCode=" + this.f9080h + "#");
            stringBuffer.append("address=" + this.f9081i + "#");
            stringBuffer.append("country=" + this.f9083k + "#");
            stringBuffer.append("road=" + this.f9084l + "#");
            stringBuffer.append("poiName=" + this.f9082j + "#");
            stringBuffer.append("street=" + this.f9085m + "#");
            stringBuffer.append("streetNum=" + this.f9086n + "#");
            stringBuffer.append("aoiName=" + this.f9065B + "#");
            stringBuffer.append("poiid=" + this.f9073a + "#");
            stringBuffer.append("floor=" + this.f9074b + "#");
            stringBuffer.append("errorCode=" + this.f9088p + "#");
            stringBuffer.append("errorInfo=" + this.f9089q + "#");
            stringBuffer.append("locationDetail=" + this.f9090r + "#");
            stringBuffer.append("description=" + this.f9068E + "#");
            stringBuffer.append("locationType=" + this.f9091s + "#");
            StringBuilder sb = new StringBuilder("conScenario=");
            sb.append(this.f9072I);
            stringBuffer.append(sb.toString());
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    public String toStr() {
        return toStr(1);
    }

    public String toStr(int i) {
        JSONObject json;
        try {
            json = toJson(i);
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMapLocation", "toStr part2");
            json = null;
        }
        if (json == null) {
            return null;
        }
        return json.toString();
    }

    @Override // android.location.Location
    public float getAccuracy() {
        return super.getAccuracy();
    }

    @Override // android.location.Location
    public void setBearing(float f) {
        super.setBearing(f);
        while (f < 0.0f) {
            f += 360.0f;
        }
        while (f >= 360.0f) {
            f -= 360.0f;
        }
        this.f9096x = f;
    }

    @Override // android.location.Location
    public float getBearing() {
        return this.f9096x;
    }

    @Override // android.location.Location
    public void setAltitude(double d) {
        super.setAltitude(d);
        this.f9094v = d;
    }

    @Override // android.location.Location
    public double getAltitude() {
        return this.f9094v;
    }

    @Override // android.location.Location
    public void setSpeed(float f) {
        super.setSpeed(f);
        this.f9095w = f;
    }

    @Override // android.location.Location
    public float getSpeed() {
        return this.f9095w;
    }

    @Override // android.location.Location
    public void setProvider(String str) {
        super.setProvider(str);
        this.f9098z = str;
    }

    @Override // android.location.Location
    public String getProvider() {
        return this.f9098z;
    }

    @Override // android.location.Location
    public void setExtras(Bundle bundle) {
        super.setExtras(bundle);
        this.f9097y = bundle == null ? null : new Bundle(bundle);
    }

    @Override // android.location.Location
    public Bundle getExtras() {
        return this.f9097y;
    }

    public JSONObject toJson(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (i == 1) {
                try {
                    jSONObject.put("altitude", getAltitude());
                    jSONObject.put("speed", getSpeed());
                    jSONObject.put("bearing", getBearing());
                } catch (Throwable unused) {
                }
                jSONObject.put("citycode", this.f9079g);
                jSONObject.put("adcode", this.f9080h);
                jSONObject.put(DistrictSearchQuery.KEYWORDS_COUNTRY, this.f9083k);
                jSONObject.put(DistrictSearchQuery.KEYWORDS_PROVINCE, this.f9076d);
                jSONObject.put(DistrictSearchQuery.KEYWORDS_CITY, this.f9077e);
                jSONObject.put(DistrictSearchQuery.KEYWORDS_DISTRICT, this.f9078f);
                jSONObject.put("road", this.f9084l);
                jSONObject.put("street", this.f9085m);
                jSONObject.put("number", this.f9086n);
                jSONObject.put("poiname", this.f9082j);
                jSONObject.put("errorCode", this.f9088p);
                jSONObject.put(MyLocationStyle.ERROR_INFO, this.f9089q);
                jSONObject.put(MyLocationStyle.LOCATION_TYPE, this.f9091s);
                jSONObject.put("locationDetail", this.f9090r);
                jSONObject.put("aoiname", this.f9065B);
                jSONObject.put("address", this.f9081i);
                jSONObject.put("poiid", this.f9073a);
                jSONObject.put(AtomString.ATOM_EXT_floor, this.f9074b);
                jSONObject.put("description", this.f9068E);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        return jSONObject;
                    }
                }
                jSONObject.put("provider", getProvider());
                jSONObject.put(C4902f.f15101D, getLongitude());
                jSONObject.put("lat", getLatitude());
                jSONObject.put("accuracy", getAccuracy());
                jSONObject.put("isOffset", this.f9087o);
                jSONObject.put("isFixLastLocation", this.f9069F);
                jSONObject.put("coordType", this.f9070G);
                return jSONObject;
            }
            jSONObject.put("time", getTime());
            jSONObject.put("provider", getProvider());
            jSONObject.put(C4902f.f15101D, getLongitude());
            jSONObject.put("lat", getLatitude());
            jSONObject.put("accuracy", getAccuracy());
            jSONObject.put("isOffset", this.f9087o);
            jSONObject.put("isFixLastLocation", this.f9069F);
            jSONObject.put("coordType", this.f9070G);
            return jSONObject;
        } catch (Throwable th) {
            C5628b.m17647a(th, "AmapLoc", "toStr");
            return null;
        }
    }

    @Override // android.location.Location, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        try {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f9080h);
            parcel.writeString(this.f9081i);
            parcel.writeString(this.f9065B);
            parcel.writeString(this.f9073a);
            parcel.writeString(this.f9077e);
            parcel.writeString(this.f9079g);
            parcel.writeString(this.f9083k);
            parcel.writeString(this.f9078f);
            parcel.writeInt(this.f9088p);
            parcel.writeString(this.f9089q);
            parcel.writeString(this.f9074b);
            parcel.writeInt(this.f9069F ? 1 : 0);
            parcel.writeInt(this.f9087o ? 1 : 0);
            parcel.writeDouble(this.f9092t);
            parcel.writeString(this.f9090r);
            parcel.writeInt(this.f9091s);
            parcel.writeDouble(this.f9093u);
            parcel.writeInt(this.f9067D ? 1 : 0);
            parcel.writeString(this.f9086n);
            parcel.writeString(this.f9082j);
            parcel.writeString(this.f9076d);
            parcel.writeString(this.f9084l);
            parcel.writeInt(this.f9064A);
            parcel.writeInt(this.f9066C);
            parcel.writeString(this.f9085m);
            parcel.writeString(this.f9068E);
            parcel.writeString(this.f9070G);
            parcel.writeInt(this.f9071H);
            parcel.writeInt(this.f9072I);
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMapLocation", "writeToParcel");
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AMapLocation m86938clone() {
        try {
            super.clone();
        } catch (Throwable unused) {
        }
        AMapLocation aMapLocation = new AMapLocation(this);
        try {
            aMapLocation.setLatitude(this.f9092t);
            aMapLocation.setLongitude(this.f9093u);
            aMapLocation.setAdCode(this.f9080h);
            aMapLocation.setAddress(this.f9081i);
            aMapLocation.setAoiName(this.f9065B);
            aMapLocation.setBuildingId(this.f9073a);
            aMapLocation.setCity(this.f9077e);
            aMapLocation.setCityCode(this.f9079g);
            aMapLocation.setCountry(this.f9083k);
            aMapLocation.setDistrict(this.f9078f);
            aMapLocation.setErrorCode(this.f9088p);
            aMapLocation.setErrorInfo(this.f9089q);
            aMapLocation.setFloor(this.f9074b);
            aMapLocation.setFixLastLocation(this.f9069F);
            aMapLocation.setOffset(this.f9087o);
            aMapLocation.setLocationDetail(this.f9090r);
            aMapLocation.setLocationType(this.f9091s);
            aMapLocation.setMock(this.f9067D);
            aMapLocation.setNumber(this.f9086n);
            aMapLocation.setPoiName(this.f9082j);
            aMapLocation.setProvince(this.f9076d);
            aMapLocation.setRoad(this.f9084l);
            aMapLocation.setSatellites(this.f9064A);
            aMapLocation.setGpsAccuracyStatus(this.f9066C);
            aMapLocation.setStreet(this.f9085m);
            aMapLocation.setDescription(this.f9068E);
            aMapLocation.setExtras(getExtras());
            AMapLocationQualityReport aMapLocationQualityReport = this.f9075c;
            if (aMapLocationQualityReport != null) {
                aMapLocation.setLocationQualityReport(aMapLocationQualityReport.m86940clone());
            }
            aMapLocation.setCoordType(this.f9070G);
            aMapLocation.setTrustedLevel(this.f9071H);
            aMapLocation.setConScenario(this.f9072I);
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMapLocation", "clone");
        }
        return aMapLocation;
    }

    public AMapLocationQualityReport getLocationQualityReport() {
        return this.f9075c;
    }

    public void setLocationQualityReport(AMapLocationQualityReport aMapLocationQualityReport) {
        if (aMapLocationQualityReport == null) {
            return;
        }
        this.f9075c = aMapLocationQualityReport;
    }

    public String getCoordType() {
        return this.f9070G;
    }

    public void setCoordType(String str) {
        this.f9070G = str;
    }

    public void setTrustedLevel(int i) {
        this.f9071H = i;
    }

    public int getTrustedLevel() {
        return this.f9071H;
    }

    public int getConScenario() {
        return this.f9072I;
    }

    public void setConScenario(int i) {
        this.f9072I = i;
    }
}
