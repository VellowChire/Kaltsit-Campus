package com.amap.api.col.p094s;

import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.dinamicx.DXError;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.j */
/* JADX INFO: compiled from: CoreUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4249j {
    /* JADX INFO: renamed from: a */
    public static boolean m6619a(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* JADX INFO: renamed from: b */
    public static void m6621b(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                m6617a(jSONObject.getInt("errcode"), jSONObject.getString("errmsg"));
                return;
            }
            if (jSONObject.has("status")) {
                String string = jSONObject.getString("status");
                if (string.equals("1")) {
                    return;
                }
                if (string.equals("0") && !jSONObject.has("infocode")) {
                    throw new AMapException(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
                }
                int i = jSONObject.getInt("infocode");
                if (string.equals("0")) {
                    m6617a(i, jSONObject.getString(ApiConstants.ApiField.INFO));
                }
            }
        } catch (JSONException e) {
            m6618a(e, "CoreUtil", "paseAuthFailurJson");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m6622c(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                m6617a(jSONObject.getInt("errcode"), jSONObject.getString("errmsg"));
                return;
            }
            if (jSONObject.has("status")) {
                if (jSONObject.optInt("status") == 0) {
                    if (!jSONObject.has("infocode")) {
                        throw new AMapException(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
                    }
                    m6617a(jSONObject.getInt("infocode"), jSONObject.getString(ApiConstants.ApiField.INFO));
                }
                int iOptInt = jSONObject.optInt("code");
                if (iOptInt == 0) {
                    return;
                }
                String strOptString = jSONObject.optString("message");
                throw new AMapException(strOptString, 2, strOptString, Integer.parseInt("1".concat(String.valueOf(iOptInt))));
            }
        } catch (JSONException e) {
            m6618a(e, "CoreUtil", "paseAuthFailurJson");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6617a(int i, String str) throws JSONException, AMapException {
        if (i != 0) {
            if (i == 22000) {
                throw new AMapException(AMapException.AMAP_SERVICE_TABLEID_NOT_EXIST, 2, str);
            }
            if (i == 32200) {
                throw new AMapException(AMapException.AMAP_NEARBY_INVALID_USERID, 2, str);
            }
            if (i != 32201) {
                switch (i) {
                    case 10000:
                        return;
                    case 10001:
                        throw new AMapException(AMapException.AMAP_INVALID_USER_KEY, 2, str);
                    case 10002:
                        throw new AMapException(AMapException.AMAP_SERVICE_NOT_AVAILBALE, 2, str);
                    case 10003:
                        throw new AMapException(AMapException.AMAP_DAILY_QUERY_OVER_LIMIT, 2, str);
                    case 10004:
                        throw new AMapException(AMapException.AMAP_ACCESS_TOO_FREQUENT, 2, str);
                    case 10005:
                        throw new AMapException(AMapException.AMAP_INVALID_USER_IP, 2, str);
                    case 10006:
                        throw new AMapException(AMapException.AMAP_INVALID_USER_DOMAIN, 2, str);
                    case 10007:
                        throw new AMapException("用户签名未通过", 2, str);
                    case 10008:
                        throw new AMapException(AMapException.AMAP_INVALID_USER_SCODE, 2, str);
                    case AKAbilityErrorCode.ABILITY_ERROR_CODE_ENGINE_STORAGE_SET_ERROR /* 10009 */:
                        throw new AMapException(AMapException.AMAP_USERKEY_PLAT_NOMATCH, 2, str);
                    case 10010:
                        throw new AMapException(AMapException.AMAP_IP_QUERY_OVER_LIMIT, 2, str);
                    case 10011:
                        throw new AMapException(AMapException.AMAP_NOT_SUPPORT_HTTPS, 2, str);
                    case 10012:
                        throw new AMapException(AMapException.AMAP_INSUFFICIENT_PRIVILEGES, 2, str);
                    case 10013:
                        throw new AMapException(AMapException.AMAP_USER_KEY_RECYCLED, 2, str);
                    default:
                        switch (i) {
                            case 20000:
                                throw new AMapException(AMapException.AMAP_SERVICE_INVALID_PARAMS, 2, str);
                            case 20001:
                                throw new AMapException(AMapException.AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 2, str);
                            case 20002:
                                throw new AMapException(AMapException.AMAP_SERVICE_ILLEGAL_REQUEST, 2, str);
                            case 20003:
                                throw new AMapException(AMapException.AMAP_SERVICE_UNKNOWN_ERROR, 2, str);
                            default:
                                switch (i) {
                                    case 20800:
                                        throw new AMapException(AMapException.AMAP_ROUTE_OUT_OF_SERVICE, 2, str);
                                    case 20801:
                                        throw new AMapException(AMapException.AMAP_ROUTE_NO_ROADS_NEARBY, 2, str);
                                    case 20802:
                                        throw new AMapException(AMapException.AMAP_ROUTE_FAIL, 2, str);
                                    case 20803:
                                        throw new AMapException(AMapException.AMAP_OVER_DIRECTION_RANGE, 2, str);
                                    default:
                                        switch (i) {
                                            case 30000:
                                                throw new AMapException(AMapException.AMAP_ENGINE_RESPONSE_ERROR, 2, str);
                                            case DXError.DXError_EngineInitEnvException /* 30001 */:
                                                throw new AMapException(AMapException.AMAP_ENGINE_RESPONSE_DATA_ERROR, 2, str);
                                            case 30002:
                                                throw new AMapException(AMapException.AMAP_ENGINE_CONNECT_TIMEOUT, 2, str);
                                            case DXError.DXError_EngineSizeException /* 30003 */:
                                                throw new AMapException(AMapException.AMAP_ENGINE_RETURN_TIMEOUT, 2, str);
                                            default:
                                                switch (i) {
                                                    case LogType.UNEXP_KNOWN_REASON /* 32000 */:
                                                        throw new AMapException(AMapException.AMAP_ENGINE_TABLEID_NOT_EXIST, 2, str);
                                                    case 32001:
                                                        throw new AMapException(AMapException.AMAP_ID_NOT_EXIST, 2, str);
                                                    case 32002:
                                                        throw new AMapException(AMapException.AMAP_SERVICE_MAINTENANCE, 2, str);
                                                    default:
                                                        if (!TextUtils.isEmpty(str) && i > 0) {
                                                            throw new AMapException(str, 2, str, i);
                                                        }
                                                        throw new AMapException(str, 2, str);
                                                }
                                        }
                                }
                        }
                }
            }
            throw new AMapException(AMapException.AMAP_NEARBY_KEY_NOT_BIND, 2, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static double m6610a(double d) {
        return Double.parseDouble(new DecimalFormat("0.000000", new DecimalFormatSymbols(Locale.US)).format(d));
    }

    /* JADX INFO: renamed from: a */
    public static String m6613a(LatLonPoint latLonPoint) {
        if (latLonPoint == null) {
            return "";
        }
        return m6610a(latLonPoint.getLongitude()) + SymbolExpUtil.SYMBOL_COMMA + m6610a(latLonPoint.getLatitude());
    }

    /* JADX INFO: renamed from: d */
    public static Date m6623d(String str) {
        if (str == null || str.trim().equals("")) {
            return null;
        }
        try {
            return new SimpleDateFormat("HHmm").parse(str);
        } catch (ParseException e) {
            m6618a(e, "CoreUtil", "parseString2Time");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6614a(Date date) {
        return date != null ? new SimpleDateFormat("HH:mm").format(date) : "";
    }

    /* JADX INFO: renamed from: e */
    public static Date m6624e(String str) {
        if (str == null || str.trim().equals("")) {
            return null;
        }
        try {
            return new SimpleDateFormat("HH:mm").parse(str);
        } catch (ParseException e) {
            m6618a(e, "CoreUtil", "parseTime");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6615a(List<LatLonPoint> list) {
        return m6616a(list, ";");
    }

    /* JADX INFO: renamed from: a */
    public static String m6616a(List<LatLonPoint> list, String str) {
        if (list == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < list.size(); i++) {
            LatLonPoint latLonPoint = list.get(i);
            if (latLonPoint != null) {
                double dM6610a = m6610a(latLonPoint.getLongitude());
                double dM6610a2 = m6610a(latLonPoint.getLatitude());
                stringBuffer.append(dM6610a);
                stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer.append(dM6610a2);
                stringBuffer.append(str);
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m6618a(Throwable th, String str, String str2) {
        try {
            C4198da c4198daM6320c = C4198da.m6320c();
            if (c4198daM6320c != null) {
                c4198daM6320c.m6322b(th, str, str2);
            }
            th.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static float m6611a(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        if (latLonPoint != null && latLonPoint2 != null) {
            try {
                double longitude = latLonPoint.getLongitude();
                double d = longitude * 0.01745329251994329d;
                double latitude = latLonPoint.getLatitude() * 0.01745329251994329d;
                double longitude2 = latLonPoint2.getLongitude() * 0.01745329251994329d;
                double latitude2 = latLonPoint2.getLatitude() * 0.01745329251994329d;
                double dSin = Math.sin(d);
                double dSin2 = Math.sin(latitude);
                double dCos = Math.cos(d);
                double dCos2 = Math.cos(latitude);
                double dSin3 = Math.sin(longitude2);
                double dSin4 = Math.sin(latitude2);
                double dCos3 = Math.cos(longitude2);
                double dCos4 = Math.cos(latitude2);
                double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
                double d2 = dCos3 * dCos4;
                double d3 = dCos4 * dSin3;
                double d4 = dArr[0];
                double d5 = (d4 - d2) * (d4 - d2);
                double d6 = dArr[1];
                double d7 = dArr[2];
                return (float) (Math.asin(Math.sqrt((d5 + ((d6 - d3) * (d6 - d3))) + ((d7 - dSin4) * (d7 - dSin4))) / 2.0d) * 1.27420015798544E7d);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: b */
    public static double m6620b(List<LatLonPoint> list) {
        double latitude = 0.0d;
        if (list == null || list.size() < 3) {
            return 0.0d;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            LatLonPoint latLonPoint = list.get(i);
            i++;
            LatLonPoint latLonPoint2 = list.get(i % size);
            double longitude = latLonPoint.getLongitude() * 111319.49079327357d * Math.cos(latLonPoint.getLatitude() * 0.017453292519943295d);
            double latitude2 = latLonPoint.getLatitude() * 111319.49079327357d;
            latitude += (longitude * (latLonPoint2.getLatitude() * 111319.49079327357d)) - (((latLonPoint2.getLongitude() * 111319.49079327357d) * Math.cos(latLonPoint2.getLatitude() * 0.017453292519943295d)) * latitude2);
        }
        return Math.abs(latitude / 2.0d);
    }

    /* JADX INFO: renamed from: a */
    public static String m6612a(int i) {
        StringBuilder sb = new StringBuilder();
        if ((i & 1) != 0) {
            sb.append("cost,");
        }
        if ((i & 2) != 0) {
            sb.append("tmcs,");
        }
        if ((i & 4) != 0) {
            sb.append("navi,");
        }
        if ((i & 8) != 0) {
            sb.append("cities,");
        }
        if ((i & 16) != 0) {
            sb.append("polyline,");
        }
        if ((i & 32) != 0) {
            sb.append("elec_consume_info,");
        }
        if ((i & 64) != 0) {
            sb.append("charge_station_info,");
        }
        sb.replace(sb.length() - 1, sb.length(), "");
        return sb.toString();
    }
}
