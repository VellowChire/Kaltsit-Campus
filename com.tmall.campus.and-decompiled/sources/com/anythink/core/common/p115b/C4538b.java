package com.anythink.core.common.p115b;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.b.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4538b {

    /* JADX INFO: renamed from: a */
    private int f11107a;

    /* JADX INFO: renamed from: b */
    private int f11108b;

    /* JADX INFO: renamed from: a */
    public final int m7948a() {
        return this.f11107a;
    }

    /* JADX INFO: renamed from: a */
    private void m7945a(int i) {
        this.f11107a = i;
    }

    /* JADX INFO: renamed from: b */
    public final int m7949b() {
        return this.f11108b;
    }

    /* JADX INFO: renamed from: b */
    private void m7946b(int i) {
        this.f11108b = i;
    }

    /* JADX INFO: renamed from: a */
    public static C4538b m7944a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C4538b c4538b = new C4538b();
        c4538b.f11107a = jSONObject.optInt("period_days", 7);
        c4538b.f11108b = jSONObject.optInt("max_count", 2);
        return c4538b;
    }

    /* JADX INFO: renamed from: c */
    public static C4538b m7947c() {
        C4538b c4538b = new C4538b();
        c4538b.f11107a = 7;
        c4538b.f11108b = 2;
        return c4538b;
    }
}
