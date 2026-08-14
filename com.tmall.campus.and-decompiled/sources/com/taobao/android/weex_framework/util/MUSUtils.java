package com.taobao.android.weex_framework.util;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex.musadapter.AdapterMUSCallback;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSUtils {
    private static final String KEY_DOM = "dom";
    private static final String KEY_MUS = "mus";
    private static final String KEY_XR = "xr";

    private static float parseToFloat(@Nullable Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("float param can't be null");
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (obj instanceof Double) {
            return (float) ((Double) obj).doubleValue();
        }
        return MUSSizeUtil.attrStringToRpx(obj.toString().trim());
    }

    public static boolean isValueTypeSupported(@NonNull Object obj) {
        return isTypeSupported(obj.getClass());
    }

    public static boolean isTypeSupported(@NonNull Type type) {
        if (type instanceof Class) {
            return type == MUSValue.class || type == Integer.TYPE || type == Float.TYPE || type == Boolean.TYPE || type == Long.TYPE || type == String.class || type == JSONObject.class || type == JSONArray.class || type == MUSCallback.class || type == Object.class || type == Integer.class || type == Float.class || type == Boolean.class || type == Long.class || type == byte[].class;
        }
        return false;
    }

    public static MUSValue castToMUSValue(@NonNull Object obj) {
        if (obj instanceof MUSValue) {
            return (MUSValue) obj;
        }
        Class<?> cls = obj.getClass();
        if (String.class.isAssignableFrom(cls)) {
            return MUSValue.ofString((String) obj);
        }
        if (Integer.class == cls || Integer.TYPE == cls) {
            return MUSValue.ofInt(((Integer) obj).intValue());
        }
        if (Long.class == cls || Long.TYPE == cls) {
            return MUSValue.ofInt(((Long) obj).longValue());
        }
        if (Float.class == cls || Float.TYPE == cls) {
            return MUSValue.ofFloat(((Float) obj).floatValue());
        }
        if (Double.class == cls || Double.TYPE == cls) {
            return MUSValue.ofFloat(((Double) obj).doubleValue());
        }
        if (Boolean.class == cls || Boolean.TYPE == cls) {
            return MUSValue.ofBool(((Boolean) obj).booleanValue());
        }
        if (JSON.class.isAssignableFrom(cls)) {
            return MUSValue.ofJSON(obj);
        }
        if (byte[].class == cls) {
            return MUSValue.ofArrayBuffer((byte[]) obj);
        }
        return null;
    }

    public static Object parseArgument(MUSInstance mUSInstance, Object obj, Type type, @Nullable MUSValue mUSValue) {
        if (mUSValue == null) {
            return null;
        }
        if (mUSValue.isFunction()) {
            if (type == MUSCallback.class || type == Object.class) {
                return new AdapterMUSCallback((MUSDKAdapterInstance) mUSInstance, mUSValue.getFunctionId(), obj);
            }
            return null;
        }
        return parseArgument(type, mUSValue);
    }

    public static Object parseArgument(Type type, @Nullable MUSValue mUSValue) {
        if (type == MUSValue.class) {
            return mUSValue;
        }
        Object value = mUSValue == null ? null : mUSValue.getValue();
        if (value != null) {
            if (value.getClass() == type) {
                return value;
            }
            if ((type instanceof Class) && ((Class) type).isAssignableFrom(value.getClass())) {
                return value;
            }
        } else if (type instanceof Class) {
            if (!((Class) type).isPrimitive()) {
                return null;
            }
            if (type == Boolean.TYPE) {
                return Boolean.FALSE;
            }
            throw new IllegalArgumentException("Can't assign null to " + type);
        }
        try {
            if (type == String.class) {
                return value instanceof String ? value : JSON.toJSONString(value);
            }
            if (type != Integer.TYPE && type != Integer.class) {
                if (type != Float.TYPE && type != Float.class) {
                    if (type == Boolean.TYPE) {
                        if (mUSValue != null && mUSValue.getType() != 0) {
                            if (mUSValue.getType() == 5) {
                                return Boolean.TRUE;
                            }
                            if (mUSValue.getType() == 6) {
                                return Boolean.FALSE;
                            }
                            if (mUSValue.getType() != 4) {
                                throw new IllegalArgumentException("Can't convert " + mUSValue + " to " + type);
                            }
                            return Boolean.valueOf(Boolean.parseBoolean(mUSValue.getStringValue()));
                        }
                        return Boolean.FALSE;
                    }
                    if (type == Boolean.class) {
                        if (mUSValue != null && mUSValue.getType() != 0) {
                            if (mUSValue.getType() == 5) {
                                return Boolean.TRUE;
                            }
                            if (mUSValue.getType() == 6) {
                                return Boolean.FALSE;
                            }
                            if (mUSValue.getType() != 4) {
                                throw new IllegalArgumentException("Can't convert " + mUSValue + " to " + type);
                            }
                            return Boolean.valueOf(Boolean.parseBoolean(mUSValue.getStringValue()));
                        }
                        return null;
                    }
                    if (type == JSONArray.class) {
                        if (value == null) {
                            return null;
                        }
                        if (value instanceof JSONArray) {
                            return value;
                        }
                        if (!(value instanceof String)) {
                            throw new IllegalArgumentException("Can't convert " + mUSValue + " to " + type);
                        }
                        return JSON.parseArray((String) value);
                    }
                    if (type != JSONObject.class) {
                        throw new IllegalArgumentException("Can't convert " + mUSValue + " to " + type);
                    }
                    if (value == null) {
                        return null;
                    }
                    if (value instanceof JSONObject) {
                        return value;
                    }
                    if (!(value instanceof String)) {
                        throw new IllegalArgumentException("Can't convert " + mUSValue + " to " + type);
                    }
                    return JSON.parseObject((String) value);
                }
                return Float.valueOf(parseToFloat(value));
            }
            return Integer.valueOf((int) parseToFloat(value));
        } catch (Exception e) {
            throw new IllegalArgumentException("Can't convert " + mUSValue + " to " + type, e);
        }
    }

    public static JSONArray parseJsonArray(String str) {
        try {
            return JSON.parseArray(str);
        } catch (Throwable th) {
            MUSLog.m78528e(th);
            return null;
        }
    }

    public static int roundIfUnderOne(float f) {
        return (f <= 0.0f || f >= 1.0f) ? (int) f : Math.round(f);
    }

    public static String getNetWorkType() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) WeexEngineConfig.getApplication().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (!ConnectivityManager.isNetworkTypeValid(type)) {
                    return "other";
                }
                if (type == 1) {
                    return UtilityImpl.NET_TYPE_WIFI;
                }
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return UtilityImpl.NET_TYPE_2G;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return UtilityImpl.NET_TYPE_3G;
                    case 13:
                        return UtilityImpl.NET_TYPE_4G;
                    default:
                        return "other";
                }
            }
            return "other";
        } catch (Throwable unused) {
            return "other";
        }
    }

    public static boolean isValidWeexV2URL(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!uri.isHierarchical()) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("weex_mode");
        if (!"dom".equals(queryParameter) && !KEY_MUS.equals(queryParameter) && !KEY_XR.equals(queryParameter)) {
            return false;
        }
        if ("true".equals(uri.getQueryParameter("wh_weex"))) {
            return true;
        }
        return (TextUtils.isEmpty(uri.getQueryParameter("_wx_tpl")) && TextUtils.isEmpty(uri.getQueryParameter("_mus_tpl"))) ? false : true;
    }
}
