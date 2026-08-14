package com.anythink.core.common.p115b;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.b.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4537a {

    /* JADX INFO: renamed from: a */
    private int[] f11103a;

    /* JADX INFO: renamed from: b */
    private int f11104b;

    /* JADX INFO: renamed from: c */
    private int f11105c;

    /* JADX INFO: renamed from: d */
    private String f11106d;

    /* JADX INFO: renamed from: a */
    public final int[] m7940a() {
        return this.f11103a;
    }

    /* JADX INFO: renamed from: a */
    private void m7938a(int[] iArr) {
        this.f11103a = iArr;
    }

    /* JADX INFO: renamed from: b */
    public final int m7941b() {
        return this.f11104b;
    }

    /* JADX INFO: renamed from: a */
    private void m7937a(int i) {
        this.f11104b = i;
    }

    /* JADX INFO: renamed from: c */
    public final int m7942c() {
        return this.f11105c;
    }

    /* JADX INFO: renamed from: b */
    private void m7939b(int i) {
        this.f11105c = i;
    }

    /* JADX INFO: renamed from: a */
    private static C4537a m7935a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C4537a c4537a = new C4537a();
        c4537a.f11106d = jSONObject.toString();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("range");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 2) {
            c4537a.f11103a = new int[]{jSONArrayOptJSONArray.optInt(0, 0), jSONArrayOptJSONArray.optInt(1, 0)};
        }
        c4537a.f11104b = jSONObject.optInt("max_req_thread", 0);
        c4537a.f11105c = jSONObject.optInt("share_pl_sw", 2);
        return c4537a;
    }

    /* JADX INFO: renamed from: a */
    public static List<C4537a> m7936a(JSONArray jSONArray) {
        C4537a c4537a;
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                c4537a = null;
            } else {
                c4537a = new C4537a();
                c4537a.f11106d = jSONObjectOptJSONObject.toString();
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("range");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 2) {
                    c4537a.f11103a = new int[]{jSONArrayOptJSONArray.optInt(0, 0), jSONArrayOptJSONArray.optInt(1, 0)};
                }
                c4537a.f11104b = jSONObjectOptJSONObject.optInt("max_req_thread", 0);
                c4537a.f11105c = jSONObjectOptJSONObject.optInt("share_pl_sw", 2);
            }
            if (c4537a != null) {
                arrayList.add(c4537a);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final String m7943d() {
        String str = this.f11106d;
        return str != null ? str : "";
    }

    public final String toString() {
        return m7943d();
    }
}
