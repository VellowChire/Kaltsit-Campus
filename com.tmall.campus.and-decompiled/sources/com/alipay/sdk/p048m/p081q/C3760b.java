package com.alipay.sdk.p048m.p081q;

import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p079p.AbstractC3753e;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3773a;
import com.alipay.sdk.p048m.p087u.C3777e;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.q.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3760b extends AbstractC3753e {
    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public JSONObject mo2821a() throws JSONException {
        return AbstractC3753e.m2810a("sdkConfig", "obtain");
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: b */
    public String mo2822b() {
        return "5.0.0";
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: c */
    public boolean mo2823c() {
        return true;
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public String mo2819a(C3770a c3770a, HashMap<String, String> map, HashMap<String, String> map2) throws JSONException {
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        map2.putAll(C3773a.m2937a(c3770a));
        C3777e.m2959d(C3721a.f5176A, "cf " + map2);
        return super.mo2819a(c3770a, map, map2);
    }
}
