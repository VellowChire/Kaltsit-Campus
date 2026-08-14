package com.alipay.sdk.p048m.p079p;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3777e;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.p.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3750b {

    /* JADX INFO: renamed from: a */
    public final String f5399a;

    /* JADX INFO: renamed from: b */
    public final String f5400b;

    public C3750b(String str, String str2) {
        this.f5399a = str;
        this.f5400b = str2;
    }

    /* JADX INFO: renamed from: a */
    public String m2796a() {
        return this.f5400b;
    }

    /* JADX INFO: renamed from: b */
    public String m2797b() {
        return this.f5399a;
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m2798c() {
        if (TextUtils.isEmpty(this.f5400b)) {
            return null;
        }
        try {
            return new JSONObject(this.f5400b);
        } catch (Exception e) {
            C3777e.m2955a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f5399a, this.f5400b);
    }
}
