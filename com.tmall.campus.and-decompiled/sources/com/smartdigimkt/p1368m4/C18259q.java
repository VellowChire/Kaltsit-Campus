package com.smartdigimkt.p1368m4;

import com.smartdigimkt.p1367m3.C18241d;
import com.smartdigimkt.p1374n4.AbstractC18349d;
import com.smartdigimkt.p1374n4.C18360o;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1417u3.C19040s;
import com.smartdigimkt.sdk.api.AdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.smartdigimkt.m4.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C18259q extends AbstractC18244b {

    /* JADX INFO: renamed from: j */
    public final List f67815j;

    public C18259q(int i, ArrayList arrayList) {
        super(new C18360o(i, arrayList));
        this.f67815j = arrayList;
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final void mo76529a(AdError adError) {
        JSONObject jSONObject = new JSONObject();
        Map mapMo76534e = this.f67801d.mo76534e();
        if (mapMo76534e != null) {
            try {
                HashMap map = (HashMap) mapMo76534e;
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
            } catch (Exception unused) {
            }
        }
        try {
            String string = jSONObject.toString();
            AbstractC18349d abstractC18349d = this.f67801d;
            ((C18360o) abstractC18349d).f68034d = true;
            String strMo76537i = abstractC18349d.mo76537i();
            AbstractC18349d abstractC18349d2 = this.f67801d;
            ((C18360o) abstractC18349d2).f68034d = false;
            String strMo76539k = abstractC18349d2.mo76539k();
            C19040s.m77953a().m77954a(this.f67801d.mo76538j(), strMo76539k, string, strMo76537i, C18241d.m77299a(1000));
        } catch (Throwable unused2) {
        }
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final boolean mo77308a() {
        return true;
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: b */
    public final void mo76530b(AdError adError) {
        List list = this.f67815j;
        AbstractC19029h.m77937a(Common.tkStr, adError.getCode(), adError.getMessage(), this.f67801d.mo76539k(), (String) null, String.valueOf(list != null ? list.size() : 1), String.valueOf(0));
    }
}
