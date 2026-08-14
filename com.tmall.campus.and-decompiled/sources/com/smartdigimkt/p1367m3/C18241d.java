package com.smartdigimkt.p1367m3;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m3.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18241d {

    /* JADX INFO: renamed from: a */
    public String f67789a;

    /* JADX INFO: renamed from: b */
    public int f67790b;

    /* JADX INFO: renamed from: c */
    public String f67791c;

    /* JADX INFO: renamed from: d */
    public String f67792d;

    /* JADX INFO: renamed from: e */
    public String f67793e;

    /* JADX INFO: renamed from: f */
    public long f67794f;

    /* JADX INFO: renamed from: g */
    public String f67795g;

    /* JADX INFO: renamed from: a */
    public static String m77299a(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("business_type", i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }
}
