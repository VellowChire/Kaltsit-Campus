package com.alipay.sdk.p048m.p081q;

import android.content.Context;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p075n.C3735b;
import com.alipay.sdk.p048m.p077o.C3745a;
import com.alipay.sdk.p048m.p079p.AbstractC3753e;
import com.alipay.sdk.p048m.p079p.C3750b;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p087u.C3777e;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.network.util.Constants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.q.e */
/* JADX INFO: loaded from: classes2.dex */
public class C3763e extends AbstractC3753e {
    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public String mo2818a(C3770a c3770a, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo2820a(boolean z, String str) {
        return new HashMap();
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public JSONObject mo2821a() {
        return null;
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: c */
    public boolean mo2823c() {
        return false;
    }

    @Override // com.alipay.sdk.p048m.p079p.AbstractC3753e
    /* JADX INFO: renamed from: a */
    public C3750b mo2814a(C3770a c3770a, Context context, String str) throws Throwable {
        C3777e.m2959d(C3721a.f5176A, "mdap post");
        byte[] bArrM2739a = C3735b.m2739a(str.getBytes(Charset.forName("UTF-8")));
        HashMap map = new HashMap();
        map.put("utdId", C3771b.m2902d().m2907c());
        map.put("logHeader", "RAW");
        map.put("bizCode", C3777e.f5565b);
        map.put("productId", "alipaysdk_android");
        map.put(Constants.Protocol.CONTENT_ENCODING, "Gzip");
        map.put("productVersion", "15.8.17");
        C3745a.b bVarM2781a = C3745a.m2781a(context, new C3745a.a(C3721a.f5183e, map, bArrM2739a));
        C3777e.m2959d(C3721a.f5176A, "mdap got " + bVarM2781a);
        if (bVarM2781a == null) {
            throw new RuntimeException("Response is null");
        }
        boolean zM2811a = AbstractC3753e.m2811a(bVarM2781a);
        try {
            byte[] bArrM2740b = bVarM2781a.f5394c;
            if (zM2811a) {
                bArrM2740b = C3735b.m2740b(bArrM2740b);
            }
            return new C3750b("", new String(bArrM2740b, Charset.forName("UTF-8")));
        } catch (Exception e) {
            C3777e.m2955a(e);
            return null;
        }
    }
}
