package com.anythink.core.common.p121h;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.aq */
/* JADX INFO: loaded from: classes2.dex */
public final class C4618aq {

    /* JADX INFO: renamed from: h */
    public static final String f12572h = "business_type";

    /* JADX INFO: renamed from: i */
    public static final int f12573i = 1000;

    /* JADX INFO: renamed from: j */
    public static final int f12574j = 1001;

    /* JADX INFO: renamed from: a */
    public String f12575a;

    /* JADX INFO: renamed from: b */
    public int f12576b;

    /* JADX INFO: renamed from: c */
    public String f12577c;

    /* JADX INFO: renamed from: d */
    public String f12578d;

    /* JADX INFO: renamed from: e */
    public String f12579e;

    /* JADX INFO: renamed from: f */
    public long f12580f;

    /* JADX INFO: renamed from: g */
    public String f12581g;

    /* JADX INFO: renamed from: a */
    private static String m9069a(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("business_type", i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m9068a() {
        return this.f12578d + "--extra: " + this.f12581g + "--requestType: " + this.f12576b + "--content:" + this.f12579e;
    }
}
