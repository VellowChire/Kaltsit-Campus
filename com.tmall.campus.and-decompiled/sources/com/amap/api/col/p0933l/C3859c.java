package com.amap.api.col.p0933l;

import android.os.Bundle;
import com.amap.api.fence.DistrictItem;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.PoiItem;
import com.amap.api.location.DPoint;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.c */
/* JADX INFO: compiled from: GeoFenceSearchResultParser.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3859c {

    /* JADX INFO: renamed from: a */
    public static long f6115a;

    /* JADX INFO: renamed from: a */
    public static int m3632a(String str, List<GeoFence> list, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        int i;
        try {
            JSONObject jSONObject = new JSONObject(str);
            char c = 0;
            int iOptInt = jSONObject.optInt("status", 0);
            int iOptInt2 = jSONObject.optInt("infocode", 0);
            if (iOptInt == 1 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("pois")) != null) {
                int i2 = 0;
                while (i2 < jSONArrayOptJSONArray.length()) {
                    GeoFence geoFence = new GeoFence();
                    PoiItem poiItem = new PoiItem();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    poiItem.setPoiId(jSONObject2.optString("id"));
                    poiItem.setPoiName(jSONObject2.optString("name"));
                    poiItem.setPoiType(jSONObject2.optString("type"));
                    poiItem.setTypeCode(jSONObject2.optString("typecode"));
                    poiItem.setAddress(jSONObject2.optString("address"));
                    String strOptString = jSONObject2.optString("location");
                    if (strOptString != null) {
                        String[] strArrSplit = strOptString.split(SymbolExpUtil.SYMBOL_COMMA);
                        poiItem.setLongitude(Double.parseDouble(strArrSplit[c]));
                        poiItem.setLatitude(Double.parseDouble(strArrSplit[1]));
                        List<List<DPoint>> arrayList = new ArrayList<>();
                        ArrayList arrayList2 = new ArrayList();
                        i = iOptInt2;
                        DPoint dPoint = new DPoint(poiItem.getLatitude(), poiItem.getLongitude());
                        arrayList2.add(dPoint);
                        arrayList.add(arrayList2);
                        geoFence.setPointList(arrayList);
                        geoFence.setCenter(dPoint);
                    } else {
                        i = iOptInt2;
                    }
                    poiItem.setTel(jSONObject2.optString(MUSConstants.TEL));
                    poiItem.setProvince(jSONObject2.optString("pname"));
                    poiItem.setCity(jSONObject2.optString("cityname"));
                    poiItem.setAdname(jSONObject2.optString("adname"));
                    geoFence.setPoiItem(poiItem);
                    StringBuilder sb = new StringBuilder();
                    sb.append(m3633a());
                    geoFence.setFenceId(sb.toString());
                    if (bundle != null) {
                        geoFence.setCustomId(bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID));
                        geoFence.setPendingIntentAction(bundle.getString("pendingIntentAction"));
                        geoFence.setType(2);
                        geoFence.setRadius(bundle.getFloat("fenceRadius"));
                        geoFence.setExpiration(bundle.getLong("expiration"));
                        geoFence.setActivatesAction(bundle.getInt("activatesAction", 1));
                    }
                    if (list != null) {
                        list.add(geoFence);
                    }
                    i2++;
                    iOptInt2 = i;
                    c = 0;
                }
            }
            return iOptInt2;
        } catch (Throwable unused) {
            return 5;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m3634b(String str, List<GeoFence> list, Bundle bundle) {
        return m3632a(str, list, bundle);
    }

    /* JADX INFO: renamed from: c */
    public final int m3636c(String str, List<GeoFence> list, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList;
        String str2;
        int i;
        String str3;
        String str4;
        float f;
        long j;
        boolean z;
        long j2;
        int i2;
        int i3;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("status", 0);
            int iOptInt2 = jSONObject.optInt("infocode", 0);
            String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
            String string2 = bundle.getString("pendingIntentAction");
            float f2 = bundle.getFloat("fenceRadius");
            long j3 = bundle.getLong("expiration");
            int i4 = bundle.getInt("activatesAction", 1);
            if (iOptInt == 1 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("districts")) != null) {
                int i5 = 0;
                while (i5 < jSONArrayOptJSONArray.length()) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    GeoFence geoFence = new GeoFence();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i5);
                    String strOptString = jSONObject2.optString("citycode");
                    String strOptString2 = jSONObject2.optString("adcode");
                    String strOptString3 = jSONObject2.optString("name");
                    JSONArray jSONArray = jSONArrayOptJSONArray;
                    String string3 = jSONObject2.getString("center");
                    int i6 = iOptInt2;
                    DPoint dPoint = new DPoint();
                    int i7 = i5;
                    String str5 = SymbolExpUtil.SYMBOL_COMMA;
                    if (string3 != null) {
                        String[] strArrSplit = string3.split(SymbolExpUtil.SYMBOL_COMMA);
                        arrayList = arrayList2;
                        str2 = strOptString3;
                        dPoint.setLatitude(Double.parseDouble(strArrSplit[1]));
                        dPoint.setLongitude(Double.parseDouble(strArrSplit[0]));
                        geoFence.setCenter(dPoint);
                    } else {
                        arrayList = arrayList2;
                        str2 = strOptString3;
                    }
                    geoFence.setCustomId(string);
                    geoFence.setPendingIntentAction(string2);
                    geoFence.setType(3);
                    geoFence.setRadius(f2);
                    geoFence.setExpiration(j3);
                    geoFence.setActivatesAction(i4);
                    StringBuilder sb = new StringBuilder();
                    sb.append(m3633a());
                    geoFence.setFenceId(sb.toString());
                    String strOptString4 = jSONObject2.optString("polyline");
                    if (strOptString4 != null) {
                        String[] strArrSplit2 = strOptString4.split(SymbolExpUtil.SYMBOL_VERTICALBAR);
                        int length = strArrSplit2.length;
                        i = i4;
                        float fMin = Float.MAX_VALUE;
                        float fMax = Float.MIN_VALUE;
                        int i8 = 0;
                        while (i8 < length) {
                            String str6 = string;
                            String str7 = strArrSplit2[i8];
                            String[] strArr = strArrSplit2;
                            DistrictItem districtItem = new DistrictItem();
                            String str8 = string2;
                            List<DPoint> arrayList4 = new ArrayList<>();
                            districtItem.setCitycode(strOptString);
                            districtItem.setAdcode(strOptString2);
                            String str9 = strOptString2;
                            String str10 = str2;
                            districtItem.setDistrictName(str10);
                            str2 = str10;
                            String[] strArrSplit3 = str7.split(";");
                            float f3 = f2;
                            int i9 = 0;
                            while (i9 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i9].split(str5);
                                String str11 = str5;
                                String[] strArr2 = strArrSplit3;
                                if (strArrSplit4.length > 1) {
                                    String str12 = strArrSplit4[1];
                                    String str13 = strArrSplit4[0];
                                    j2 = j3;
                                    double d = Double.parseDouble(str12);
                                    i2 = length;
                                    i3 = i8;
                                    arrayList4.add(new DPoint(d, Double.parseDouble(str13)));
                                } else {
                                    j2 = j3;
                                    i2 = length;
                                    i3 = i8;
                                }
                                i9++;
                                length = i2;
                                str5 = str11;
                                strArrSplit3 = strArr2;
                                j3 = j2;
                                i8 = i3;
                            }
                            String str14 = str5;
                            long j4 = j3;
                            int i10 = length;
                            int i11 = i8;
                            if (arrayList4.size() > 100.0f) {
                                try {
                                    arrayList4 = m3635a(arrayList4, 100.0f);
                                } catch (Throwable unused) {
                                    return 5;
                                }
                            }
                            arrayList3.add(arrayList4);
                            districtItem.setPolyline(arrayList4);
                            ArrayList arrayList5 = arrayList;
                            arrayList5.add(districtItem);
                            fMax = Math.max(fMax, C3805a.m3167b(dPoint, arrayList4));
                            fMin = Math.min(fMin, C3805a.m3160a(dPoint, arrayList4));
                            i8 = i11 + 1;
                            length = i10;
                            arrayList = arrayList5;
                            string = str6;
                            strArrSplit2 = strArr;
                            string2 = str8;
                            strOptString2 = str9;
                            f2 = f3;
                            str5 = str14;
                            j3 = j4;
                        }
                        z = false;
                        str3 = string;
                        str4 = string2;
                        f = f2;
                        j = j3;
                        geoFence.setMaxDis2Center(fMax);
                        geoFence.setMinDis2Center(fMin);
                        geoFence.setDistrictItemList(arrayList);
                        geoFence.setPointList(arrayList3);
                        list.add(geoFence);
                    } else {
                        i = i4;
                        str3 = string;
                        str4 = string2;
                        f = f2;
                        j = j3;
                        z = false;
                    }
                    i5 = i7 + 1;
                    jSONArrayOptJSONArray = jSONArray;
                    iOptInt2 = i6;
                    i4 = i;
                    string = str3;
                    string2 = str4;
                    f2 = f;
                    j3 = j;
                }
            }
            return iOptInt2;
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized long m3633a() {
        try {
            long jM17762b = C5635i.m17762b();
            long j = f6115a;
            if (jM17762b > j) {
                f6115a = jM17762b;
            } else {
                f6115a = j + 1;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6115a;
    }

    /* JADX INFO: renamed from: a */
    public final List<DPoint> m3635a(List<DPoint> list, float f) {
        if (list == null) {
            return null;
        }
        if (list.size() <= 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        DPoint dPoint = list.get(0);
        DPoint dPoint2 = list.get(list.size() - 1);
        double d = 0.0d;
        int i = 0;
        for (int i2 = 1; i2 < list.size() - 1; i2++) {
            double dM3631a = m3631a(list.get(i2), dPoint, dPoint2);
            if (dM3631a > d) {
                i = i2;
                d = dM3631a;
            }
        }
        if (d < f) {
            arrayList.add(dPoint);
            arrayList.add(dPoint2);
            return arrayList;
        }
        List<DPoint> listM3635a = m3635a(list.subList(0, i + 1), f);
        List<DPoint> listM3635a2 = m3635a(list.subList(i, list.size()), f);
        arrayList.addAll(listM3635a);
        arrayList.remove(arrayList.size() - 1);
        arrayList.addAll(listM3635a2);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static double m3631a(DPoint dPoint, DPoint dPoint2, DPoint dPoint3) {
        double longitude;
        double latitude;
        double longitude2 = dPoint.getLongitude() - dPoint2.getLongitude();
        double latitude2 = dPoint.getLatitude() - dPoint2.getLatitude();
        double longitude3 = dPoint3.getLongitude() - dPoint2.getLongitude();
        double latitude3 = dPoint3.getLatitude() - dPoint2.getLatitude();
        double d = ((longitude2 * longitude3) + (latitude2 * latitude3)) / ((longitude3 * longitude3) + (latitude3 * latitude3));
        boolean z = dPoint2.getLongitude() == dPoint3.getLongitude() && dPoint2.getLatitude() == dPoint3.getLatitude();
        if (d < 0.0d || z) {
            longitude = dPoint2.getLongitude();
            latitude = dPoint2.getLatitude();
        } else if (d > 1.0d) {
            longitude = dPoint3.getLongitude();
            latitude = dPoint3.getLatitude();
        } else {
            double longitude4 = dPoint2.getLongitude() + (longitude3 * d);
            latitude = dPoint2.getLatitude() + (d * latitude3);
            longitude = longitude4;
        }
        return C5635i.m17738a(new DPoint(dPoint.getLatitude(), dPoint.getLongitude()), new DPoint(latitude, longitude));
    }
}
