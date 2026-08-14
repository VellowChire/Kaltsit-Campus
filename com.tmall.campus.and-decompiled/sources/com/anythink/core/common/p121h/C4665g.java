package com.anythink.core.common.p121h;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4665g {

    /* JADX INFO: renamed from: a */
    public int f13250a;

    /* JADX INFO: renamed from: b */
    public long f13251b;

    /* JADX INFO: renamed from: a */
    public final void m10014a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f13250a = jSONObject.optInt("number");
            this.f13251b = jSONObject.optLong("loadTime");
        } catch (Exception unused) {
        }
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("number", this.f13250a);
            jSONObject.put("loadTime", this.f13251b);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }
}
