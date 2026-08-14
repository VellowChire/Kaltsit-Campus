package com.smartdigimkt.p1368m4;

import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1367m3.C18241d;
import com.smartdigimkt.p1374n4.C18356k;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1417u3.C19040s;
import com.smartdigimkt.sdk.api.AdError;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.smartdigimkt.m4.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18255m extends AbstractC18244b {
    public C18255m(int i, AbstractC18079h abstractC18079h, String str, LinkedHashMap linkedHashMap) {
        super(new C18356k(i, abstractC18079h, str, linkedHashMap));
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final void mo76529a(AdError adError) {
        try {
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
            JSONObject jSONObject2 = ((C18356k) this.f67801d).f68023a;
            String string = jSONObject.toString();
            String string2 = jSONObject2 != null ? jSONObject2.toString() : "";
            String strMo76539k = this.f67801d.mo76539k();
            C19040s.m77953a().m77954a(this.f67801d.mo76538j(), strMo76539k, string, string2, C18241d.m77299a(1000));
            AbstractC19029h.m77937a(Common.tkStr, adError.getCode(), adError.getMessage(), strMo76539k, "", "1", "");
        } catch (Throwable unused2) {
        }
    }
}
