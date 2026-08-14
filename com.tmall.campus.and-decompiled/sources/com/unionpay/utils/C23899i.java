package com.unionpay.utils;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.unionpay.utils.i */
/* JADX INFO: loaded from: classes8.dex */
public final class C23899i {
    /* JADX INFO: renamed from: a */
    public static Object m83299a(JSONArray jSONArray, int i) {
        if (jSONArray != null && i < jSONArray.length() && i >= 0) {
            try {
                return jSONArray.get(i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m83300a(JSONObject jSONObject, String str) {
        if (m83302c(jSONObject, str)) {
            try {
                return jSONObject.getString(str);
            } catch (Exception unused) {
                C23900j.m83306c("uppay", C23899i.class.toString() + " get " + str + " failed!!");
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static JSONArray m83301b(JSONObject jSONObject, String str) {
        if (m83302c(jSONObject, str)) {
            try {
                return jSONObject.getJSONArray(str);
            } catch (Exception unused) {
                C23900j.m83306c("uppay", C23899i.class.toString() + " get " + str + " failed!!");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m83302c(JSONObject jSONObject, String str) {
        return jSONObject != null && jSONObject.has(str);
    }
}
