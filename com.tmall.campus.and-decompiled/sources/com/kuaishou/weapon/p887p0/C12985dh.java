package com.kuaishou.weapon.p887p0;

import org.json.JSONArray;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.dh */
/* JADX INFO: loaded from: classes5.dex */
public class C12985dh {

    /* JADX INFO: renamed from: a */
    private static final String f54613a = "bGlidmErKw==";

    /* JADX INFO: renamed from: b */
    private static final String f54614b = "WnBvc2VkQnJpZGdlLmphcg==";

    /* JADX INFO: renamed from: c */
    private static final String f54615c = "bGlienBvc2VkX2FydC5zbw==";

    /* JADX INFO: renamed from: a */
    public static Integer m58522a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            if (jSONArray.length() <= 0) {
                return null;
            }
            String str = new String(C12950c.m58372a(f54614b.getBytes(), 2));
            byte[] bArrM58372a = C12950c.m58372a(f54615c.getBytes(), 2);
            return (bArrM58372a == null || !m58524a(jSONArray, str, new String(bArrM58372a))) ? null : 1;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Integer m58525b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            if (jSONArray.length() <= 0) {
                return null;
            }
            String str = new String(C12950c.m58372a(f54613a.getBytes(), 2));
            return (str.length() <= 1 || !m58523a(jSONArray, str)) ? null : 1;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m58524a(JSONArray jSONArray, String str, String str2) {
        try {
            if (jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    String str3 = (String) jSONArray.get(i);
                    if (str3.contains(str) || str3.contains(str2)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m58523a(JSONArray jSONArray, String str) {
        try {
            if (jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (((String) jSONArray.get(i)).contains(str)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
