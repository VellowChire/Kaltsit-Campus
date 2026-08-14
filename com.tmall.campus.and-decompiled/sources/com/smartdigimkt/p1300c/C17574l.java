package com.smartdigimkt.p1300c;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.smartdigimkt.p1338h4.AbstractC18020a;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1374n4.AbstractC18349d;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19235a0;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.c.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C17574l extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final String f65207a;

    /* JADX INFO: renamed from: b */
    public final String f65208b;

    public C17574l(String str, String str2) {
        this.f65207a = str;
        this.f65208b = str2;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: a */
    public final String mo76531a() {
        return this.f65208b;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: b */
    public final JSONObject mo76532b() {
        JSONObject jSONObjectM77025a = AbstractC18020a.m77025a(187);
        try {
            jSONObjectM77025a.put("app_id", this.f65207a);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(String.valueOf(66), "UA_6.5.68");
                jSONObject.put(String.valueOf(67), "UA_6.5.68");
                jSONObject.put(String.valueOf(35), "UA_6.5.68");
                jSONObjectM77025a.put("nw_ver", jSONObject);
            } catch (Throwable unused) {
            }
            if (C19229g.m78213f().m78225d() != null) {
                String strM78228h = C19229g.m78213f().m78228h();
                if (!TextUtils.isEmpty(strM78228h)) {
                    jSONObjectM77025a.put("sy_id", strM78228h);
                }
                String strM78224c = C19229g.m78213f().m78224c();
                if (TextUtils.isEmpty(strM78224c)) {
                    C19229g c19229gM78213f = C19229g.m78213f();
                    String strM78229i = C19229g.m78213f().m78229i();
                    c19229gM78213f.f70890y = strM78229i;
                    AbstractC19261y.m78365a(c19229gM78213f.f70868c, C4570t.b.f11861g, C4570t.a.f11815C, strM78229i);
                    jSONObjectM77025a.put("bk_id", C19229g.m78213f().m78229i());
                } else {
                    jSONObjectM77025a.put("bk_id", strM78224c);
                }
                jSONObjectM77025a.put("deny", AbstractC19244h.m78295q(C19229g.m78213f().m78225d()));
                if (C19229g.m78213f().m78230j()) {
                    jSONObjectM77025a.put("is_test", 1);
                }
            }
            jSONObjectM77025a.putOpt(C4902f.f15214bk, 1);
            if (!TextUtils.isEmpty("")) {
                jSONObjectM77025a.put(C4902f.f15219bp, "");
            }
        } catch (JSONException unused2) {
        }
        return jSONObjectM77025a;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: c */
    public final int mo76533c() {
        return 187;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: e */
    public final Map mo76534e() {
        return super.mo76534e();
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: f */
    public final C18085c mo76535f() {
        String str = this.f65207a;
        C18085c c18085c = new C18085c();
        c18085c.f67094a = C4875g.f14990e;
        c18085c.f67095b = str;
        return c18085c;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: h */
    public final byte[] mo76536h() {
        return super.mo76536h();
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: i */
    public final String mo76537i() {
        try {
            HashMap map = new HashMap();
            String strM78249b = AbstractC19240d.m78249b(mo76532b().toString());
            String strM78249b2 = AbstractC19240d.m78249b(AbstractC18020a.m77026a(187, (List) null).toString());
            HashMap map2 = C17583u.m76551a().f65235d;
            map.put(C3719b.f5133m, strM78249b);
            map.put("cp2", strM78249b2);
            C17583u.m76551a().getClass();
            String strM76555b = C17583u.m76555b(map2);
            if (!TextUtils.isEmpty(strM76555b)) {
                map.put("cp3", AbstractC19240d.m78252e(strM76555b));
            }
            ArrayList<String> arrayList = new ArrayList(map.size());
            arrayList.addAll(map.keySet());
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            for (String str : arrayList) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(str);
                sb.append("=");
                sb.append(map.get(str));
            }
            map.put("sign", AbstractC19245i.m78313a(this.f65208b + sb.toString()));
            return new JSONObject((Map<?, ?>) map).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: j */
    public final int mo76538j() {
        return 1;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        return AbstractC19235a0.m78242a("kwwsv=22gvs0dsl0fq1phwulfvolqnv1frp2dsl2frqyhuvlrq2sj");
    }
}
