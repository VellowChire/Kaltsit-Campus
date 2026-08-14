package com.anythink.core.common.p157m;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5198l;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4901e extends AbstractC4868b {

    /* JADX INFO: renamed from: a */
    Context f15091a;

    /* JADX INFO: renamed from: b */
    int f15092b;

    /* JADX INFO: renamed from: m */
    List<String> f15095m;

    /* JADX INFO: renamed from: n */
    int f15096n;

    /* JADX INFO: renamed from: o */
    boolean f15097o = false;

    /* JADX INFO: renamed from: c */
    String f15093c = C4569s.m8182b().m8334p();

    /* JADX INFO: renamed from: l */
    String f15094l = C4569s.m8182b().m8337q();

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final int mo7192a() {
        return 1;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: h */
    public final Map<String, Object> mo7202h() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: l */
    public final void mo7206l() {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: n */
    public final int mo7208n() {
        return 4;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: p */
    public final boolean mo11549p() {
        return true;
    }

    public C4901e(Context context, int i, List<String> list) {
        this.f15091a = context;
        this.f15095m = list;
        this.f15092b = list.size();
        this.f15096n = i;
    }

    /* JADX INFO: renamed from: t */
    public final void m11768t() {
        this.f15097o = true;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4685i.m10835e();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo7197c() {
        HashMap map = new HashMap();
        map.put(Constants.Protocol.CONTENT_ENCODING, "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: d */
    public final byte[] mo7198d() {
        return AbstractC4868b.m11616a(mo7205k());
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        return this.f15093c;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f15091a;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return this.f15094l;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObjectMo7203i = super.mo7203i();
        if (jSONObjectMo7203i != null) {
            try {
                jSONObjectMo7203i.put("app_id", this.f15093c);
                jSONObjectMo7203i.put("nw_ver", C5198l.m14540h());
                Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
                if (mapM8329m != null) {
                    try {
                        if (mapM8329m.size() > 0) {
                            JSONObject jSONObject = new JSONObject();
                            for (String str : mapM8329m.keySet()) {
                                Object obj = mapM8329m.get(str);
                                if (obj != null) {
                                    jSONObject.put(str, obj.toString());
                                }
                            }
                            jSONObjectMo7203i.put("custom", jSONObject);
                        }
                    } catch (Throwable unused) {
                    }
                }
                JSONArray jSONArray = new JSONArray();
                List<String> list = this.f15095m;
                if (list != null && list.size() > 0) {
                    for (String str2 : this.f15095m) {
                        if (!TextUtils.isEmpty(str2)) {
                            jSONArray.put(new JSONObject(str2));
                        }
                    }
                }
                jSONObjectMo7203i.put("data", jSONArray);
            } catch (Exception unused2) {
            }
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: j */
    public final JSONObject mo7204j() {
        JSONObject jSONObjectMo7204j = super.mo7204j();
        if (jSONObjectMo7204j != null) {
            try {
                jSONObjectMo7204j.put(C4902f.f15116S, this.f15096n);
            } catch (Exception unused) {
            }
        }
        return jSONObjectMo7204j;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        return Integer.valueOf(this.f15092b);
    }

    /* JADX INFO: renamed from: b */
    private static String m11767b(String str) {
        try {
            return URLEncoder.encode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7194a(int i, InterfaceC4915s interfaceC4915s) {
        C4685i.m10824a();
        if (!TextUtils.isEmpty(C4685i.m10835e())) {
            super.mo7194a(i, interfaceC4915s);
        } else if (interfaceC4915s != null) {
            interfaceC4915s.onLoadFinish(i, Integer.valueOf(this.f15092b));
        }
    }
}
