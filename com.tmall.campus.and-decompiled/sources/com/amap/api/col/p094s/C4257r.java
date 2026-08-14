package com.amap.api.col.p094s;

import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.amap.api.services.busline.BusLineItem;
import com.amap.api.services.busline.BusStationItem;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.core.SuggestionCity;
import com.amap.api.services.district.DistrictItem;
import com.amap.api.services.district.DistrictSearchQuery;
import com.amap.api.services.geocoder.AoiItem;
import com.amap.api.services.geocoder.BusinessArea;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeRoad;
import com.amap.api.services.geocoder.StreetNumber;
import com.amap.api.services.help.Tip;
import com.amap.api.services.nearby.NearbyInfo;
import com.amap.api.services.poisearch.Business;
import com.amap.api.services.poisearch.IndoorData;
import com.amap.api.services.poisearch.IndoorDataV2;
import com.amap.api.services.poisearch.Photo;
import com.amap.api.services.poisearch.PoiItemExtension;
import com.amap.api.services.poisearch.PoiNavi;
import com.amap.api.services.poisearch.SubPoiItem;
import com.amap.api.services.poisearch.SubPoiItemV2;
import com.amap.api.services.road.Crossroad;
import com.amap.api.services.route.BusPath;
import com.amap.api.services.route.BusPathV2;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.BusRouteResultV2;
import com.amap.api.services.route.BusStep;
import com.amap.api.services.route.BusStepV2;
import com.amap.api.services.route.ChargeStationInfo;
import com.amap.api.services.route.Cost;
import com.amap.api.services.route.DistanceItem;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.District;
import com.amap.api.services.route.Doorway;
import com.amap.api.services.route.DrivePath;
import com.amap.api.services.route.DrivePathV2;
import com.amap.api.services.route.DrivePlanPath;
import com.amap.api.services.route.DrivePlanStep;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.DriveStep;
import com.amap.api.services.route.DriveStepV2;
import com.amap.api.services.route.ElecConsumeInfo;
import com.amap.api.services.route.Navi;
import com.amap.api.services.route.Path;
import com.amap.api.services.route.Railway;
import com.amap.api.services.route.RailwaySpace;
import com.amap.api.services.route.RailwayStationItem;
import com.amap.api.services.route.RidePath;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RideRouteResultV2;
import com.amap.api.services.route.RideStep;
import com.amap.api.services.route.RouteBusLineItem;
import com.amap.api.services.route.RouteBusWalkItem;
import com.amap.api.services.route.RouteRailwayItem;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.RouteSearchCity;
import com.amap.api.services.route.TMC;
import com.amap.api.services.route.TaxiItem;
import com.amap.api.services.route.TaxiItemV2;
import com.amap.api.services.route.TimeInfo;
import com.amap.api.services.route.TimeInfosElement;
import com.amap.api.services.route.TruckPath;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.TruckStep;
import com.amap.api.services.route.WalkPath;
import com.amap.api.services.route.WalkRouteResult;
import com.amap.api.services.route.WalkRouteResultV2;
import com.amap.api.services.route.WalkStep;
import com.amap.api.services.routepoisearch.RoutePOIItem;
import com.amap.api.services.weather.LocalDayWeatherForecast;
import com.amap.api.services.weather.LocalWeatherForecast;
import com.amap.api.services.weather.LocalWeatherLive;
import com.anythink.core.common.p117d.C4556f;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.mobile.auth.gatewayauth.Constant;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.amap.api.col.s.r */
/* JADX INFO: compiled from: JSONHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4257r {

    /* JADX INFO: renamed from: a */
    public static String[] f8981a = {"010", "021", "022", "023", "1852", "1853"};

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<NearbyInfo> m6655a(JSONObject jSONObject, boolean z) throws JSONException {
        double dM6725u;
        double dM6725u2;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("datas");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return new ArrayList<>();
        }
        ArrayList<NearbyInfo> arrayList = new ArrayList<>();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            String strM6653a = m6653a(jSONObjectOptJSONObject, "userid");
            String strM6653a2 = m6653a(jSONObjectOptJSONObject, "location");
            if (strM6653a2 != null) {
                String[] strArrSplit = strM6653a2.split(SymbolExpUtil.SYMBOL_COMMA);
                if (strArrSplit.length == 2) {
                    dM6725u = m6725u(strArrSplit[0]);
                    dM6725u2 = m6725u(strArrSplit[1]);
                } else {
                    dM6725u = 0.0d;
                    dM6725u2 = 0.0d;
                }
            }
            String strM6653a3 = m6653a(jSONObjectOptJSONObject, "distance");
            long jM6727v = m6727v(m6653a(jSONObjectOptJSONObject, "updatetime"));
            int iM6721s = m6721s(strM6653a3);
            LatLonPoint latLonPoint = new LatLonPoint(dM6725u2, dM6725u);
            NearbyInfo nearbyInfo = new NearbyInfo();
            nearbyInfo.setUserID(strM6653a);
            nearbyInfo.setTimeStamp(jM6727v);
            nearbyInfo.setPoint(latLonPoint);
            if (z) {
                nearbyInfo.setDrivingDistance(iM6721s);
            } else {
                nearbyInfo.setDistance(iM6721s);
            }
            arrayList.add(nearbyInfo);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<SuggestionCity> m6654a(JSONObject jSONObject) throws JSONException, NumberFormatException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<SuggestionCity> arrayList = new ArrayList<>();
        if (!jSONObject.has("cities") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("cities")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(new SuggestionCity(m6653a(jSONObjectOptJSONObject, "name"), m6653a(jSONObjectOptJSONObject, "citycode"), m6653a(jSONObjectOptJSONObject, "adcode"), m6721s(m6653a(jSONObjectOptJSONObject, "num"))));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList<String> m6670b(JSONObject jSONObject) throws JSONException {
        ArrayList<String> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("keywords");
        if (jSONArrayOptJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(jSONArrayOptJSONArray.optString(i));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList<PoiItem> m6678c(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<PoiItem> arrayList = new ArrayList<>();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("pois")) != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(m6687e(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList<PoiItemV2> m6683d(JSONObject jSONObject) throws JSONException {
        ArrayList<PoiItemV2> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(m6691f(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static PoiItem m6687e(JSONObject jSONObject) throws JSONException {
        PoiItem poiItem = new PoiItem(m6653a(jSONObject, "id"), m6676c(jSONObject, "location"), m6653a(jSONObject, "name"), m6653a(jSONObject, "address"));
        poiItem.setAdCode(m6653a(jSONObject, "adcode"));
        poiItem.setProvinceName(m6653a(jSONObject, "pname"));
        poiItem.setCityName(m6653a(jSONObject, "cityname"));
        poiItem.setAdName(m6653a(jSONObject, "adname"));
        poiItem.setCityCode(m6653a(jSONObject, "citycode"));
        poiItem.setProvinceCode(m6653a(jSONObject, "pcode"));
        poiItem.setDirection(m6653a(jSONObject, "direction"));
        if (jSONObject.has("distance")) {
            String strM6653a = m6653a(jSONObject, "distance");
            if (!m6702i(strM6653a)) {
                try {
                    poiItem.setDistance((int) Float.parseFloat(strM6653a));
                } catch (NumberFormatException e) {
                    C4249j.m6618a(e, "JSONHelper", "parseBasePoi");
                } catch (Exception e2) {
                    C4249j.m6618a(e2, "JSONHelper", "parseBasePoi");
                }
            }
        }
        poiItem.setTel(m6653a(jSONObject, MUSConstants.TEL));
        poiItem.setTypeDes(m6653a(jSONObject, "type"));
        poiItem.setEnter(m6676c(jSONObject, "entr_location"));
        poiItem.setExit(m6676c(jSONObject, "exit_location"));
        poiItem.setWebsite(m6653a(jSONObject, "website"));
        poiItem.setPostcode(m6653a(jSONObject, "postcode"));
        String strM6653a2 = m6653a(jSONObject, "business_area");
        if (m6702i(strM6653a2)) {
            strM6653a2 = m6653a(jSONObject, "businessarea");
        }
        poiItem.setBusinessArea(strM6653a2);
        poiItem.setEmail(m6653a(jSONObject, "email"));
        if (m6720r(m6653a(jSONObject, "indoor_map"))) {
            poiItem.setIndoorMap(false);
        } else {
            poiItem.setIndoorMap(true);
        }
        poiItem.setParkingType(m6653a(jSONObject, "parking_type"));
        ArrayList arrayList = new ArrayList();
        if (jSONObject.has("children")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(m6707l(jSONObjectOptJSONObject));
                    }
                }
            }
            poiItem.setSubPois(arrayList);
        }
        poiItem.setIndoorDate(m6688e(jSONObject, "indoor_data"));
        poiItem.setPoiExtension(m6700i(jSONObject, "biz_ext"));
        poiItem.setTypeCode(m6653a(jSONObject, "typecode"));
        poiItem.setShopID(m6653a(jSONObject, "shopid"));
        m6657a(poiItem, jSONObject);
        return poiItem;
    }

    /* JADX INFO: renamed from: f */
    public static PoiItemV2 m6691f(JSONObject jSONObject) throws JSONException {
        PoiItemV2 poiItemV2 = new PoiItemV2(m6653a(jSONObject, "id"), m6676c(jSONObject, "location"), m6653a(jSONObject, "name"), m6653a(jSONObject, "address"));
        poiItemV2.setTypeDes(m6653a(jSONObject, "type"));
        poiItemV2.setTypeCode(m6653a(jSONObject, "typecode"));
        poiItemV2.setProvinceName(m6653a(jSONObject, "pname"));
        poiItemV2.setCityName(m6653a(jSONObject, "cityname"));
        poiItemV2.setAdName(m6653a(jSONObject, "adname"));
        poiItemV2.setProvinceCode(m6653a(jSONObject, "pcode"));
        poiItemV2.setAdCode(m6653a(jSONObject, "adcode"));
        poiItemV2.setCityCode(m6653a(jSONObject, "citycode"));
        ArrayList arrayList = new ArrayList();
        if (jSONObject.has("children")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(m6709m(jSONObjectOptJSONObject));
                    }
                }
            }
            poiItemV2.setSubPois(arrayList);
        }
        poiItemV2.setBusiness(m6694g(jSONObject, "business"));
        poiItemV2.setIndoorData(m6692f(jSONObject, "indoor"));
        poiItemV2.setPoiNavi(m6697h(jSONObject, "navi"));
        m6658a(poiItemV2, jSONObject);
        return poiItemV2;
    }

    /* JADX INFO: renamed from: l */
    public static SubPoiItem m6707l(JSONObject jSONObject) throws JSONException {
        SubPoiItem subPoiItem = new SubPoiItem(m6653a(jSONObject, "id"), m6676c(jSONObject, "location"), m6653a(jSONObject, "name"), m6653a(jSONObject, "address"));
        subPoiItem.setSubName(m6653a(jSONObject, "sname"));
        subPoiItem.setSubTypeDes(m6653a(jSONObject, "subtype"));
        if (jSONObject.has("distance")) {
            String strM6653a = m6653a(jSONObject, "distance");
            if (!m6702i(strM6653a)) {
                try {
                    subPoiItem.setDistance((int) Float.parseFloat(strM6653a));
                } catch (NumberFormatException e) {
                    C4249j.m6618a(e, "JSONHelper", "parseSubPoiItem");
                } catch (Exception e2) {
                    C4249j.m6618a(e2, "JSONHelper", "parseSubPoiItem");
                }
            }
        }
        return subPoiItem;
    }

    /* JADX INFO: renamed from: m */
    public static SubPoiItemV2 m6709m(JSONObject jSONObject) throws JSONException {
        SubPoiItemV2 subPoiItemV2 = new SubPoiItemV2(m6653a(jSONObject, "id"), m6676c(jSONObject, "location"), m6653a(jSONObject, "name"), m6653a(jSONObject, "address"));
        subPoiItemV2.setSubTypeDes(m6653a(jSONObject, "subtype"));
        subPoiItemV2.setTypeCode(m6653a(jSONObject, "typecode"));
        return subPoiItemV2;
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList<BusStationItem> m6696g(JSONObject jSONObject) throws JSONException {
        ArrayList<BusStationItem> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("busstops");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(m6711n(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public static BusStationItem m6711n(JSONObject jSONObject) throws JSONException {
        BusStationItem busStationItemM6713o = m6713o(jSONObject);
        busStationItemM6713o.setAdCode(m6653a(jSONObject, "adcode"));
        busStationItemM6713o.setCityCode(m6653a(jSONObject, "citycode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buslines");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null) {
            busStationItemM6713o.setBusLineItems(arrayList);
            return busStationItemM6713o;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m6715p(jSONObjectOptJSONObject));
            }
        }
        busStationItemM6713o.setBusLineItems(arrayList);
        return busStationItemM6713o;
    }

    /* JADX INFO: renamed from: o */
    public static BusStationItem m6713o(JSONObject jSONObject) throws JSONException {
        BusStationItem busStationItem = new BusStationItem();
        busStationItem.setBusStationId(m6653a(jSONObject, "id"));
        busStationItem.setLatLonPoint(m6676c(jSONObject, "location"));
        busStationItem.setBusStationName(m6653a(jSONObject, "name"));
        return busStationItem;
    }

    /* JADX INFO: renamed from: p */
    public static BusLineItem m6715p(JSONObject jSONObject) throws JSONException {
        BusLineItem busLineItem = new BusLineItem();
        busLineItem.setBusLineId(m6653a(jSONObject, "id"));
        busLineItem.setBusLineType(m6653a(jSONObject, "type"));
        busLineItem.setBusLineName(m6653a(jSONObject, "name"));
        busLineItem.setDirectionsCoordinates(m6684d(jSONObject, "polyline"));
        busLineItem.setCityCode(m6653a(jSONObject, "citycode"));
        busLineItem.setOriginatingStation(m6653a(jSONObject, "start_stop"));
        busLineItem.setTerminalStation(m6653a(jSONObject, "end_stop"));
        return busLineItem;
    }

    /* JADX INFO: renamed from: h */
    public static ArrayList<BusLineItem> m6699h(JSONObject jSONObject) throws JSONException {
        ArrayList<BusLineItem> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buslines");
        if (jSONArrayOptJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m6717q(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static BusLineItem m6717q(JSONObject jSONObject) throws JSONException {
        BusLineItem busLineItemM6715p = m6715p(jSONObject);
        busLineItemM6715p.setFirstBusTime(C4249j.m6623d(m6653a(jSONObject, C4556f.f11233a)));
        busLineItemM6715p.setLastBusTime(C4249j.m6623d(m6653a(jSONObject, C4556f.f11234b)));
        busLineItemM6715p.setBusCompany(m6653a(jSONObject, "company"));
        busLineItemM6715p.setDistance(m6723t(m6653a(jSONObject, "distance")));
        busLineItemM6715p.setBasicPrice(m6723t(m6653a(jSONObject, "basic_price")));
        busLineItemM6715p.setTotalPrice(m6723t(m6653a(jSONObject, "total_price")));
        busLineItemM6715p.setBounds(m6684d(jSONObject, "bounds"));
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("busstops");
        if (jSONArrayOptJSONArray == null) {
            busLineItemM6715p.setBusStations(arrayList);
            return busLineItemM6715p;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m6713o(jSONObjectOptJSONObject));
            }
        }
        busLineItemM6715p.setBusStations(arrayList);
        return busLineItemM6715p;
    }

    /* JADX INFO: renamed from: r */
    public static DistrictItem m6719r(JSONObject jSONObject) throws JSONException {
        String strOptString;
        DistrictItem districtItem = new DistrictItem();
        districtItem.setCitycode(m6653a(jSONObject, "citycode"));
        districtItem.setAdcode(m6653a(jSONObject, "adcode"));
        districtItem.setName(m6653a(jSONObject, "name"));
        districtItem.setLevel(m6653a(jSONObject, DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL));
        districtItem.setCenter(m6676c(jSONObject, "center"));
        if (jSONObject.has("polyline") && (strOptString = jSONObject.optString("polyline")) != null && strOptString.length() > 0) {
            districtItem.setDistrictBoundary(strOptString.split(SymbolExpUtil.SYMBOL_VERTICALBAR));
        }
        m6666a(jSONObject.optJSONArray("districts"), new ArrayList(), districtItem);
        return districtItem;
    }

    /* JADX INFO: renamed from: a */
    public static void m6666a(JSONArray jSONArray, ArrayList<DistrictItem> arrayList, DistrictItem districtItem) throws JSONException {
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m6719r(jSONObjectOptJSONObject));
            }
        }
        if (districtItem != null) {
            districtItem.setSubDistrict(arrayList);
        }
    }

    /* JADX INFO: renamed from: i */
    public static ArrayList<GeocodeAddress> m6701i(JSONObject jSONObject) throws JSONException {
        ArrayList<GeocodeAddress> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("geocodes");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    GeocodeAddress geocodeAddress = new GeocodeAddress();
                    geocodeAddress.setFormatAddress(m6653a(jSONObjectOptJSONObject, "formatted_address"));
                    geocodeAddress.setProvince(m6653a(jSONObjectOptJSONObject, DistrictSearchQuery.KEYWORDS_PROVINCE));
                    geocodeAddress.setCity(m6653a(jSONObjectOptJSONObject, DistrictSearchQuery.KEYWORDS_CITY));
                    geocodeAddress.setDistrict(m6653a(jSONObjectOptJSONObject, DistrictSearchQuery.KEYWORDS_DISTRICT));
                    geocodeAddress.setTownship(m6653a(jSONObjectOptJSONObject, "township"));
                    geocodeAddress.setNeighborhood(m6653a(jSONObjectOptJSONObject.optJSONObject("neighborhood"), "name"));
                    geocodeAddress.setBuilding(m6653a(jSONObjectOptJSONObject.optJSONObject("building"), "name"));
                    geocodeAddress.setAdcode(m6653a(jSONObjectOptJSONObject, "adcode"));
                    geocodeAddress.setLatLonPoint(m6676c(jSONObjectOptJSONObject, "location"));
                    geocodeAddress.setLevel(m6653a(jSONObjectOptJSONObject, DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL));
                    geocodeAddress.setCountry(m6653a(jSONObjectOptJSONObject, DistrictSearchQuery.KEYWORDS_COUNTRY));
                    geocodeAddress.setPostcode(m6653a(jSONObjectOptJSONObject, "postcode"));
                    arrayList.add(geocodeAddress);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static ArrayList<Tip> m6704j(JSONObject jSONObject) throws JSONException {
        ArrayList<Tip> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tips");
        if (jSONArrayOptJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            Tip tip = new Tip();
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                tip.setName(m6653a(jSONObjectOptJSONObject, "name"));
                tip.setDistrict(m6653a(jSONObjectOptJSONObject, DistrictSearchQuery.KEYWORDS_DISTRICT));
                tip.setAdcode(m6653a(jSONObjectOptJSONObject, "adcode"));
                tip.setID(m6653a(jSONObjectOptJSONObject, "id"));
                tip.setAddress(m6653a(jSONObjectOptJSONObject, "address"));
                tip.setTypeCode(m6653a(jSONObjectOptJSONObject, "typecode"));
                String strM6653a = m6653a(jSONObjectOptJSONObject, "location");
                if (!TextUtils.isEmpty(strM6653a)) {
                    String[] strArrSplit = strM6653a.split(SymbolExpUtil.SYMBOL_COMMA);
                    if (strArrSplit.length == 2) {
                        tip.setPostion(new LatLonPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0])));
                    }
                }
                arrayList.add(tip);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m6665a(JSONArray jSONArray, RegeocodeAddress regeocodeAddress) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Crossroad crossroad = new Crossroad();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                crossroad.setId(m6653a(jSONObjectOptJSONObject, "id"));
                crossroad.setDirection(m6653a(jSONObjectOptJSONObject, "direction"));
                crossroad.setDistance(m6723t(m6653a(jSONObjectOptJSONObject, "distance")));
                crossroad.setCenterPoint(m6676c(jSONObjectOptJSONObject, "location"));
                crossroad.setFirstRoadId(m6653a(jSONObjectOptJSONObject, "first_id"));
                crossroad.setFirstRoadName(m6653a(jSONObjectOptJSONObject, "first_name"));
                crossroad.setSecondRoadId(m6653a(jSONObjectOptJSONObject, "second_id"));
                crossroad.setSecondRoadName(m6653a(jSONObjectOptJSONObject, "second_name"));
                arrayList.add(crossroad);
            }
        }
        regeocodeAddress.setCrossroads(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static void m6675b(JSONArray jSONArray, RegeocodeAddress regeocodeAddress) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            RegeocodeRoad regeocodeRoad = new RegeocodeRoad();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                regeocodeRoad.setId(m6653a(jSONObjectOptJSONObject, "id"));
                regeocodeRoad.setName(m6653a(jSONObjectOptJSONObject, "name"));
                regeocodeRoad.setLatLngPoint(m6676c(jSONObjectOptJSONObject, "location"));
                regeocodeRoad.setDirection(m6653a(jSONObjectOptJSONObject, "direction"));
                regeocodeRoad.setDistance(m6723t(m6653a(jSONObjectOptJSONObject, "distance")));
                arrayList.add(regeocodeRoad);
            }
        }
        regeocodeAddress.setRoads(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static void m6667a(JSONObject jSONObject, RegeocodeAddress regeocodeAddress) throws JSONException {
        regeocodeAddress.setCountry(m6653a(jSONObject, DistrictSearchQuery.KEYWORDS_COUNTRY));
        regeocodeAddress.setCountryCode(m6653a(jSONObject, "countrycode"));
        regeocodeAddress.setProvince(m6653a(jSONObject, DistrictSearchQuery.KEYWORDS_PROVINCE));
        regeocodeAddress.setCity(m6653a(jSONObject, DistrictSearchQuery.KEYWORDS_CITY));
        regeocodeAddress.setCityCode(m6653a(jSONObject, "citycode"));
        regeocodeAddress.setAdCode(m6653a(jSONObject, "adcode"));
        regeocodeAddress.setDistrict(m6653a(jSONObject, DistrictSearchQuery.KEYWORDS_DISTRICT));
        regeocodeAddress.setTownship(m6653a(jSONObject, "township"));
        regeocodeAddress.setNeighborhood(m6653a(jSONObject.optJSONObject("neighborhood"), "name"));
        regeocodeAddress.setBuilding(m6653a(jSONObject.optJSONObject("building"), "name"));
        StreetNumber streetNumber = new StreetNumber();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("streetNumber");
        streetNumber.setStreet(m6653a(jSONObjectOptJSONObject, "street"));
        streetNumber.setNumber(m6653a(jSONObjectOptJSONObject, "number"));
        streetNumber.setLatLonPoint(m6676c(jSONObjectOptJSONObject, "location"));
        streetNumber.setDirection(m6653a(jSONObjectOptJSONObject, "direction"));
        streetNumber.setDistance(m6723t(m6653a(jSONObjectOptJSONObject, "distance")));
        regeocodeAddress.setStreetNumber(streetNumber);
        regeocodeAddress.setBusinessAreas(m6722s(jSONObject));
        regeocodeAddress.setTowncode(m6653a(jSONObject, "towncode"));
        m6659a(regeocodeAddress);
    }

    /* JADX INFO: renamed from: a */
    public static void m6659a(RegeocodeAddress regeocodeAddress) {
        if ((regeocodeAddress.getCity() == null || regeocodeAddress.getCity().length() <= 0) && m6714o(regeocodeAddress.getCityCode())) {
            regeocodeAddress.setCity(regeocodeAddress.getProvince());
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m6714o(String str) {
        if (str != null && str.length() > 0) {
            for (String str2 : f8981a) {
                if (str.trim().equals(str2.trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static List<BusinessArea> m6722s(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("businessAreas");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                BusinessArea businessArea = new BusinessArea();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    businessArea.setCenterPoint(m6676c(jSONObjectOptJSONObject, "location"));
                    businessArea.setName(m6653a(jSONObjectOptJSONObject, "name"));
                    arrayList.add(businessArea);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static BusRouteResult m6652a(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            BusRouteResult busRouteResult = new BusRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            if (jSONObjectOptJSONObject == null) {
                return busRouteResult;
            }
            busRouteResult.setStartPos(m6676c(jSONObjectOptJSONObject, LiveConfigKey.ORIGIN));
            busRouteResult.setTargetPos(m6676c(jSONObjectOptJSONObject, "destination"));
            busRouteResult.setTaxiCost(m6723t(m6653a(jSONObjectOptJSONObject, "taxi_cost")));
            if (!jSONObjectOptJSONObject.has("transits") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("transits")) == null) {
                return busRouteResult;
            }
            busRouteResult.setPaths(m6656a(jSONArrayOptJSONArray));
            return busRouteResult;
        } catch (JSONException unused) {
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: b */
    public static BusRouteResultV2 m6669b(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            BusRouteResultV2 busRouteResultV2 = new BusRouteResultV2();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            if (jSONObjectOptJSONObject == null) {
                return busRouteResultV2;
            }
            busRouteResultV2.setStartPos(m6676c(jSONObjectOptJSONObject, LiveConfigKey.ORIGIN));
            busRouteResultV2.setTargetPos(m6676c(jSONObjectOptJSONObject, "destination"));
            busRouteResultV2.setDistance(m6723t(m6653a(jSONObjectOptJSONObject, "distance")));
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cost");
            if (jSONObjectOptJSONObject2 != null) {
                busRouteResultV2.setTaxiCost(m6723t(m6653a(jSONObjectOptJSONObject2, "taxi_fee")));
            }
            if (!jSONObjectOptJSONObject.has("transits") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("transits")) == null) {
                return busRouteResultV2;
            }
            busRouteResultV2.setPaths(m6671b(jSONArrayOptJSONArray));
            return busRouteResultV2;
        } catch (JSONException unused) {
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<BusPath> m6656a(JSONArray jSONArray) throws JSONException {
        BusStep busStepM6724t;
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            BusPath busPath = new BusPath();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                busPath.setCost(m6723t(m6653a(jSONObjectOptJSONObject, "cost")));
                busPath.setDuration(m6727v(m6653a(jSONObjectOptJSONObject, "duration")));
                busPath.setNightBus(m6730w(m6653a(jSONObjectOptJSONObject, "nightflag")));
                busPath.setWalkDistance(m6723t(m6653a(jSONObjectOptJSONObject, "walking_distance")));
                busPath.setDistance(m6723t(m6653a(jSONObjectOptJSONObject, "distance")));
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("segments");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    float distance = 0.0f;
                    float distance2 = 0.0f;
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject2 != null && (busStepM6724t = m6724t(jSONObjectOptJSONObject2)) != null) {
                            arrayList2.add(busStepM6724t);
                            if (busStepM6724t.getWalk() != null) {
                                distance2 += busStepM6724t.getWalk().getDistance();
                            }
                            if (busStepM6724t.getBusLines() != null && busStepM6724t.getBusLines().size() > 0) {
                                distance += busStepM6724t.getBusLines().get(0).getDistance();
                            }
                        }
                    }
                    busPath.setSteps(arrayList2);
                    busPath.setBusDistance(distance);
                    busPath.setWalkDistance(distance2);
                    arrayList.add(busPath);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static List<BusPathV2> m6671b(JSONArray jSONArray) throws JSONException {
        BusStepV2 busStepV2M6726u;
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            BusPathV2 busPathV2 = new BusPathV2();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cost");
                if (jSONObjectOptJSONObject2 != null) {
                    busPathV2.setDuration(m6727v(m6653a(jSONObjectOptJSONObject2, "duration")));
                    busPathV2.setCost(m6723t(m6653a(jSONObjectOptJSONObject2, "transit_fee")));
                }
                busPathV2.setDistance(m6723t(m6653a(jSONObjectOptJSONObject, "distance")));
                busPathV2.setNightBus(m6730w(m6653a(jSONObjectOptJSONObject, "nightflag")));
                busPathV2.setWalkDistance(m6723t(m6653a(jSONObjectOptJSONObject, "walking_distance")));
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("segments");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    float distance = 0.0f;
                    float distance2 = 0.0f;
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject3 != null && (busStepV2M6726u = m6726u(jSONObjectOptJSONObject3)) != null) {
                            arrayList2.add(busStepV2M6726u);
                            if (busStepV2M6726u.getWalk() != null) {
                                distance2 += busStepV2M6726u.getWalk().getDistance();
                            }
                            if (busStepV2M6726u.getBusLines() != null && busStepV2M6726u.getBusLines().size() > 0) {
                                distance += busStepV2M6726u.getBusLines().get(0).getDistance();
                            }
                        }
                    }
                    busPathV2.setSteps(arrayList2);
                    busPathV2.setBusDistance(distance);
                    busPathV2.setWalkDistance(distance2);
                    arrayList.add(busPathV2);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public static BusStep m6724t(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        BusStep busStep = new BusStep();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("walking");
        if (jSONObjectOptJSONObject != null) {
            busStep.setWalk(m6728v(jSONObjectOptJSONObject));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bus");
        if (jSONObjectOptJSONObject2 != null) {
            busStep.setBusLines(m6731x(jSONObjectOptJSONObject2));
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("entrance");
        if (jSONObjectOptJSONObject3 != null) {
            busStep.setEntrance(m6733z(jSONObjectOptJSONObject3));
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("exit");
        if (jSONObjectOptJSONObject4 != null) {
            busStep.setExit(m6733z(jSONObjectOptJSONObject4));
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("railway");
        if (jSONObjectOptJSONObject5 != null) {
            busStep.setRailway(m6638G(jSONObjectOptJSONObject5));
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("taxi");
        if (jSONObjectOptJSONObject6 != null) {
            busStep.setTaxi(m6644M(jSONObjectOptJSONObject6));
        }
        if ((busStep.getWalk() == null || busStep.getWalk().getSteps().size() == 0) && busStep.getBusLines().size() == 0 && busStep.getRailway() == null && busStep.getTaxi() == null) {
            return null;
        }
        return busStep;
    }

    /* JADX INFO: renamed from: u */
    public static BusStepV2 m6726u(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        BusStepV2 busStepV2 = new BusStepV2();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("walking");
        if (jSONObjectOptJSONObject != null) {
            busStepV2.setWalk(m6729w(jSONObjectOptJSONObject));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bus");
        if (jSONObjectOptJSONObject2 != null) {
            busStepV2.setBusLines(m6732y(jSONObjectOptJSONObject2));
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("entrance");
        if (jSONObjectOptJSONObject3 != null) {
            busStepV2.setEntrance(m6733z(jSONObjectOptJSONObject3));
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("exit");
        if (jSONObjectOptJSONObject4 != null) {
            busStepV2.setExit(m6733z(jSONObjectOptJSONObject4));
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("railway");
        if (jSONObjectOptJSONObject5 != null) {
            busStepV2.setRailway(m6638G(jSONObjectOptJSONObject5));
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("taxi");
        if (jSONObjectOptJSONObject6 != null) {
            busStepV2.setTaxi(m6645N(jSONObjectOptJSONObject6));
        }
        if ((busStepV2.getWalk() == null || busStepV2.getWalk().getSteps().size() == 0) && busStepV2.getBusLines().size() == 0 && busStepV2.getRailway() == null && busStepV2.getTaxi() == null) {
            return null;
        }
        return busStepV2;
    }

    /* JADX INFO: renamed from: v */
    public static RouteBusWalkItem m6728v(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null) {
            return null;
        }
        RouteBusWalkItem routeBusWalkItem = new RouteBusWalkItem();
        routeBusWalkItem.setOrigin(m6676c(jSONObject, LiveConfigKey.ORIGIN));
        routeBusWalkItem.setDestination(m6676c(jSONObject, "destination"));
        routeBusWalkItem.setDistance(m6723t(m6653a(jSONObject, "distance")));
        routeBusWalkItem.setDuration(m6727v(m6653a(jSONObject, "duration")));
        if (!jSONObject.has(MUSConstants.STEPS) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(MUSConstants.STEPS)) == null) {
            return routeBusWalkItem;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m6632A(jSONObjectOptJSONObject));
            }
        }
        routeBusWalkItem.setSteps(arrayList);
        m6662a(routeBusWalkItem, arrayList);
        return routeBusWalkItem;
    }

    /* JADX INFO: renamed from: w */
    public static RouteBusWalkItem m6729w(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null) {
            return null;
        }
        RouteBusWalkItem routeBusWalkItem = new RouteBusWalkItem();
        routeBusWalkItem.setOrigin(m6676c(jSONObject, LiveConfigKey.ORIGIN));
        routeBusWalkItem.setDestination(m6676c(jSONObject, "destination"));
        routeBusWalkItem.setDistance(m6723t(m6653a(jSONObject, "distance")));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cost");
        if (jSONObjectOptJSONObject != null) {
            routeBusWalkItem.setDuration(m6727v(m6653a(jSONObjectOptJSONObject, "duration")));
        }
        if (!jSONObject.has(MUSConstants.STEPS) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(MUSConstants.STEPS)) == null) {
            return routeBusWalkItem;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject2 != null) {
                arrayList.add(m6633B(jSONObjectOptJSONObject2));
            }
        }
        routeBusWalkItem.setSteps(arrayList);
        m6662a(routeBusWalkItem, arrayList);
        return routeBusWalkItem;
    }

    /* JADX INFO: renamed from: x */
    public static List<RouteBusLineItem> m6731x(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("buslines")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m6634C(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: y */
    public static List<RouteBusLineItem> m6732y(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("buslines")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m6635D(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    public static Doorway m6733z(JSONObject jSONObject) throws JSONException {
        Doorway doorway = new Doorway();
        doorway.setName(m6653a(jSONObject, "name"));
        doorway.setLatLonPoint(m6676c(jSONObject, "location"));
        return doorway;
    }

    /* JADX INFO: renamed from: A */
    public static WalkStep m6632A(JSONObject jSONObject) throws JSONException {
        WalkStep walkStep = new WalkStep();
        walkStep.setInstruction(m6653a(jSONObject, "instruction"));
        walkStep.setOrientation(m6653a(jSONObject, Constant.PROTOCOL_WEB_VIEW_ORIENTATION));
        walkStep.setRoad(m6653a(jSONObject, "road"));
        walkStep.setDistance(m6723t(m6653a(jSONObject, "distance")));
        walkStep.setDuration(m6723t(m6653a(jSONObject, "duration")));
        walkStep.setPolyline(m6684d(jSONObject, "polyline"));
        walkStep.setAction(m6653a(jSONObject, "action"));
        walkStep.setAssistantAction(m6653a(jSONObject, "assistant_action"));
        return walkStep;
    }

    /* JADX INFO: renamed from: B */
    public static WalkStep m6633B(JSONObject jSONObject) throws JSONException {
        WalkStep walkStep = new WalkStep();
        walkStep.setInstruction(m6653a(jSONObject, "instruction"));
        walkStep.setOrientation(m6653a(jSONObject, Constant.PROTOCOL_WEB_VIEW_ORIENTATION));
        walkStep.setRoad(m6653a(jSONObject, "road"));
        walkStep.setDistance(m6723t(m6653a(jSONObject, "distance")));
        walkStep.setDuration(m6723t(m6653a(jSONObject, "duration")));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("polyline");
        if (jSONObjectOptJSONObject != null) {
            walkStep.setPolyline(m6684d(jSONObjectOptJSONObject, "polyline"));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("navi");
        if (jSONObjectOptJSONObject2 != null) {
            walkStep.setAction(m6653a(jSONObjectOptJSONObject2, "action"));
            walkStep.setAssistantAction(m6653a(jSONObjectOptJSONObject2, "assistant_action"));
            walkStep.setRoadType(m6721s(m6653a(jSONObjectOptJSONObject2, "walk_type")));
        }
        return walkStep;
    }

    /* JADX INFO: renamed from: C */
    public static RouteBusLineItem m6634C(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        RouteBusLineItem routeBusLineItem = new RouteBusLineItem();
        routeBusLineItem.setDepartureBusStation(m6637F(jSONObject.optJSONObject("departure_stop")));
        routeBusLineItem.setArrivalBusStation(m6637F(jSONObject.optJSONObject("arrival_stop")));
        routeBusLineItem.setBusLineName(m6653a(jSONObject, "name"));
        routeBusLineItem.setBusLineId(m6653a(jSONObject, "id"));
        routeBusLineItem.setBusLineType(m6653a(jSONObject, "type"));
        routeBusLineItem.setDistance(m6723t(m6653a(jSONObject, "distance")));
        routeBusLineItem.setDuration(m6723t(m6653a(jSONObject, "duration")));
        routeBusLineItem.setPolyline(m6684d(jSONObject, "polyline"));
        routeBusLineItem.setFirstBusTime(C4249j.m6623d(m6653a(jSONObject, C4556f.f11233a)));
        routeBusLineItem.setLastBusTime(C4249j.m6623d(m6653a(jSONObject, C4556f.f11234b)));
        routeBusLineItem.setPassStationNum(m6721s(m6653a(jSONObject, "via_num")));
        routeBusLineItem.setPassStations(m6636E(jSONObject));
        return routeBusLineItem;
    }

    /* JADX INFO: renamed from: D */
    public static RouteBusLineItem m6635D(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        RouteBusLineItem routeBusLineItem = new RouteBusLineItem();
        routeBusLineItem.setDepartureBusStation(m6637F(jSONObject.optJSONObject("departure_stop")));
        routeBusLineItem.setArrivalBusStation(m6637F(jSONObject.optJSONObject("arrival_stop")));
        routeBusLineItem.setBusLineName(m6653a(jSONObject, "name"));
        routeBusLineItem.setBusLineId(m6653a(jSONObject, "id"));
        routeBusLineItem.setBusLineType(m6653a(jSONObject, "type"));
        routeBusLineItem.setDistance(m6723t(m6653a(jSONObject, "distance")));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cost");
        if (jSONObjectOptJSONObject != null) {
            routeBusLineItem.setDuration(m6723t(m6653a(jSONObjectOptJSONObject, "duration")));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("polyline");
        if (jSONObjectOptJSONObject2 != null) {
            routeBusLineItem.setPolyline(m6684d(jSONObjectOptJSONObject2, "polyline"));
        }
        routeBusLineItem.setFirstBusTime(C4249j.m6623d(m6653a(jSONObject, C4556f.f11233a)));
        routeBusLineItem.setLastBusTime(C4249j.m6623d(m6653a(jSONObject, C4556f.f11234b)));
        routeBusLineItem.setPassStationNum(m6721s(m6653a(jSONObject, "via_num")));
        routeBusLineItem.setPassStations(m6636E(jSONObject));
        return routeBusLineItem;
    }

    /* JADX INFO: renamed from: E */
    public static List<BusStationItem> m6636E(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("via_stops")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m6637F(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F */
    public static BusStationItem m6637F(JSONObject jSONObject) throws JSONException {
        BusStationItem busStationItem = new BusStationItem();
        busStationItem.setBusStationName(m6653a(jSONObject, "name"));
        busStationItem.setBusStationId(m6653a(jSONObject, "id"));
        busStationItem.setLatLonPoint(m6676c(jSONObject, "location"));
        return busStationItem;
    }

    /* JADX INFO: renamed from: G */
    public static RouteRailwayItem m6638G(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null || !jSONObject.has("id") || !jSONObject.has("name")) {
            return null;
        }
        RouteRailwayItem routeRailwayItem = new RouteRailwayItem();
        routeRailwayItem.setID(m6653a(jSONObject, "id"));
        routeRailwayItem.setName(m6653a(jSONObject, "name"));
        routeRailwayItem.setTime(m6653a(jSONObject, "time"));
        routeRailwayItem.setTrip(m6653a(jSONObject, "trip"));
        routeRailwayItem.setDistance(m6723t(m6653a(jSONObject, "distance")));
        routeRailwayItem.setType(m6653a(jSONObject, "type"));
        routeRailwayItem.setDeparturestop(m6639H(jSONObject.optJSONObject("departure_stop")));
        routeRailwayItem.setArrivalstop(m6639H(jSONObject.optJSONObject("arrival_stop")));
        routeRailwayItem.setViastops(m6640I(jSONObject));
        routeRailwayItem.setAlters(m6641J(jSONObject));
        routeRailwayItem.setSpaces(m6642K(jSONObject));
        return routeRailwayItem;
    }

    /* JADX INFO: renamed from: H */
    public static RailwayStationItem m6639H(JSONObject jSONObject) throws JSONException {
        RailwayStationItem railwayStationItem = new RailwayStationItem();
        railwayStationItem.setID(m6653a(jSONObject, "id"));
        railwayStationItem.setName(m6653a(jSONObject, "name"));
        railwayStationItem.setLocation(m6676c(jSONObject, "location"));
        railwayStationItem.setAdcode(m6653a(jSONObject, "adcode"));
        railwayStationItem.setTime(m6653a(jSONObject, "time"));
        railwayStationItem.setisStart(m6730w(m6653a(jSONObject, "start")));
        railwayStationItem.setisEnd(m6730w(m6653a(jSONObject, "end")));
        railwayStationItem.setWait(m6723t(m6653a(jSONObject, "wait")));
        return railwayStationItem;
    }

    /* JADX INFO: renamed from: I */
    public static List<RailwayStationItem> m6640I(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("via_stops")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m6639H(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J */
    public static List<Railway> m6641J(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("alters")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                Railway railway = new Railway();
                railway.setID(m6653a(jSONObjectOptJSONObject, "id"));
                railway.setName(m6653a(jSONObjectOptJSONObject, "name"));
                arrayList.add(railway);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    public static List<RailwaySpace> m6642K(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("spaces")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m6643L(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: L */
    public static RailwaySpace m6643L(JSONObject jSONObject) throws JSONException {
        return new RailwaySpace(m6653a(jSONObject, "code"), m6723t(m6653a(jSONObject, "cost")));
    }

    /* JADX INFO: renamed from: M */
    public static TaxiItem m6644M(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        TaxiItem taxiItem = new TaxiItem();
        taxiItem.setOrigin(m6676c(jSONObject, LiveConfigKey.ORIGIN));
        taxiItem.setDestination(m6676c(jSONObject, "destination"));
        taxiItem.setDistance(m6723t(m6653a(jSONObject, "distance")));
        taxiItem.setDuration(m6723t(m6653a(jSONObject, "duration")));
        taxiItem.setSname(m6653a(jSONObject, "sname"));
        taxiItem.setTname(m6653a(jSONObject, "tname"));
        return taxiItem;
    }

    /* JADX INFO: renamed from: N */
    public static TaxiItemV2 m6645N(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        TaxiItemV2 taxiItemV2 = new TaxiItemV2();
        taxiItemV2.setOrigin(m6676c(jSONObject, "startpoint"));
        taxiItemV2.setDestination(m6676c(jSONObject, ProtocolConst.KEY_ENDPOINT));
        taxiItemV2.setDistance(m6723t(m6653a(jSONObject, "distance")));
        taxiItemV2.setDuration(m6723t(m6653a(jSONObject, "drivetime")));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("polyline");
        if (jSONObjectOptJSONObject != null) {
            taxiItemV2.setPolyline(m6684d(jSONObjectOptJSONObject, "polyline"));
        }
        taxiItemV2.setSname(m6653a(jSONObject, "startname"));
        taxiItemV2.setTname(m6653a(jSONObject, "endname"));
        return taxiItemV2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x016c  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DriveRouteResult m6677c(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            DriveRouteResult driveRouteResult = new DriveRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            if (jSONObjectOptJSONObject == null) {
                return driveRouteResult;
            }
            driveRouteResult.setStartPos(m6676c(jSONObjectOptJSONObject, LiveConfigKey.ORIGIN));
            driveRouteResult.setTargetPos(m6676c(jSONObjectOptJSONObject, "destination"));
            driveRouteResult.setTaxiCost(m6723t(m6653a(jSONObjectOptJSONObject, "taxi_cost")));
            if (!jSONObjectOptJSONObject.has("paths") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) == null) {
                return driveRouteResult;
            }
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < jSONArrayOptJSONArray.length()) {
                DrivePath drivePath = new DrivePath();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    drivePath.setDistance(m6723t(m6653a(jSONObjectOptJSONObject2, "distance")));
                    drivePath.setDuration(m6727v(m6653a(jSONObjectOptJSONObject2, "duration")));
                    drivePath.setStrategy(m6653a(jSONObjectOptJSONObject2, "strategy"));
                    drivePath.setTolls(m6723t(m6653a(jSONObjectOptJSONObject2, "tolls")));
                    drivePath.setTollDistance(m6723t(m6653a(jSONObjectOptJSONObject2, "toll_distance")));
                    drivePath.setTotalTrafficlights(m6721s(m6653a(jSONObjectOptJSONObject2, "traffic_lights")));
                    drivePath.setRestriction(m6721s(m6653a(jSONObjectOptJSONObject2, "restriction")));
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(MUSConstants.STEPS);
                    if (jSONArrayOptJSONArray2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = 0;
                        while (i2 < jSONArrayOptJSONArray2.length()) {
                            DriveStep driveStep = new DriveStep();
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            if (jSONObjectOptJSONObject3 != null) {
                                jSONArray2 = jSONArrayOptJSONArray;
                                driveStep.setInstruction(m6653a(jSONObjectOptJSONObject3, "instruction"));
                                driveStep.setOrientation(m6653a(jSONObjectOptJSONObject3, Constant.PROTOCOL_WEB_VIEW_ORIENTATION));
                                driveStep.setRoad(m6653a(jSONObjectOptJSONObject3, "road"));
                                driveStep.setDistance(m6723t(m6653a(jSONObjectOptJSONObject3, "distance")));
                                driveStep.setTolls(m6723t(m6653a(jSONObjectOptJSONObject3, "tolls")));
                                driveStep.setTollDistance(m6723t(m6653a(jSONObjectOptJSONObject3, "toll_distance")));
                                driveStep.setTollRoad(m6653a(jSONObjectOptJSONObject3, "toll_road"));
                                driveStep.setDuration(m6723t(m6653a(jSONObjectOptJSONObject3, "duration")));
                                driveStep.setPolyline(m6684d(jSONObjectOptJSONObject3, "polyline"));
                                driveStep.setAction(m6653a(jSONObjectOptJSONObject3, "action"));
                                driveStep.setAssistantAction(m6653a(jSONObjectOptJSONObject3, "assistant_action"));
                                m6672b(driveStep, jSONObjectOptJSONObject3);
                                m6661a(driveStep, jSONObjectOptJSONObject3);
                                arrayList2.add(driveStep);
                            } else {
                                jSONArray2 = jSONArrayOptJSONArray;
                            }
                            i2++;
                            jSONArrayOptJSONArray = jSONArray2;
                        }
                        jSONArray = jSONArrayOptJSONArray;
                        drivePath.setSteps(arrayList2);
                        m6673b(drivePath, arrayList2);
                        arrayList.add(drivePath);
                    } else {
                        jSONArray = jSONArrayOptJSONArray;
                    }
                }
                i++;
                jSONArrayOptJSONArray = jSONArray;
            }
            driveRouteResult.setPaths(arrayList);
            return driveRouteResult;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseDriveRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        } catch (Throwable th) {
            C4249j.m6618a(th, "JSONHelper", "parseDriveRouteThrowable");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: d */
    public static DriveRouteResultV2 m6682d(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            DriveRouteResultV2 driveRouteResultV2 = new DriveRouteResultV2();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            if (jSONObjectOptJSONObject == null) {
                return driveRouteResultV2;
            }
            driveRouteResultV2.setStartPos(m6676c(jSONObjectOptJSONObject, LiveConfigKey.ORIGIN));
            driveRouteResultV2.setTargetPos(m6676c(jSONObjectOptJSONObject, "destination"));
            driveRouteResultV2.setTaxiCost(m6723t(m6653a(jSONObjectOptJSONObject, "taxi_cost")));
            if (!jSONObjectOptJSONObject.has("paths") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) == null) {
                return driveRouteResultV2;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                DrivePathV2 drivePathV2 = new DrivePathV2();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    drivePathV2.setDistance(m6723t(m6653a(jSONObjectOptJSONObject2, "distance")));
                    drivePathV2.setStrategy(m6653a(jSONObjectOptJSONObject2, "strategy"));
                    drivePathV2.setRestriction(m6721s(m6653a(jSONObjectOptJSONObject2, "restriction")));
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("cost");
                    if (jSONObjectOptJSONObject3 != null) {
                        Cost cost = new Cost();
                        m6660a(cost, jSONObjectOptJSONObject3);
                        drivePathV2.setCost(cost);
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("elec_consume_info");
                    if (jSONObjectOptJSONObject4 != null) {
                        drivePathV2.setElecConsumeInfo(m6646O(jSONObjectOptJSONObject4));
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("charge_station_info");
                    if (jSONArrayOptJSONArray2 != null) {
                        drivePathV2.setChargeStationInfo(m6679c(jSONArrayOptJSONArray2));
                    }
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray(MUSConstants.STEPS);
                    if (jSONArrayOptJSONArray3 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray3.length(); i2++) {
                            DriveStepV2 driveStepV2 = new DriveStepV2();
                            JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i2);
                            if (jSONObjectOptJSONObject5 != null) {
                                driveStepV2.setInstruction(m6653a(jSONObjectOptJSONObject5, "instruction"));
                                driveStepV2.setOrientation(m6653a(jSONObjectOptJSONObject5, Constant.PROTOCOL_WEB_VIEW_ORIENTATION));
                                driveStepV2.setStepDistance(m6721s(m6653a(jSONObjectOptJSONObject5, "step_distance")));
                                driveStepV2.setRoad(m6653a(jSONObjectOptJSONObject5, "road_name"));
                                driveStepV2.setPolyline(m6684d(jSONObjectOptJSONObject5, "polyline"));
                                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("cost");
                                if (jSONObjectOptJSONObject6 != null) {
                                    Cost cost2 = new Cost();
                                    m6660a(cost2, jSONObjectOptJSONObject6);
                                    driveStepV2.setCostDetail(cost2);
                                }
                                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject5.optJSONObject("navi");
                                if (jSONObjectOptJSONObject7 != null) {
                                    driveStepV2.setNavi(m6647P(jSONObjectOptJSONObject7));
                                }
                                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject5.optJSONArray("cities");
                                if (jSONArrayOptJSONArray4 != null) {
                                    driveStepV2.setRouteSearchCityList(m6690e(jSONArrayOptJSONArray4));
                                }
                                JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject5.optJSONArray("tmcs");
                                if (jSONArrayOptJSONArray5 != null) {
                                    driveStepV2.setTMCs(m6685d(jSONArrayOptJSONArray5));
                                }
                                arrayList2.add(driveStepV2);
                            }
                        }
                        drivePathV2.setSteps(arrayList2);
                        m6680c(drivePathV2, arrayList2);
                        arrayList.add(drivePathV2);
                    }
                }
            }
            driveRouteResultV2.setPaths(arrayList);
            return driveRouteResultV2;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseDriveRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        } catch (Throwable th) {
            C4249j.m6618a(th, "JSONHelper", "parseDriveRouteThrowable");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: O */
    public static ElecConsumeInfo m6646O(JSONObject jSONObject) throws AMapException {
        try {
            ElecConsumeInfo elecConsumeInfo = new ElecConsumeInfo();
            elecConsumeInfo.setRunOutPoint(m6676c(jSONObject, "runout_point"));
            elecConsumeInfo.setRunOutStepIndex(m6668b(jSONObject, "runout_step_index"));
            elecConsumeInfo.setConsumeEnergy(m6668b(jSONObject, "consume_energy"));
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("left_energy");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                }
            }
            elecConsumeInfo.setLeftEnergy(arrayList);
            return elecConsumeInfo;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseElecConsumeInfo");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: c */
    public static List<ChargeStationInfo> m6679c(JSONArray jSONArray) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                ChargeStationInfo chargeStationInfo = new ChargeStationInfo();
                chargeStationInfo.setName(m6653a(jSONObject, "name"));
                chargeStationInfo.setPoiId(m6653a(jSONObject, "poiid"));
                chargeStationInfo.setBrandName(m6653a(jSONObject, "brand_name"));
                chargeStationInfo.setShowPoint(m6676c(jSONObject, "show_point"));
                chargeStationInfo.setProjectivePoint(m6676c(jSONObject, "projective_point"));
                chargeStationInfo.setMaxPower(m6668b(jSONObject, "max_power"));
                chargeStationInfo.setChargePercent(m6668b(jSONObject, "charge_percent"));
                chargeStationInfo.setChargeTime(m6668b(jSONObject, "charge_time"));
                chargeStationInfo.setRemainingCapacity(m6668b(jSONObject, "remaining_capacity"));
                chargeStationInfo.setVoltage(m6668b(jSONObject, "voltage"));
                chargeStationInfo.setAmperage(m6668b(jSONObject, "amperage"));
                chargeStationInfo.setStepIndex(m6668b(jSONObject, "step_index"));
                arrayList.add(chargeStationInfo);
            }
            return arrayList;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseChargeStationInfo");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6660a(Cost cost, JSONObject jSONObject) throws AMapException {
        try {
            cost.setTolls(m6723t(m6653a(jSONObject, "tolls")));
            cost.setTollDistance(m6723t(m6653a(jSONObject, "toll_distance")));
            cost.setTollRoad(m6653a(jSONObject, "toll_road"));
            cost.setDuration(m6723t(m6653a(jSONObject, "duration")));
            cost.setTrafficLights(m6721s(m6653a(jSONObject, "traffic_lights")));
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseCostDetail");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: P */
    public static Navi m6647P(JSONObject jSONObject) throws AMapException {
        try {
            Navi navi = new Navi();
            navi.setAction(m6653a(jSONObject, "action"));
            navi.setAssistantAction(m6653a(jSONObject, "assistant_action"));
            return navi;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseNavi");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: d */
    public static List<TMC> m6685d(JSONArray jSONArray) throws AMapException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                TMC tmc = new TMC();
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    tmc.setDistance(m6721s(m6653a(jSONObjectOptJSONObject, "tmc_distance")));
                    tmc.setStatus(m6653a(jSONObjectOptJSONObject, "tmc_status"));
                    tmc.setPolyline(m6684d(jSONObjectOptJSONObject, "tmc_polyline"));
                    arrayList.add(tmc);
                }
            } catch (JSONException e) {
                C4249j.m6618a(e, "JSONHelper", "parseTMCsV5");
                throw new AMapException("协议解析错误 - ProtocolException");
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m6661a(DriveStep driveStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tmcs");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                TMC tmc = new TMC();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    tmc.setDistance(m6721s(m6653a(jSONObjectOptJSONObject, "distance")));
                    tmc.setStatus(m6653a(jSONObjectOptJSONObject, "status"));
                    tmc.setPolyline(m6684d(jSONObjectOptJSONObject, "polyline"));
                    arrayList.add(tmc);
                }
            }
            driveStep.setTMCs(arrayList);
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseTMCs");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<RouteSearchCity> m6690e(JSONArray jSONArray) throws AMapException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                RouteSearchCity routeSearchCity = new RouteSearchCity();
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    routeSearchCity.setSearchCityName(m6653a(jSONObjectOptJSONObject, "name"));
                    routeSearchCity.setSearchCitycode(m6653a(jSONObjectOptJSONObject, "citycode"));
                    routeSearchCity.setSearchCityhAdCode(m6653a(jSONObjectOptJSONObject, "adcode"));
                    m6663a(routeSearchCity, jSONObjectOptJSONObject);
                    arrayList.add(routeSearchCity);
                }
            } catch (JSONException e) {
                C4249j.m6618a(e, "JSONHelper", "parseCrossCity");
                throw new AMapException("协议解析错误 - ProtocolException");
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m6672b(DriveStep driveStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cities");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                RouteSearchCity routeSearchCity = new RouteSearchCity();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    routeSearchCity.setSearchCityName(m6653a(jSONObjectOptJSONObject, "name"));
                    routeSearchCity.setSearchCitycode(m6653a(jSONObjectOptJSONObject, "citycode"));
                    routeSearchCity.setSearchCityhAdCode(m6653a(jSONObjectOptJSONObject, "adcode"));
                    m6663a(routeSearchCity, jSONObjectOptJSONObject);
                    arrayList.add(routeSearchCity);
                }
            }
            driveStep.setRouteSearchCityList(arrayList);
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseCrossCity");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6663a(RouteSearchCity routeSearchCity, JSONObject jSONObject) throws AMapException {
        if (jSONObject.has("districts")) {
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("districts");
                if (jSONArrayOptJSONArray == null) {
                    routeSearchCity.setDistricts(arrayList);
                    return;
                }
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    District district = new District();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        district.setDistrictName(m6653a(jSONObjectOptJSONObject, "name"));
                        district.setDistrictAdcode(m6653a(jSONObjectOptJSONObject, "adcode"));
                        arrayList.add(district);
                    }
                }
                routeSearchCity.setDistricts(arrayList);
            } catch (JSONException e) {
                C4249j.m6618a(e, "JSONHelper", "parseCrossDistricts");
                throw new AMapException("协议解析错误 - ProtocolException");
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static WalkRouteResult m6689e(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            WalkRouteResult walkRouteResult = new WalkRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            walkRouteResult.setStartPos(m6676c(jSONObjectOptJSONObject, LiveConfigKey.ORIGIN));
            walkRouteResult.setTargetPos(m6676c(jSONObjectOptJSONObject, "destination"));
            if (!jSONObjectOptJSONObject.has("paths")) {
                return walkRouteResult;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths");
            if (jSONArrayOptJSONArray == null) {
                walkRouteResult.setPaths(arrayList);
                return walkRouteResult;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                WalkPath walkPath = new WalkPath();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    walkPath.setDistance(m6723t(m6653a(jSONObjectOptJSONObject2, "distance")));
                    walkPath.setDuration(m6727v(m6653a(jSONObjectOptJSONObject2, "duration")));
                    if (jSONObjectOptJSONObject2.has(MUSConstants.STEPS)) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(MUSConstants.STEPS);
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                WalkStep walkStep = new WalkStep();
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i2);
                                if (jSONObjectOptJSONObject3 != null) {
                                    walkStep.setInstruction(m6653a(jSONObjectOptJSONObject3, "instruction"));
                                    walkStep.setOrientation(m6653a(jSONObjectOptJSONObject3, Constant.PROTOCOL_WEB_VIEW_ORIENTATION));
                                    walkStep.setRoad(m6653a(jSONObjectOptJSONObject3, "road"));
                                    walkStep.setDistance(m6723t(m6653a(jSONObjectOptJSONObject3, "distance")));
                                    walkStep.setDuration(m6723t(m6653a(jSONObjectOptJSONObject3, "duration")));
                                    walkStep.setPolyline(m6684d(jSONObjectOptJSONObject3, "polyline"));
                                    walkStep.setAction(m6653a(jSONObjectOptJSONObject3, "action"));
                                    walkStep.setAssistantAction(m6653a(jSONObjectOptJSONObject3, "assistant_action"));
                                    arrayList2.add(walkStep);
                                }
                            }
                            walkPath.setSteps(arrayList2);
                            m6662a(walkPath, arrayList2);
                            arrayList.add(walkPath);
                        }
                    } else {
                        arrayList.add(walkPath);
                    }
                }
            }
            walkRouteResult.setPaths(arrayList);
            return walkRouteResult;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseWalkRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: f */
    public static WalkRouteResultV2 m6693f(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            WalkRouteResultV2 walkRouteResultV2 = new WalkRouteResultV2();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            walkRouteResultV2.setStartPos(m6676c(jSONObjectOptJSONObject, LiveConfigKey.ORIGIN));
            walkRouteResultV2.setTargetPos(m6676c(jSONObjectOptJSONObject, "destination"));
            if (!jSONObjectOptJSONObject.has("paths")) {
                return walkRouteResultV2;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths");
            if (jSONArrayOptJSONArray == null) {
                walkRouteResultV2.setPaths(arrayList);
                return walkRouteResultV2;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                WalkPath walkPath = new WalkPath();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    walkPath.setDistance(m6723t(m6653a(jSONObjectOptJSONObject2, "distance")));
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("cost");
                    if (jSONObjectOptJSONObject3 != null) {
                        walkPath.setDuration(m6727v(m6653a(jSONObjectOptJSONObject3, "duration")));
                    }
                    if (jSONObjectOptJSONObject2.has(MUSConstants.STEPS)) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(MUSConstants.STEPS);
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                WalkStep walkStep = new WalkStep();
                                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i2);
                                if (jSONObjectOptJSONObject4 != null) {
                                    walkStep.setInstruction(m6653a(jSONObjectOptJSONObject4, "instruction"));
                                    walkStep.setOrientation(m6653a(jSONObjectOptJSONObject4, Constant.PROTOCOL_WEB_VIEW_ORIENTATION));
                                    walkStep.setRoad(m6653a(jSONObjectOptJSONObject4, "road_name"));
                                    walkStep.setDistance(m6723t(m6653a(jSONObjectOptJSONObject4, "step_distance")));
                                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("cost");
                                    if (jSONObjectOptJSONObject5 != null) {
                                        walkStep.setDuration(m6723t(m6653a(jSONObjectOptJSONObject5, "duration")));
                                    }
                                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("navi");
                                    if (jSONObjectOptJSONObject6 != null) {
                                        walkStep.setAction(m6653a(jSONObjectOptJSONObject6, "action"));
                                        walkStep.setAssistantAction(m6653a(jSONObjectOptJSONObject6, "assistant_action"));
                                        walkStep.setRoadType(m6721s(m6653a(jSONObjectOptJSONObject6, "work_type")));
                                    }
                                    walkStep.setPolyline(m6684d(jSONObjectOptJSONObject4, "polyline"));
                                    arrayList2.add(walkStep);
                                }
                            }
                            walkPath.setSteps(arrayList2);
                            m6662a(walkPath, arrayList2);
                            arrayList.add(walkPath);
                        }
                    } else {
                        arrayList.add(walkPath);
                    }
                }
            }
            walkRouteResultV2.setPaths(arrayList);
            return walkRouteResultV2;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseWalkRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: g */
    public static LocalWeatherLive m6695g(String str) throws AMapException {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("lives")) {
                return null;
            }
            LocalWeatherLive localWeatherLive = new LocalWeatherLive();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("lives");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                return localWeatherLive;
            }
            localWeatherLive.setAdCode(m6653a(jSONObjectOptJSONObject, "adcode"));
            localWeatherLive.setProvince(m6653a(jSONObjectOptJSONObject, DistrictSearchQuery.KEYWORDS_PROVINCE));
            localWeatherLive.setCity(m6653a(jSONObjectOptJSONObject, DistrictSearchQuery.KEYWORDS_CITY));
            localWeatherLive.setWeather(m6653a(jSONObjectOptJSONObject, "weather"));
            localWeatherLive.setTemperature(m6653a(jSONObjectOptJSONObject, "temperature"));
            localWeatherLive.setWindDirection(m6653a(jSONObjectOptJSONObject, "winddirection"));
            localWeatherLive.setWindPower(m6653a(jSONObjectOptJSONObject, "windpower"));
            localWeatherLive.setHumidity(m6653a(jSONObjectOptJSONObject, "humidity"));
            localWeatherLive.setReportTime(m6653a(jSONObjectOptJSONObject, "reporttime"));
            return localWeatherLive;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "WeatherForecastResult");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: h */
    public static LocalWeatherForecast m6698h(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("forecasts")) {
                return null;
            }
            LocalWeatherForecast localWeatherForecast = new LocalWeatherForecast();
            JSONArray jSONArray = jSONObject.getJSONArray("forecasts");
            if (jSONArray != null && jSONArray.length() > 0) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
                if (jSONObjectOptJSONObject == null) {
                    return localWeatherForecast;
                }
                localWeatherForecast.setCity(m6653a(jSONObjectOptJSONObject, DistrictSearchQuery.KEYWORDS_CITY));
                localWeatherForecast.setAdCode(m6653a(jSONObjectOptJSONObject, "adcode"));
                localWeatherForecast.setProvince(m6653a(jSONObjectOptJSONObject, DistrictSearchQuery.KEYWORDS_PROVINCE));
                localWeatherForecast.setReportTime(m6653a(jSONObjectOptJSONObject, "reporttime"));
                if (!jSONObjectOptJSONObject.has("casts")) {
                    return localWeatherForecast;
                }
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("casts");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        LocalDayWeatherForecast localDayWeatherForecast = new LocalDayWeatherForecast();
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject2 != null) {
                            localDayWeatherForecast.setDate(m6653a(jSONObjectOptJSONObject2, MUSConstants.DATE));
                            localDayWeatherForecast.setWeek(m6653a(jSONObjectOptJSONObject2, "week"));
                            localDayWeatherForecast.setDayWeather(m6653a(jSONObjectOptJSONObject2, "dayweather"));
                            localDayWeatherForecast.setNightWeather(m6653a(jSONObjectOptJSONObject2, "nightweather"));
                            localDayWeatherForecast.setDayTemp(m6653a(jSONObjectOptJSONObject2, "daytemp"));
                            localDayWeatherForecast.setNightTemp(m6653a(jSONObjectOptJSONObject2, "nighttemp"));
                            localDayWeatherForecast.setDayWindDirection(m6653a(jSONObjectOptJSONObject2, "daywind"));
                            localDayWeatherForecast.setNightWindDirection(m6653a(jSONObjectOptJSONObject2, "nightwind"));
                            localDayWeatherForecast.setDayWindPower(m6653a(jSONObjectOptJSONObject2, "daypower"));
                            localDayWeatherForecast.setNightWindPower(m6653a(jSONObjectOptJSONObject2, "nightpower"));
                            arrayList.add(localDayWeatherForecast);
                        }
                    }
                    localWeatherForecast.setWeatherForecast(arrayList);
                    return localWeatherForecast;
                }
                localWeatherForecast.setWeatherForecast(arrayList);
            }
            return localWeatherForecast;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "WeatherForecastResult");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6653a(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject == null || !jSONObject.has(str) || jSONObject.optString(str).equals("[]")) {
            return "";
        }
        return jSONObject.optString(str).trim();
    }

    /* JADX INFO: renamed from: b */
    public static int m6668b(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject != null && jSONObject.has(str)) {
            return jSONObject.optInt(str);
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static LatLonPoint m6676c(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject != null && jSONObject.has(str)) {
            return m6718q(jSONObject.optString(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList<LatLonPoint> m6684d(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject.has(str)) {
            return m6716p(jSONObject.optString(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static ArrayList<LatLonPoint> m6716p(String str) {
        ArrayList<LatLonPoint> arrayList = new ArrayList<>();
        for (String str2 : str.split(";")) {
            arrayList.add(m6718q(str2));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static LatLonPoint m6718q(String str) {
        if (str == null || str.equals("") || str.equals("[]")) {
            return null;
        }
        String[] strArrSplit = str.split(",| ");
        if (strArrSplit.length != 2) {
            return null;
        }
        return new LatLonPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
    }

    /* JADX INFO: renamed from: r */
    public static boolean m6720r(String str) {
        return str == null || str.equals("") || str.equals("0");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m6702i(String str) {
        return str == null || str.equals("");
    }

    /* JADX INFO: renamed from: s */
    public static int m6721s(String str) {
        if (str == null || str.equals("") || str.equals("[]")) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            C4249j.m6618a(e, "JSONHelper", "str2int");
            return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    public static float m6723t(String str) {
        if (str == null || str.equals("") || str.equals("[]")) {
            return 0.0f;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            C4249j.m6618a(e, "JSONHelper", "str2float");
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: u */
    public static double m6725u(String str) {
        if (str == null || str.equals("") || str.equals("[]")) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            C4249j.m6618a(e, "JSONHelper", "str2float");
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: v */
    public static long m6727v(String str) {
        if (str == null || str.equals("") || str.equals("[]")) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            C4249j.m6618a(e, "JSONHelper", "str2long");
            return 0L;
        }
    }

    /* JADX INFO: renamed from: w */
    public static boolean m6730w(String str) {
        return (str == null || str.equals("") || str.equals("[]") || str.equals("0") || !str.equals("1")) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static IndoorData m6688e(JSONObject jSONObject, String str) throws JSONException {
        String strM6653a;
        int iM6721s;
        String strM6653a2;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.has(str) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null && jSONObjectOptJSONObject.has("cpid") && jSONObjectOptJSONObject.has(AtomString.ATOM_EXT_floor)) {
            strM6653a = m6653a(jSONObjectOptJSONObject, "cpid");
            iM6721s = m6721s(m6653a(jSONObjectOptJSONObject, AtomString.ATOM_EXT_floor));
            strM6653a2 = m6653a(jSONObjectOptJSONObject, "truefloor");
        } else {
            strM6653a = "";
            iM6721s = 0;
            strM6653a2 = "";
        }
        return new IndoorData(strM6653a, iM6721s, strM6653a2);
    }

    /* JADX INFO: renamed from: f */
    public static IndoorDataV2 m6692f(JSONObject jSONObject, String str) throws JSONException {
        String strM6653a;
        String strM6653a2;
        int iM6721s;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.has(str) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null) {
            z = m6721s(m6653a(jSONObjectOptJSONObject, "indoor_map")) == 1;
            strM6653a = m6653a(jSONObjectOptJSONObject, "cpid");
            iM6721s = m6721s(m6653a(jSONObjectOptJSONObject, AtomString.ATOM_EXT_floor));
            strM6653a2 = m6653a(jSONObjectOptJSONObject, "truefloor");
        } else {
            strM6653a = "";
            strM6653a2 = "";
            iM6721s = 0;
        }
        return new IndoorDataV2(z, strM6653a, iM6721s, strM6653a2);
    }

    /* JADX INFO: renamed from: g */
    public static Business m6694g(JSONObject jSONObject, String str) throws JSONException {
        String strM6653a;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.has(str) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null) {
            String strM6653a2 = m6653a(jSONObjectOptJSONObject, "business_area");
            String strM6653a3 = m6653a(jSONObjectOptJSONObject, "opentime_today");
            String strM6653a4 = m6653a(jSONObjectOptJSONObject, "opentime_week");
            String strM6653a5 = m6653a(jSONObjectOptJSONObject, MUSConstants.TEL);
            String strM6653a6 = m6653a(jSONObjectOptJSONObject, "tag");
            String strM6653a7 = m6653a(jSONObjectOptJSONObject, "rating");
            String strM6653a8 = m6653a(jSONObjectOptJSONObject, "cost");
            String strM6653a9 = m6653a(jSONObjectOptJSONObject, "parking_type");
            String strM6653a10 = m6653a(jSONObjectOptJSONObject, "alias");
            strM6653a = m6653a(jSONObjectOptJSONObject, "cpid");
            str9 = strM6653a9;
            str10 = strM6653a10;
            str7 = strM6653a7;
            str8 = strM6653a8;
            str5 = strM6653a5;
            str6 = strM6653a6;
            str3 = strM6653a3;
            str4 = strM6653a4;
            str2 = strM6653a2;
        } else {
            strM6653a = "";
            str2 = strM6653a;
            str3 = str2;
            str4 = str3;
            str5 = str4;
            str6 = str5;
            str7 = str6;
            str8 = str7;
            str9 = str8;
            str10 = str9;
        }
        Business business = new Business(str2, str3, str4, str5, str6, str7, str8, str9, str10);
        business.setCPID(strM6653a);
        return business;
    }

    /* JADX INFO: renamed from: h */
    public static PoiNavi m6697h(JSONObject jSONObject, String str) throws JSONException {
        String strM6653a;
        LatLonPoint latLonPointM6676c;
        String strM6653a2;
        LatLonPoint latLonPointM6676c2;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.has(str) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null) {
            strM6653a = m6653a(jSONObjectOptJSONObject, "navi_poiid");
            latLonPointM6676c = m6676c(jSONObjectOptJSONObject, "entr_location");
            latLonPointM6676c2 = m6676c(jSONObjectOptJSONObject, "exit_location");
            strM6653a2 = m6653a(jSONObjectOptJSONObject, "gridcode");
        } else {
            strM6653a = "";
            latLonPointM6676c = null;
            strM6653a2 = "";
            latLonPointM6676c2 = null;
        }
        return new PoiNavi(strM6653a, latLonPointM6676c, latLonPointM6676c2, strM6653a2);
    }

    /* JADX INFO: renamed from: c */
    public static void m6681c(JSONArray jSONArray, RegeocodeAddress regeocodeAddress) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            AoiItem aoiItem = new AoiItem();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                aoiItem.setId(m6653a(jSONObjectOptJSONObject, "id"));
                aoiItem.setName(m6653a(jSONObjectOptJSONObject, "name"));
                aoiItem.setAdcode(m6653a(jSONObjectOptJSONObject, "adcode"));
                aoiItem.setLocation(m6676c(jSONObjectOptJSONObject, "location"));
                aoiItem.setArea(Float.valueOf(m6723t(m6653a(jSONObjectOptJSONObject, "area"))));
                arrayList.add(aoiItem);
            }
        }
        regeocodeAddress.setAois(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static void m6657a(PoiItem poiItem, JSONObject jSONObject) throws JSONException {
        List<Photo> listM6648Q = m6648Q(jSONObject.optJSONObject("deep_info"));
        if (listM6648Q.size() == 0) {
            listM6648Q = m6648Q(jSONObject);
        }
        poiItem.setPhotos(listM6648Q);
    }

    /* JADX INFO: renamed from: a */
    public static void m6658a(PoiItemV2 poiItemV2, JSONObject jSONObject) throws JSONException {
        poiItemV2.setPhotos(m6648Q(jSONObject));
    }

    /* JADX INFO: renamed from: Q */
    public static List<Photo> m6648Q(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || !jSONObject.has("photos")) {
            return arrayList;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("photos");
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            Photo photo = new Photo();
            photo.setTitle(m6653a(jSONObjectOptJSONObject, "title"));
            photo.setUrl(m6653a(jSONObjectOptJSONObject, "url"));
            arrayList.add(photo);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static PoiItemExtension m6700i(JSONObject jSONObject, String str) throws JSONException {
        String strM6653a;
        String strM6653a2;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.has(str) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null) {
            strM6653a = m6653a(jSONObjectOptJSONObject, "open_time");
            strM6653a2 = m6653a(jSONObjectOptJSONObject, "rating");
        } else {
            strM6653a = "";
            strM6653a2 = "";
        }
        return new PoiItemExtension(strM6653a, strM6653a2);
    }

    /* JADX INFO: renamed from: k */
    public static ArrayList<RoutePOIItem> m6706k(JSONObject jSONObject) throws JSONException {
        ArrayList<RoutePOIItem> arrayList = new ArrayList<>();
        Object objOpt = jSONObject.opt("pois");
        if (objOpt instanceof JSONArray) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                return arrayList;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(m6649R(jSONObjectOptJSONObject));
                }
            }
        } else if (objOpt instanceof JSONObject) {
            arrayList.add(m6649R(((JSONObject) objOpt).optJSONObject("poi")));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: R */
    public static RoutePOIItem m6649R(JSONObject jSONObject) throws JSONException {
        RoutePOIItem routePOIItem = new RoutePOIItem();
        routePOIItem.setID(m6653a(jSONObject, "id"));
        routePOIItem.setTitle(m6653a(jSONObject, "name"));
        routePOIItem.setPoint(m6676c(jSONObject, "location"));
        routePOIItem.setDistance(m6723t(m6653a(jSONObject, "distance")));
        routePOIItem.setDuration(m6723t(m6653a(jSONObject, "duration")));
        routePOIItem.setCPID(m6653a(jSONObject, "cpid"));
        return routePOIItem;
    }

    /* JADX INFO: renamed from: j */
    public static RideRouteResult m6703j(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("data")) {
                return null;
            }
            RideRouteResult rideRouteResult = new RideRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            rideRouteResult.setStartPos(m6676c(jSONObjectOptJSONObject, LiveConfigKey.ORIGIN));
            rideRouteResult.setTargetPos(m6676c(jSONObjectOptJSONObject, "destination"));
            ArrayList arrayList = new ArrayList();
            Object objOpt = jSONObjectOptJSONObject.opt("paths");
            if (objOpt == null) {
                rideRouteResult.setPaths(arrayList);
                return rideRouteResult;
            }
            if (objOpt instanceof JSONArray) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths");
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    RidePath ridePathM6650S = m6650S(jSONArrayOptJSONArray.optJSONObject(i));
                    if (ridePathM6650S != null) {
                        arrayList.add(ridePathM6650S);
                    }
                }
            } else if (objOpt instanceof JSONObject) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("paths");
                if (!jSONObjectOptJSONObject2.has(FileProvider.ATTR_PATH)) {
                    rideRouteResult.setPaths(arrayList);
                    return rideRouteResult;
                }
                RidePath ridePathM6650S2 = m6650S(jSONObjectOptJSONObject2.optJSONObject(FileProvider.ATTR_PATH));
                if (ridePathM6650S2 != null) {
                    arrayList.add(ridePathM6650S2);
                }
            }
            rideRouteResult.setPaths(arrayList);
            return rideRouteResult;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseRideRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: k */
    public static RideRouteResultV2 m6705k(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            RideRouteResultV2 rideRouteResultV2 = new RideRouteResultV2();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            rideRouteResultV2.setStartPos(m6676c(jSONObjectOptJSONObject, LiveConfigKey.ORIGIN));
            rideRouteResultV2.setTargetPos(m6676c(jSONObjectOptJSONObject, "destination"));
            ArrayList arrayList = new ArrayList();
            Object objOpt = jSONObjectOptJSONObject.opt("paths");
            if (objOpt == null) {
                rideRouteResultV2.setPaths(arrayList);
                return rideRouteResultV2;
            }
            if (objOpt instanceof JSONArray) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths");
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    RidePath ridePathM6651T = m6651T(jSONArrayOptJSONArray.optJSONObject(i));
                    if (ridePathM6651T != null) {
                        arrayList.add(ridePathM6651T);
                    }
                }
            }
            rideRouteResultV2.setPaths(arrayList);
            return rideRouteResultV2;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseRideRouteV2");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: S */
    public static RidePath m6650S(JSONObject jSONObject) throws AMapException {
        RidePath ridePath = new RidePath();
        if (jSONObject == null) {
            return null;
        }
        try {
            ridePath.setDistance(m6723t(m6653a(jSONObject, "distance")));
            ridePath.setDuration(m6727v(m6653a(jSONObject, "duration")));
            if (jSONObject.has(MUSConstants.STEPS)) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MUSConstants.STEPS);
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray == null) {
                    return null;
                }
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    RideStep rideStep = new RideStep();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        rideStep.setInstruction(m6653a(jSONObjectOptJSONObject, "instruction"));
                        rideStep.setOrientation(m6653a(jSONObjectOptJSONObject, Constant.PROTOCOL_WEB_VIEW_ORIENTATION));
                        rideStep.setRoad(m6653a(jSONObjectOptJSONObject, "road"));
                        rideStep.setDistance(m6723t(m6653a(jSONObjectOptJSONObject, "distance")));
                        rideStep.setDuration(m6723t(m6653a(jSONObjectOptJSONObject, "duration")));
                        rideStep.setPolyline(m6684d(jSONObjectOptJSONObject, "polyline"));
                        rideStep.setAction(m6653a(jSONObjectOptJSONObject, "action"));
                        rideStep.setAssistantAction(m6653a(jSONObjectOptJSONObject, "assistant_action"));
                        arrayList.add(rideStep);
                    }
                }
                ridePath.setSteps(arrayList);
                m6686d(ridePath, arrayList);
            }
            return ridePath;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseRidePath");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: T */
    public static RidePath m6651T(JSONObject jSONObject) throws AMapException {
        RidePath ridePath = new RidePath();
        if (jSONObject == null) {
            return null;
        }
        try {
            ridePath.setDistance(m6723t(m6653a(jSONObject, "distance")));
            ridePath.setDuration(m6727v(m6653a(jSONObject, "duration")));
            if (jSONObject.has(MUSConstants.STEPS)) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MUSConstants.STEPS);
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray == null) {
                    return null;
                }
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    RideStep rideStep = new RideStep();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        rideStep.setInstruction(m6653a(jSONObjectOptJSONObject, "instruction"));
                        rideStep.setOrientation(m6653a(jSONObjectOptJSONObject, Constant.PROTOCOL_WEB_VIEW_ORIENTATION));
                        rideStep.setRoad(m6653a(jSONObjectOptJSONObject, "road_name"));
                        rideStep.setDistance(m6723t(m6653a(jSONObjectOptJSONObject, "step_distance")));
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cost");
                        if (jSONObjectOptJSONObject2 != null) {
                            rideStep.setDuration(m6723t(m6653a(jSONObjectOptJSONObject2, "duration")));
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("navi");
                        if (jSONObjectOptJSONObject3 != null) {
                            rideStep.setAction(m6653a(jSONObjectOptJSONObject3, "action"));
                            rideStep.setAssistantAction(m6653a(jSONObjectOptJSONObject3, "assistant_action"));
                            rideStep.setRoadType(m6721s(m6653a(jSONObjectOptJSONObject3, "work_type")));
                        }
                        rideStep.setPolyline(m6684d(jSONObjectOptJSONObject, "polyline"));
                        arrayList.add(rideStep);
                    }
                }
                ridePath.setSteps(arrayList);
                m6686d(ridePath, arrayList);
            }
            return ridePath;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseRidePathV2");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: l */
    public static DistanceResult m6708l(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("results")) {
                return null;
            }
            DistanceResult distanceResult = new DistanceResult();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results");
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                DistanceItem distanceItem = new DistanceItem();
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                distanceItem.setOriginId(m6721s(m6653a(jSONObject2, "origin_id")));
                distanceItem.setDestId(m6721s(m6653a(jSONObject2, "dest_id")));
                distanceItem.setDistance(m6723t(m6653a(jSONObject2, "distance")));
                distanceItem.setDuration(m6723t(m6653a(jSONObject2, "duration")));
                String strM6653a = m6653a(jSONObject2, ApiConstants.ApiField.INFO);
                if (!TextUtils.isEmpty(strM6653a)) {
                    distanceItem.setErrorInfo(strM6653a);
                    distanceItem.setErrorCode(m6721s(m6653a(jSONObject2, "code")));
                }
                arrayList.add(distanceItem);
            }
            distanceResult.setDistanceResults(arrayList);
            return distanceResult;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseRouteDistance");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: m */
    public static TruckRouteRestult m6710m(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("data")) {
                return null;
            }
            TruckRouteRestult truckRouteRestult = new TruckRouteRestult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data").optJSONObject("route");
            truckRouteRestult.setStartPos(m6676c(jSONObjectOptJSONObject, LiveConfigKey.ORIGIN));
            truckRouteRestult.setTargetPos(m6676c(jSONObjectOptJSONObject, "destination"));
            if (!jSONObjectOptJSONObject.has("paths") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) == null) {
                return truckRouteRestult;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                TruckPath truckPath = new TruckPath();
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                truckPath.setDistance(m6723t(m6653a(jSONObject2, "distance")));
                truckPath.setDuration(m6727v(m6653a(jSONObject2, "duration")));
                truckPath.setStrategy(m6653a(jSONObject2, "strategy"));
                truckPath.setTolls(m6723t(m6653a(jSONObject2, "tolls")));
                truckPath.setTollDistance(m6723t(m6653a(jSONObject2, "toll_distance")));
                truckPath.setTotalTrafficlights(m6721s(m6653a(jSONObject2, "traffic_lights")));
                truckPath.setRestriction(m6721s(m6653a(jSONObject2, "restriction")));
                JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(MUSConstants.STEPS);
                if (jSONArrayOptJSONArray2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        TruckStep truckStep = new TruckStep();
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                        if (jSONObjectOptJSONObject2 != null) {
                            truckStep.setInstruction(m6653a(jSONObjectOptJSONObject2, "instruction"));
                            truckStep.setOrientation(m6653a(jSONObjectOptJSONObject2, Constant.PROTOCOL_WEB_VIEW_ORIENTATION));
                            truckStep.setRoad(m6653a(jSONObjectOptJSONObject2, "road"));
                            truckStep.setDistance(m6723t(m6653a(jSONObjectOptJSONObject2, "distance")));
                            truckStep.setTolls(m6723t(m6653a(jSONObjectOptJSONObject2, "tolls")));
                            truckStep.setTollDistance(m6723t(m6653a(jSONObjectOptJSONObject2, "toll_distance")));
                            truckStep.setTollRoad(m6653a(jSONObjectOptJSONObject2, "toll_road"));
                            truckStep.setDuration(m6723t(m6653a(jSONObjectOptJSONObject2, "duration")));
                            truckStep.setPolyline(m6684d(jSONObjectOptJSONObject2, "polyline"));
                            truckStep.setAction(m6653a(jSONObjectOptJSONObject2, "action"));
                            truckStep.setAssistantAction(m6653a(jSONObjectOptJSONObject2, "assistant_action"));
                            m6664a(truckStep, jSONObjectOptJSONObject2);
                            m6674b(truckStep, jSONObjectOptJSONObject2);
                            arrayList2.add(truckStep);
                        }
                    }
                    truckPath.setSteps(arrayList2);
                    arrayList.add(truckPath);
                }
            }
            truckRouteRestult.setPaths(arrayList);
            return truckRouteRestult;
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseTruckRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6664a(TruckStep truckStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cities");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                RouteSearchCity routeSearchCity = new RouteSearchCity();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    routeSearchCity.setSearchCityName(m6653a(jSONObjectOptJSONObject, "name"));
                    routeSearchCity.setSearchCitycode(m6653a(jSONObjectOptJSONObject, "citycode"));
                    routeSearchCity.setSearchCityhAdCode(m6653a(jSONObjectOptJSONObject, "adcode"));
                    m6663a(routeSearchCity, jSONObjectOptJSONObject);
                    arrayList.add(routeSearchCity);
                }
            }
            truckStep.setRouteSearchCityList(arrayList);
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseCrossCity");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6674b(TruckStep truckStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tmcs");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                TMC tmc = new TMC();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    tmc.setDistance(m6721s(m6653a(jSONObjectOptJSONObject, "distance")));
                    tmc.setStatus(m6653a(jSONObjectOptJSONObject, "status"));
                    tmc.setPolyline(m6684d(jSONObjectOptJSONObject, "polyline"));
                    arrayList.add(tmc);
                }
            }
            truckStep.setTMCs(arrayList);
        } catch (JSONException e) {
            C4249j.m6618a(e, "JSONHelper", "parseTMCs");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0220  */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DriveRoutePlanResult m6712n(String str) throws AMapException {
        String str2;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        String str3;
        JSONArray jSONArray;
        String str4;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        String str5;
        JSONArray jSONArray4;
        JSONArray jSONArray5;
        String str6 = "协议解析错误 - ProtocolException";
        String str7 = "starttime";
        try {
            try {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("errcode")) {
                        jSONObject.optInt("errcode");
                        jSONObject.optString("errmsg");
                        jSONObject.optString("errdetail");
                    }
                    if (!jSONObject.has("data")) {
                        return null;
                    }
                    DriveRoutePlanResult driveRoutePlanResult = new DriveRoutePlanResult();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("paths") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) == null) {
                        return driveRoutePlanResult;
                    }
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (i < jSONArrayOptJSONArray.length()) {
                        DrivePlanPath drivePlanPath = new DrivePlanPath();
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject2 != null) {
                            drivePlanPath.setDistance(m6723t(m6653a(jSONObjectOptJSONObject2, "distance")));
                            drivePlanPath.setTrafficLights(m6721s(m6653a(jSONObjectOptJSONObject2, "traffic_lights")));
                            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray(MUSConstants.STEPS);
                            if (jSONArrayOptJSONArray3 != null) {
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = 0;
                                while (i2 < jSONArrayOptJSONArray3.length()) {
                                    DrivePlanStep drivePlanStep = new DrivePlanStep();
                                    JSONArray jSONArray6 = jSONArrayOptJSONArray;
                                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject3 != null) {
                                        jSONArray5 = jSONArrayOptJSONArray3;
                                        drivePlanStep.setAdCode(m6653a(jSONObjectOptJSONObject3, "adcode"));
                                        drivePlanStep.setRoad(m6653a(jSONObjectOptJSONObject3, "road"));
                                        drivePlanStep.setDistance(m6723t(m6653a(jSONObjectOptJSONObject3, "distance")));
                                        str2 = str6;
                                        try {
                                            drivePlanStep.setToll(m6721s(m6653a(jSONObjectOptJSONObject3, RouteSearch.DRIVING_EXCLUDE_TOLL)) == 1);
                                            drivePlanStep.setPolyline(m6684d(jSONObjectOptJSONObject3, "polyline"));
                                            arrayList2.add(drivePlanStep);
                                        } catch (JSONException e) {
                                            e = e;
                                            str6 = str2;
                                        } catch (Throwable th) {
                                            th = th;
                                            C4249j.m6618a(th, "JSONHelper", "parseDriveRouteThrowable");
                                            throw new AMapException(str2);
                                        }
                                    } else {
                                        str2 = str6;
                                        jSONArray5 = jSONArrayOptJSONArray3;
                                    }
                                    i2++;
                                    jSONArrayOptJSONArray = jSONArray6;
                                    jSONArrayOptJSONArray3 = jSONArray5;
                                    str6 = str2;
                                }
                                str5 = str6;
                                jSONArray4 = jSONArrayOptJSONArray;
                                drivePlanPath.setSteps(arrayList2);
                                arrayList.add(drivePlanPath);
                            } else {
                                str5 = str6;
                                jSONArray4 = jSONArrayOptJSONArray;
                            }
                        }
                        i++;
                        jSONArrayOptJSONArray = jSONArray4;
                        str6 = str5;
                    }
                    str2 = str6;
                    driveRoutePlanResult.setPaths(arrayList);
                    if (!jSONObjectOptJSONObject.has("time_infos") || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("time_infos")) == null) {
                        return driveRoutePlanResult;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int i3 = 0;
                    while (i3 < jSONArrayOptJSONArray2.length()) {
                        TimeInfo timeInfo = new TimeInfo();
                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i3);
                        if (jSONObjectOptJSONObject4 == null) {
                            str3 = str7;
                            jSONArray = jSONArrayOptJSONArray2;
                        } else {
                            if (!jSONObjectOptJSONObject4.has(str7)) {
                                return driveRoutePlanResult;
                            }
                            timeInfo.setStartTime(m6727v(m6653a(jSONObjectOptJSONObject4, str7)));
                            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject4.optJSONArray("elements");
                            if (jSONArrayOptJSONArray4 != null) {
                                ArrayList arrayList4 = new ArrayList();
                                int i4 = 0;
                                while (i4 < jSONArrayOptJSONArray4.length()) {
                                    TimeInfosElement timeInfosElement = new TimeInfosElement();
                                    JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray4.optJSONObject(i4);
                                    if (jSONObjectOptJSONObject5 != null) {
                                        timeInfosElement.setPathindex(m6721s(m6653a(jSONObjectOptJSONObject5, "pathindex")));
                                        timeInfosElement.setDuration(m6723t(m6653a(jSONObjectOptJSONObject5, "duration")));
                                        timeInfosElement.setTolls(m6723t(m6653a(jSONObjectOptJSONObject5, "tolls")));
                                        int iM6721s = m6721s(m6653a(jSONObjectOptJSONObject5, "restriction"));
                                        timeInfosElement.setRestriction((iM6721s == 2 || iM6721s == -1) ? 0 : 1);
                                        JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject5.optJSONArray("tmcs");
                                        if (jSONArrayOptJSONArray5 != null) {
                                            ArrayList arrayList5 = new ArrayList();
                                            str4 = str7;
                                            int i5 = 0;
                                            while (i5 < jSONArrayOptJSONArray5.length()) {
                                                TMC tmc = new TMC();
                                                JSONArray jSONArray7 = jSONArrayOptJSONArray2;
                                                JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray5.optJSONObject(i5);
                                                if (jSONObjectOptJSONObject6 != null) {
                                                    jSONArray3 = jSONArrayOptJSONArray5;
                                                    tmc.setStatus(m6653a(jSONObjectOptJSONObject6, "status"));
                                                    tmc.setDistance(m6721s(m6653a(jSONObjectOptJSONObject6, "distance")));
                                                    tmc.setPolyline(m6684d(jSONObjectOptJSONObject6, "polyline"));
                                                    arrayList5.add(tmc);
                                                } else {
                                                    jSONArray3 = jSONArrayOptJSONArray5;
                                                }
                                                i5++;
                                                jSONArrayOptJSONArray2 = jSONArray7;
                                                jSONArrayOptJSONArray5 = jSONArray3;
                                            }
                                            jSONArray2 = jSONArrayOptJSONArray2;
                                            timeInfosElement.setTMCs(arrayList5);
                                            arrayList4.add(timeInfosElement);
                                        } else {
                                            str4 = str7;
                                            jSONArray2 = jSONArrayOptJSONArray2;
                                        }
                                    }
                                    i4++;
                                    str7 = str4;
                                    jSONArrayOptJSONArray2 = jSONArray2;
                                }
                                str3 = str7;
                                jSONArray = jSONArrayOptJSONArray2;
                                timeInfo.setElements(arrayList4);
                                arrayList3.add(timeInfo);
                            }
                        }
                        i3++;
                        str7 = str3;
                        jSONArrayOptJSONArray2 = jSONArray;
                    }
                    driveRoutePlanResult.setTimeInfos(arrayList3);
                    return driveRoutePlanResult;
                } catch (JSONException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
                str2 = str6;
            }
        } catch (JSONException e3) {
            e = e3;
        }
        C4249j.m6618a(e, "JSONHelper", "parseDriveRoute");
        throw new AMapException(str6);
    }

    /* JADX INFO: renamed from: a */
    public static void m6662a(Path path, List<WalkStep> list) {
        List<LatLonPoint> polyline = path.getPolyline();
        if (polyline == null) {
            polyline = new ArrayList<>();
        }
        for (WalkStep walkStep : list) {
            if (walkStep != null && walkStep.getPolyline() != null) {
                polyline.addAll(walkStep.getPolyline());
            }
        }
        path.setPolyline(polyline);
    }

    /* JADX INFO: renamed from: b */
    public static void m6673b(Path path, List<DriveStep> list) {
        List<LatLonPoint> polyline = path.getPolyline();
        if (polyline == null) {
            polyline = new ArrayList<>();
        }
        for (DriveStep driveStep : list) {
            if (driveStep != null && driveStep.getPolyline() != null) {
                polyline.addAll(driveStep.getPolyline());
            }
        }
        path.setPolyline(polyline);
    }

    /* JADX INFO: renamed from: c */
    public static void m6680c(Path path, List<DriveStepV2> list) {
        List<LatLonPoint> polyline = path.getPolyline();
        if (polyline == null) {
            polyline = new ArrayList<>();
        }
        for (DriveStepV2 driveStepV2 : list) {
            if (driveStepV2 != null && driveStepV2.getPolyline() != null) {
                polyline.addAll(driveStepV2.getPolyline());
            }
        }
        path.setPolyline(polyline);
    }

    /* JADX INFO: renamed from: d */
    public static void m6686d(Path path, List<RideStep> list) {
        List<LatLonPoint> polyline = path.getPolyline();
        if (polyline == null) {
            polyline = new ArrayList<>();
        }
        for (RideStep rideStep : list) {
            if (rideStep != null && rideStep.getPolyline() != null) {
                polyline.addAll(rideStep.getPolyline());
            }
        }
        path.setPolyline(polyline);
    }
}
