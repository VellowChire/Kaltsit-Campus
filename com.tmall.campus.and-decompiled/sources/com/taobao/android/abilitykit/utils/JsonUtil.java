package com.taobao.android.abilitykit.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class JsonUtil {
    public static <T> T get(@NonNull Class<T> cls, @Nullable JSONObject jSONObject, @NonNull String str, @Nullable T t) {
        Object object;
        if (jSONObject == null || jSONObject.get(str) == null) {
            return t;
        }
        try {
            if (cls == String.class) {
                object = jSONObject.getString(str);
            } else {
                object = jSONObject.getObject(str, (Class<Object>) cls);
            }
        } catch (Exception unused) {
            object = null;
        }
        return object != null ? (T) object : t;
    }

    public static JSONObject getJSONObject(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable JSONObject jSONObject2) {
        return (JSONObject) get(JSONObject.class, jSONObject, str, jSONObject2);
    }

    public static JSONArray getJSONArray(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable JSONArray jSONArray) {
        return (JSONArray) get(JSONArray.class, jSONObject, str, jSONArray);
    }

    public static int getInt(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable int i) {
        return ((Integer) get(Integer.class, jSONObject, str, Integer.valueOf(i))).intValue();
    }

    public static String getString(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable String str2) {
        return (String) get(String.class, jSONObject, str, str2);
    }

    public static boolean getBoolean(@Nullable JSONObject jSONObject, @NonNull String str, boolean z) {
        return ((Boolean) get(Boolean.class, jSONObject, str, Boolean.valueOf(z))).booleanValue();
    }

    public static float getFloat(@Nullable JSONObject jSONObject, @NonNull String str, float f) {
        return ((Float) get(Float.class, jSONObject, str, Float.valueOf(f))).floatValue();
    }
}
