package com.anythink.core.common.p191u.p192a.p194b.p195a.p196a;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.b.a.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5140b {

    /* JADX INFO: renamed from: h */
    public static final String f17296h = "business_type";

    /* JADX INFO: renamed from: i */
    public static final int f17297i = 1000;

    /* JADX INFO: renamed from: j */
    public static final int f17298j = 1001;

    /* JADX INFO: renamed from: a */
    public String f17299a;

    /* JADX INFO: renamed from: b */
    public int f17300b;

    /* JADX INFO: renamed from: c */
    public String f17301c;

    /* JADX INFO: renamed from: d */
    public String f17302d;

    /* JADX INFO: renamed from: e */
    public String f17303e;

    /* JADX INFO: renamed from: f */
    public long f17304f;

    /* JADX INFO: renamed from: g */
    public String f17305g;

    /* JADX INFO: renamed from: a */
    private static String m13977a(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("business_type", i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m13976a() {
        return "content: " + this.f17303e;
    }
}
