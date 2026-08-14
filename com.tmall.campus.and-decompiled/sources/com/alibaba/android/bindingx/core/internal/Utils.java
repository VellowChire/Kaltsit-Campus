package com.alibaba.android.bindingx.core.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.bindingx.core.LogProxy;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class Utils {
    public static Map<String, Object> toMap(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, fromJson(jSONObject.get(next)));
        }
        return map;
    }

    public static List toList(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(fromJson(jSONArray.get(i)));
        }
        return arrayList;
    }

    public static Object fromJson(Object obj) throws JSONException {
        if (obj == JSONObject.NULL) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return toMap((JSONObject) obj);
        }
        return obj instanceof JSONArray ? toList((JSONArray) obj) : obj;
    }

    @Nullable
    public static String getStringValue(@NonNull Map<String, Object> map, @NonNull String str) {
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj.toString();
    }

    @Nullable
    public static List<Map<String, Object>> getRuntimeProps(@NonNull Map<String, Object> map) {
        Object obj = map.get("props");
        if (obj == null) {
            return null;
        }
        try {
            return (List) obj;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public static Map<String, ExpressionPair> getCustomInterceptors(@NonNull Map<String, Object> map) {
        ExpressionPair expressionPair;
        Object obj = map.get("interceptors");
        if (obj == null || !(obj instanceof Map)) {
            return null;
        }
        HashMap map2 = new HashMap(8);
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if ((key instanceof String) && (value instanceof Map)) {
                try {
                    expressionPair = getExpressionPair((Map) value, "expression");
                } catch (Exception unused) {
                    expressionPair = null;
                }
                if (expressionPair != null) {
                    map2.put((String) key, expressionPair);
                }
            }
        }
        return map2;
    }

    @Nullable
    public static ExpressionPair getExpressionPair(@NonNull Map<String, Object> map, @NonNull String str) {
        JSONObject jSONObject;
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return ExpressionPair.create(null, (String) obj);
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        try {
            jSONObject = new JSONObject((Map<?, ?>) obj);
        } catch (Throwable th) {
            LogProxy.m1876e("unexpected json parse error.", th);
            jSONObject = null;
        }
        if (jSONObject == null) {
            return ExpressionPair.create(null, null);
        }
        String strOptString = jSONObject.optString(LiveConfigKey.ORIGIN, null);
        Object objOpt = jSONObject.opt(DXBindingXConstant.TRANSFORMED);
        if (objOpt == null) {
            return ExpressionPair.create(null, null);
        }
        if (objOpt instanceof JSONObject) {
            return ExpressionPair.createCompiled(strOptString, (JSONObject) objOpt);
        }
        if (objOpt instanceof String) {
            return ExpressionPair.create(strOptString, (String) objOpt);
        }
        return ExpressionPair.create(strOptString, String.valueOf(obj));
    }

    @SafeVarargs
    public static <E> HashSet<E> newHashSet(E... eArr) {
        HashSet<E> hashSet = new HashSet<>(eArr.length);
        Collections.addAll(hashSet, eArr);
        return hashSet;
    }

    @SafeVarargs
    public static <E> ArrayList<E> newArrayList(E... eArr) {
        ArrayList<E> arrayList = new ArrayList<>(eArr.length);
        Collections.addAll(arrayList, eArr);
        return arrayList;
    }

    public static int normalizedPerspectiveValue(@NonNull Context context, int i) {
        return (int) (context.getApplicationContext().getResources().getDisplayMetrics().density * i * 5.0f);
    }

    @Nullable
    public static Pair<Float, Float> parseTransformOrigin(@Nullable String str, @NonNull View view) {
        int iIndexOf;
        int width;
        float f;
        int height;
        if (!TextUtils.isEmpty(str) && (iIndexOf = str.indexOf(32)) != -1) {
            int i = iIndexOf;
            while (i < str.length() && str.charAt(i) == ' ') {
                i++;
            }
            if (i < str.length() && str.charAt(i) != ' ') {
                String strTrim = str.substring(0, iIndexOf).trim();
                String strTrim2 = str.substring(i, str.length()).trim();
                float f2 = 0.0f;
                if ("left".equals(strTrim)) {
                    f = 0.0f;
                } else {
                    if ("right".equals(strTrim)) {
                        width = view.getWidth();
                    } else if ("center".equals(strTrim)) {
                        width = view.getWidth() / 2;
                    } else {
                        width = view.getWidth() / 2;
                    }
                    f = width;
                }
                if (!"top".equals(strTrim2)) {
                    if ("bottom".equals(strTrim2)) {
                        height = view.getHeight();
                    } else if ("center".equals(strTrim2)) {
                        height = view.getHeight() / 2;
                    } else {
                        height = view.getHeight() / 2;
                    }
                    f2 = height;
                }
                return new Pair<>(Float.valueOf(f), Float.valueOf(f2));
            }
        }
        return null;
    }

    public static double getDoubleValue(Map<String, Object> map, String str, double d) {
        Object obj;
        if (map == null || TextUtils.isEmpty(str) || (obj = map.get(str)) == null) {
            return d;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof String) {
            try {
                return Double.parseDouble((String) obj);
            } catch (Throwable unused) {
                return d;
            }
        }
        try {
            return Double.valueOf(obj.toString()).doubleValue();
        } catch (Throwable unused2) {
            return d;
        }
    }

    public static boolean getBooleanValue(Map<String, Object> map, String str, boolean z) {
        Object obj;
        if (map == null || TextUtils.isEmpty(str) || (obj = map.get(str)) == null) {
            return z;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            try {
                return Boolean.parseBoolean((String) obj);
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    public static Map<String, Object> getMapValue(Map<String, Object> map, String str) {
        if (map == null || TextUtils.isEmpty(str)) {
            return Collections.emptyMap();
        }
        Object obj = map.get(str);
        if (obj == null) {
            return Collections.emptyMap();
        }
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return Collections.emptyMap();
    }
}
