package com.anythink.core.common.p115b;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.b.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4540d {

    /* JADX INFO: renamed from: a */
    private int[] f11118a;

    /* JADX INFO: renamed from: b */
    private C4539c f11119b;

    /* JADX INFO: renamed from: a */
    public final int[] m7971a() {
        return this.f11118a;
    }

    /* JADX INFO: renamed from: a */
    private void m7970a(int[] iArr) {
        this.f11118a = iArr;
    }

    /* JADX INFO: renamed from: b */
    public final C4539c m7972b() {
        return this.f11119b;
    }

    /* JADX INFO: renamed from: a */
    private void m7969a(C4539c c4539c) {
        this.f11119b = c4539c;
    }

    /* JADX INFO: renamed from: a */
    public static C4540d m7968a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C4540d c4540d = new C4540d();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("range");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 2) {
            c4540d.f11118a = new int[]{jSONArrayOptJSONArray.optInt(0, 0), jSONArrayOptJSONArray.optInt(1, 0)};
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("st");
        if (jSONObjectOptJSONObject != null) {
            c4540d.f11119b = C4539c.m7950a(jSONObjectOptJSONObject);
        }
        return c4540d;
    }

    public final String toString() {
        return "AnrDynaStrategyItem{range=" + Arrays.toString(this.f11118a) + ", strategy=" + this.f11119b + DinamicTokenizer.TokenRBR;
    }
}
