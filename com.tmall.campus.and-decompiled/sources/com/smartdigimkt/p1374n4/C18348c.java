package com.smartdigimkt.p1374n4;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.smartdigimkt.p1311d3.C17722m;
import com.smartdigimkt.p1338h4.AbstractC18020a;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1373n3.C18345a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18348c extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public Map f68007a;

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: b */
    public final JSONObject mo76532b() {
        JSONObject jSONObjectM77025a = AbstractC18020a.m77025a(187);
        try {
            jSONObjectM77025a.put("app_id", C19229g.m78213f().m78214a());
            Map map = this.f68007a;
            if (map != null && !map.isEmpty()) {
                jSONObjectM77025a.put("cached", new JSONObject((Map<?, ?>) this.f68007a));
            }
            String strM78228h = C19229g.m78213f().m78228h();
            if (!TextUtils.isEmpty(strM78228h)) {
                jSONObjectM77025a.put("sy_id", strM78228h);
            }
            String strM78224c = C19229g.m78213f().m78224c();
            if (TextUtils.isEmpty(strM78224c)) {
                String strM78229i = C19229g.m78213f().m78229i();
                C19229g c19229gM78213f = C19229g.m78213f();
                c19229gM78213f.f70890y = strM78229i;
                AbstractC19261y.m78365a(c19229gM78213f.f70868c, C4570t.b.f11861g, C4570t.a.f11815C, strM78229i);
                jSONObjectM77025a.put("bk_id", strM78229i);
            } else {
                jSONObjectM77025a.put("bk_id", strM78224c);
            }
            jSONObjectM77025a.put("deny", AbstractC19244h.m78295q(C19229g.m78213f().m78225d()));
            if (C19229g.m78213f().m78230j()) {
                jSONObjectM77025a.put("is_test", 1);
            }
            C17722m.m76626b().getClass();
            jSONObjectM77025a.put("pil_offset", AbstractC19261y.m78362a(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", C4570t.a.f11817E, 0));
            try {
                JSONObject jSONObject = new JSONObject();
                C18345a.m77359a(C19229g.m78213f().m78225d()).m77360a(jSONObject);
                if (jSONObject.length() > 0) {
                    jSONObjectM77025a.put(C4902f.f15213bj, jSONObject.toString());
                }
            } catch (Throwable unused) {
            }
            jSONObjectM77025a.putOpt(C4902f.f15214bk, 1);
        } catch (Throwable unused2) {
        }
        return jSONObjectM77025a;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: c */
    public final int mo76533c() {
        return 187;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: d */
    public final List mo77362d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C4559i.ab.f11308a);
        return arrayList;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: j */
    public final int mo76538j() {
        return 1;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        C19229g.m78213f().getClass();
        return "https://adx-strategy-api-cn.statisticslinks.com/sdk/app_strategy";
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: f */
    public final C18085c mo76535f() {
        String strM78214a = C19229g.m78213f().m78214a();
        C18085c c18085c = new C18085c();
        c18085c.f67094a = C4875g.f14987b;
        c18085c.f67095b = strM78214a;
        return c18085c;
    }
}
