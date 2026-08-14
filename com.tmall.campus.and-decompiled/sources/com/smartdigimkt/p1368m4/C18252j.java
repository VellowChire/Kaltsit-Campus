package com.smartdigimkt.p1368m4;

import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1367m3.C18241d;
import com.smartdigimkt.p1374n4.C18353h;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1417u3.C19040s;
import com.smartdigimkt.sdk.api.AdError;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.smartdigimkt.m4.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C18252j extends AbstractC18244b {

    /* JADX INFO: renamed from: j */
    public final JSONObject f67810j;

    public C18252j(int i, C18190a c18190a, String str) {
        C18353h c18353h = new C18353h(i, c18190a, str);
        super(c18353h);
        this.f67810j = c18353h.f68016b;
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
            String string = jSONObject.toString();
            JSONObject jSONObject2 = this.f67810j;
            String string2 = jSONObject2 != null ? jSONObject2.toString() : "";
            String strMo76539k = this.f67801d.mo76539k();
            C19040s.m77953a().m77954a(this.f67801d.mo76538j(), strMo76539k, string, string2, C18241d.m77299a(1000));
            AbstractC19029h.m77937a(Common.tkStr, adError.getCode(), adError.getMessage(), strMo76539k, "", "1", "");
        } catch (Throwable unused2) {
        }
    }
}
