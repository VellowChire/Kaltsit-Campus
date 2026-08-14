package com.smartdigimkt.p1374n4;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4591p;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1338h4.AbstractC18020a;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1349j3.C18107a;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18346a extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final String f68001a;

    /* JADX INFO: renamed from: b */
    public final String f68002b;

    /* JADX INFO: renamed from: c */
    public final String f68003c;

    /* JADX INFO: renamed from: d */
    public final String f68004d;

    public C18346a(C18016a c18016a) {
        this.f68001a = c18016a.f66596i;
        this.f68002b = c18016a.f66593f;
        this.f68003c = c18016a.f66588a;
        this.f68004d = c18016a.f66602o;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: b */
    public final JSONObject mo76532b() {
        JSONObject jSONObjectM77025a = AbstractC18020a.m77025a(34);
        try {
            jSONObjectM77025a.put("app_id", C19229g.m78213f().m78214a());
            jSONObjectM77025a.put(C4902f.f15217bn, this.f68003c);
            jSONObjectM77025a.put("session_id", C19229g.m78213f().m78223b(this.f68003c));
            String strM78228h = C19229g.m78213f().m78228h();
            if (!TextUtils.isEmpty(strM78228h)) {
                jSONObjectM77025a.put("sy_id", strM78228h);
            }
            jSONObjectM77025a.put("deny", AbstractC19244h.m78295q(C19229g.m78213f().m78225d()));
        } catch (Exception unused) {
        }
        return jSONObjectM77025a;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: c */
    public final int mo76533c() {
        return 34;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: i */
    public final String mo76537i() {
        HashMap map = new HashMap();
        String strM78249b = AbstractC19240d.m78249b(mo76532b().toString());
        String strM78249b2 = AbstractC19240d.m78249b(AbstractC18020a.m77026a(34, (List) null).toString());
        map.put("p", strM78249b);
        map.put(C4902f.f15121X, strM78249b2);
        map.put("request_id", this.f68002b);
        map.put(C4591p.a.f12161c, this.f68001a);
        return new JSONObject((Map<?, ?>) map).toString();
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: j */
    public final int mo76538j() {
        return 1;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        C18107a c18107a;
        if (!TextUtils.isEmpty(this.f68004d)) {
            return this.f68004d;
        }
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        String str = "";
        if (c19181aM78058a != null && (c18107a = c19181aM78058a.f70635F) != null) {
            str = c18107a.f67136a;
        }
        return TextUtils.isEmpty(str) ? "https://adx-bj.statisticslinks.com/request" : str;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: f */
    public final C18085c mo76535f() {
        C18085c c18085c = new C18085c();
        c18085c.f67094a = "request";
        return c18085c;
    }
}
