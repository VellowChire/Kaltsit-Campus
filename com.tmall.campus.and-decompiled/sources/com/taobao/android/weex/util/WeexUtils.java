package com.taobao.android.weex.util;

import android.os.AsyncTask;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexErrorType;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.bridge.MUSInvokable;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexUtils {
    public static Object parseArgument(Type type, @Nullable WeexValue weexValue) {
        if (type == WeexValue.class) {
            return weexValue;
        }
        Object value = weexValue == null ? null : weexValue.getValue();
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
                if (type != Long.TYPE && type != Long.class) {
                    if (type != Double.TYPE && type != Double.class) {
                        if (type != Float.TYPE && type != Float.class) {
                            if (type == Boolean.TYPE) {
                                if (weexValue != null && weexValue.getType() != WeexValue.Type.NULL) {
                                    if (weexValue.getType() == WeexValue.Type.BOOL) {
                                        return Boolean.valueOf(weexValue.getBool());
                                    }
                                    if (weexValue.getType() != WeexValue.Type.STRING) {
                                        throw new IllegalArgumentException("Can't convert " + weexValue + " to " + type);
                                    }
                                    return Boolean.valueOf(Boolean.parseBoolean(weexValue.getString()));
                                }
                                return Boolean.FALSE;
                            }
                            if (type == Boolean.class) {
                                if (weexValue != null && weexValue.getType() != WeexValue.Type.NULL) {
                                    if (weexValue.getType() == WeexValue.Type.BOOL) {
                                        return Boolean.valueOf(weexValue.getBool());
                                    }
                                    if (weexValue.getType() != WeexValue.Type.STRING) {
                                        throw new IllegalArgumentException("Can't convert " + weexValue + " to " + type);
                                    }
                                    return Boolean.valueOf(Boolean.parseBoolean(weexValue.getString()));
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
                                    throw new IllegalArgumentException("Can't convert " + weexValue + " to " + type);
                                }
                                return JSON.parseArray((String) value);
                            }
                            if (type == JSONObject.class) {
                                if (value == null) {
                                    return null;
                                }
                                if (value instanceof JSONObject) {
                                    return value;
                                }
                                if (!(value instanceof String)) {
                                    throw new IllegalArgumentException("Can't convert " + weexValue + " to " + type);
                                }
                                return JSON.parseObject((String) value);
                            }
                            if (type == org.json.JSONArray.class) {
                                if (value == null) {
                                    return null;
                                }
                                if (value instanceof org.json.JSONArray) {
                                    return value;
                                }
                                if (value instanceof String) {
                                    return new org.json.JSONArray((String) value);
                                }
                                if (!(value instanceof JSONArray)) {
                                    throw new IllegalArgumentException("Can't convert " + weexValue + " to " + type);
                                }
                                return new org.json.JSONArray(value.toString());
                            }
                            if (type != org.json.JSONObject.class) {
                                throw new IllegalArgumentException("Can't convert " + weexValue + " to " + type);
                            }
                            if (value == null) {
                                return null;
                            }
                            if (value instanceof org.json.JSONObject) {
                                return value;
                            }
                            if (value instanceof String) {
                                return new org.json.JSONObject((String) value);
                            }
                            if (!(value instanceof JSONObject)) {
                                throw new IllegalArgumentException("Can't convert " + weexValue + " to " + type);
                            }
                            return new org.json.JSONObject(value.toString());
                        }
                        return Float.valueOf((float) parseToDouble(weexValue));
                    }
                    return Double.valueOf(parseToDouble(weexValue));
                }
                return Long.valueOf(parseToLong(weexValue));
            }
            return Integer.valueOf((int) parseToLong(weexValue));
        } catch (Exception e) {
            throw new IllegalArgumentException("Can't convert " + weexValue + " to " + type, e);
        }
    }

    private static double parseToDouble(@NonNull WeexValue weexValue) {
        if (weexValue.isDouble()) {
            return weexValue.getDouble();
        }
        if (weexValue.isLong()) {
            return weexValue.getLong();
        }
        if (weexValue.isString()) {
            return Double.parseDouble(weexValue.getString().trim());
        }
        throw new IllegalArgumentException("Can't convert " + weexValue + " to double");
    }

    private static long parseToLong(@NonNull WeexValue weexValue) {
        double d;
        if (weexValue.isLong()) {
            return weexValue.getLong();
        }
        if (weexValue.isDouble()) {
            d = weexValue.getDouble();
        } else if (weexValue.isString()) {
            d = Double.parseDouble(weexValue.getString().trim());
        } else {
            throw new IllegalArgumentException("Can't convert " + weexValue + " to long");
        }
        return (long) d;
    }

    private static int parseToInt(@NonNull WeexValue weexValue) {
        if (weexValue.isLong()) {
            return (int) weexValue.getLong();
        }
        if (weexValue.isDouble()) {
            return (int) weexValue.getDouble();
        }
        if (weexValue.isString()) {
            return Integer.parseInt(weexValue.getString().trim());
        }
        throw new IllegalArgumentException("Can't convert " + weexValue + " to long");
    }

    public static boolean isValueTypeSupported(@NonNull Object obj) {
        Map.class.isAssignableFrom(obj.getClass());
        return isTypeSupported(obj.getClass());
    }

    public static boolean isTypeSupported(@NonNull Type type) {
        if (!(type instanceof Class)) {
            return false;
        }
        if (type == WeexValue.class || type == Integer.TYPE || type == Float.TYPE || type == Boolean.TYPE || type == Long.TYPE || type == String.class || type == JSONObject.class || type == JSONArray.class || type == WeexCallback.class || type == Object.class || type == Integer.class || type == Float.class || type == Boolean.class || type == Long.class || type == byte[].class || type == MUSValue.class) {
            return true;
        }
        Class cls = (Class) type;
        return Map.class.isAssignableFrom(cls) || List.class.isAssignableFrom(cls);
    }

    public static void ASSERT(boolean z) {
        ASSERT(z, "");
    }

    public static void ASSERT(boolean z, String str) {
        if (z) {
            return;
        }
        try {
            throw new IllegalStateException();
        } catch (IllegalStateException e) {
            MUSLog.m78526e("Assert", "Fatal Assert hit in java, msg: " + str, e);
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: com.taobao.android.weex.util.WeexUtils.1
                @Override // java.lang.Runnable
                public void run() {
                    throw e;
                }
            });
            throw new IllegalStateException();
        }
    }

    public static void UNREACHABLE(String str, final Throwable th) {
        MUSLog.m78526e("Assert", "Fatal Assert hit in java, msg: " + str, th);
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: com.taobao.android.weex.util.WeexUtils.2
            @Override // java.lang.Runnable
            public void run() {
                throw new IllegalStateException(th);
            }
        });
        throw new IllegalStateException(th);
    }

    public static HashMap<String, String> convertStringMap(WeexValue weexValue) {
        HashMap<String, String> map = new HashMap<>();
        JSONObject object = weexValue.getObject();
        for (String str : object.keySet()) {
            map.put(str, object.getString(str));
        }
        return map;
    }

    public static void reportLongTask(long j, Object obj, Object obj2, WeexInstance weexInstance) {
        int longTaskReportSampleRate;
        if (System.currentTimeMillis() - j >= 1000 && (longTaskReportSampleRate = WeexConfigUtil.getLongTaskReportSampleRate()) > 0 && new Random(System.currentTimeMillis()).nextInt(longTaskReportSampleRate) == 0) {
            try {
                String str = "";
                if ((obj instanceof MUSInvokable) || (obj2 instanceof MUSModule)) {
                    str = "long_call_module_task:" + ((MUSModule) obj).getModuleName() + "_" + ((MUSInvokable) obj2).toString();
                } else if ((obj instanceof String) && (obj2 instanceof String)) {
                    str = "long_call_module_task:" + obj + "_" + obj2;
                }
                weexInstance.reportException(WeexErrorType.WEEX_FRAMEWORK, "LONG_CALL_MODULE_TASK", str);
            } catch (Throwable th) {
                MUSLog.m78528e(th);
            }
        }
    }
}
