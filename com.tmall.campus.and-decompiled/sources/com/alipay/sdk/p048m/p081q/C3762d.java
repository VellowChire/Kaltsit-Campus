package com.alipay.sdk.p048m.p081q;

import android.content.Context;
import com.ali.user.mobile.rpc.safe.AES;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p079p.AbstractC3753e;
import com.alipay.sdk.p048m.p079p.C3750b;
import com.alipay.sdk.p048m.p085s.C3770a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.q.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3762d extends AbstractC3753e {

    /* JADX INFO: renamed from: t */
    public static final String f5475t = "log_v";

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public String mo2818a(C3770a c3770a, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo2820a(boolean z, String str) {
        HashMap map = new HashMap();
        map.put(AbstractC3753e.f5405c, String.valueOf(z));
        map.put("content-type", "application/octet-stream");
        map.put(AbstractC3753e.f5411i, AES.BLOCK_MODE);
        return map;
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public JSONObject mo2821a() throws JSONException {
        return null;
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: c */
    public boolean mo2823c() {
        return false;
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public String mo2817a(C3770a c3770a) throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        map.put("api_name", "/sdk/log");
        map.put(AbstractC3753e.f5414l, "1.0.0");
        HashMap<String, String> map2 = new HashMap<>();
        map2.put(f5475t, "1.0");
        return mo2819a(c3770a, map, map2);
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public C3750b mo2814a(C3770a c3770a, Context context, String str) throws Throwable {
        return m2816a(c3770a, context, str, C3721a.f5182d, true);
    }
}
