package com.anythink.core.common.p115b;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.b.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4539c {

    /* JADX INFO: renamed from: a */
    private int f11109a;

    /* JADX INFO: renamed from: b */
    private long f11110b;

    /* JADX INFO: renamed from: c */
    private int f11111c;

    /* JADX INFO: renamed from: d */
    private int[] f11112d;

    /* JADX INFO: renamed from: e */
    private long f11113e;

    /* JADX INFO: renamed from: f */
    private int f11114f;

    /* JADX INFO: renamed from: g */
    private int f11115g;

    /* JADX INFO: renamed from: h */
    private int f11116h;

    /* JADX INFO: renamed from: i */
    private String f11117i;

    /* JADX INFO: renamed from: a */
    public final int m7959a() {
        return this.f11109a;
    }

    /* JADX INFO: renamed from: a */
    private void m7951a(int i) {
        this.f11109a = i;
    }

    /* JADX INFO: renamed from: b */
    public final long m7960b() {
        return this.f11110b;
    }

    /* JADX INFO: renamed from: a */
    private void m7952a(long j) {
        this.f11110b = j;
    }

    /* JADX INFO: renamed from: c */
    public final int m7961c() {
        return this.f11111c;
    }

    /* JADX INFO: renamed from: b */
    private void m7954b(int i) {
        this.f11111c = i;
    }

    /* JADX INFO: renamed from: d */
    public final int[] m7962d() {
        return this.f11112d;
    }

    /* JADX INFO: renamed from: a */
    private void m7953a(int[] iArr) {
        this.f11112d = iArr;
    }

    /* JADX INFO: renamed from: e */
    public final long m7963e() {
        return this.f11113e;
    }

    /* JADX INFO: renamed from: b */
    private void m7955b(long j) {
        this.f11113e = j;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7964f() {
        return this.f11114f == 1;
    }

    /* JADX INFO: renamed from: c */
    private void m7956c(int i) {
        this.f11114f = i;
    }

    /* JADX INFO: renamed from: g */
    public final int m7965g() {
        return this.f11115g;
    }

    /* JADX INFO: renamed from: d */
    private void m7957d(int i) {
        this.f11115g = i;
    }

    /* JADX INFO: renamed from: h */
    public final int m7966h() {
        return this.f11116h;
    }

    /* JADX INFO: renamed from: e */
    private void m7958e(int i) {
        this.f11116h = i;
    }

    /* JADX INFO: renamed from: a */
    public static C4539c m7950a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C4539c c4539c = new C4539c();
        c4539c.f11117i = jSONObject.toString();
        c4539c.f11109a = jSONObject.optInt("parallel_req_num", 0);
        c4539c.f11110b = jSONObject.optLong("banner_refresh_t", 0L);
        c4539c.f11111c = jSONObject.optInt("auto_req_sw", 2);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("firm_priority");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int[] iArr = new int[jSONArrayOptJSONArray.length()];
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                iArr[i] = jSONArrayOptJSONArray.optInt(i);
            }
            c4539c.f11112d = iArr;
        }
        c4539c.f11113e = jSONObject.optLong("bid_interval", 200L);
        c4539c.f11114f = jSONObject.optInt("req_wf_after_bid", 2);
        c4539c.f11115g = jSONObject.optInt("req_mode", 0);
        c4539c.f11116h = jSONObject.optInt("bid_fail_retry", 2);
        return c4539c;
    }

    /* JADX INFO: renamed from: i */
    public final String m7967i() {
        String str = this.f11117i;
        return str != null ? str : "";
    }

    public final String toString() {
        return m7967i();
    }
}
