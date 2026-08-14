package com.amap.api.col.p0933l;

import com.ali.user.mobile.rpc.ApiConstants;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.model.LatLng;
import com.amap.api.services.core.AMapException;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.dinamicx.DXError;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.fa */
/* JADX INFO: compiled from: CoreUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3939fa {

    /* JADX INFO: renamed from: a */
    public static String[] f6623a = {"com.amap.api.trace", "com.amap.api.trace.core"};

    /* JADX INFO: renamed from: a */
    public static void m4235a(String str) throws C3935ex {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                m4234a(jSONObject.getInt("errcode"), jSONObject.getString("errmsg"));
                return;
            }
            if (jSONObject.has("status") && jSONObject.has("infocode")) {
                String string = jSONObject.getString("status");
                int i = jSONObject.getInt("infocode");
                if ("1".equals(string)) {
                    return;
                }
                String string2 = jSONObject.getString(ApiConstants.ApiField.INFO);
                if ("0".equals(string)) {
                    m4234a(i, string2);
                }
            }
        } catch (JSONException unused) {
            throw new C3935ex("协议解析错误 - ProtocolException");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4234a(int i, String str) throws C3935ex {
        if (i != 0) {
            switch (i) {
                case 10000:
                    return;
                case 10001:
                    throw new C3935ex(AMapException.AMAP_INVALID_USER_KEY);
                case 10002:
                    throw new C3935ex(AMapException.AMAP_SERVICE_NOT_AVAILBALE);
                case 10003:
                    throw new C3935ex(AMapException.AMAP_DAILY_QUERY_OVER_LIMIT);
                case 10004:
                    throw new C3935ex(AMapException.AMAP_ACCESS_TOO_FREQUENT);
                case 10005:
                    throw new C3935ex(AMapException.AMAP_INVALID_USER_IP);
                case 10006:
                    throw new C3935ex(AMapException.AMAP_INVALID_USER_DOMAIN);
                case 10007:
                    throw new C3935ex("用户签名未通过");
                case 10008:
                    throw new C3935ex(AMapException.AMAP_INVALID_USER_SCODE);
                case AKAbilityErrorCode.ABILITY_ERROR_CODE_ENGINE_STORAGE_SET_ERROR /* 10009 */:
                    throw new C3935ex(AMapException.AMAP_USERKEY_PLAT_NOMATCH);
                case 10010:
                    throw new C3935ex(AMapException.AMAP_IP_QUERY_OVER_LIMIT);
                case 10011:
                    throw new C3935ex(AMapException.AMAP_NOT_SUPPORT_HTTPS);
                case 10012:
                    throw new C3935ex(AMapException.AMAP_INSUFFICIENT_PRIVILEGES);
                case 10013:
                    throw new C3935ex(AMapException.AMAP_USER_KEY_RECYCLED);
                default:
                    switch (i) {
                        case 20000:
                            throw new C3935ex(AMapException.AMAP_SERVICE_INVALID_PARAMS);
                        case 20001:
                            throw new C3935ex(AMapException.AMAP_SERVICE_MISSING_REQUIRED_PARAMS);
                        case 20002:
                            throw new C3935ex(AMapException.AMAP_SERVICE_ILLEGAL_REQUEST);
                        case 20003:
                            throw new C3935ex(AMapException.AMAP_SERVICE_UNKNOWN_ERROR);
                        default:
                            switch (i) {
                                case 30000:
                                    throw new C3935ex(AMapException.AMAP_ENGINE_RESPONSE_ERROR);
                                case DXError.DXError_EngineInitEnvException /* 30001 */:
                                    throw new C3935ex(AMapException.AMAP_ENGINE_RESPONSE_DATA_ERROR);
                                case 30002:
                                    throw new C3935ex(AMapException.AMAP_ENGINE_CONNECT_TIMEOUT);
                                case DXError.DXError_EngineSizeException /* 30003 */:
                                    throw new C3935ex(AMapException.AMAP_ENGINE_RETURN_TIMEOUT);
                                default:
                                    throw new C3935ex(str);
                            }
                    }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m4233a(List<LatLng> list) {
        int i = 0;
        if (list == null || list.size() == 0) {
            return 0;
        }
        int iCalculateLineDistance = 0;
        while (i < list.size() - 1) {
            LatLng latLng = list.get(i);
            i++;
            LatLng latLng2 = list.get(i);
            if (latLng == null || latLng2 == null) {
                break;
            }
            iCalculateLineDistance = (int) (iCalculateLineDistance + AMapUtils.calculateLineDistance(latLng, latLng2));
        }
        return iCalculateLineDistance;
    }
}
