package com.smartdigimkt.p1368m4;

import android.text.TextUtils;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1367m3.C18241d;
import com.smartdigimkt.p1374n4.AbstractC18349d;
import com.smartdigimkt.p1374n4.C18347b;
import com.smartdigimkt.p1417u3.C19030i;
import com.smartdigimkt.p1417u3.C19040s;
import com.smartdigimkt.sdk.api.AdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m4.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18246d extends AbstractC18244b {

    /* JADX INFO: renamed from: j */
    public boolean f67807j;

    /* JADX INFO: renamed from: k */
    public final int f67808k;

    public C18246d(int i, ArrayList arrayList) {
        super(new C18347b(i, arrayList));
        this.f67808k = arrayList.size();
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final void mo76528a(int i, InterfaceC18021b interfaceC18021b) {
        AbstractC18349d abstractC18349d = this.f67801d;
        if (!TextUtils.isEmpty(abstractC18349d != null ? abstractC18349d.mo76539k() : "")) {
            super.mo76528a(0, interfaceC18021b);
        } else if (interfaceC18021b != null) {
            ((C19030i) interfaceC18021b).mo76495a(0, Integer.valueOf(this.f67808k));
        }
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final Object mo76527a(Object obj) {
        return Integer.valueOf(this.f67808k);
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final void mo76529a(AdError adError) {
        if (!this.f67807j || this.f67801d == null) {
            return;
        }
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
            String strMo76537i = this.f67801d.mo76537i();
            String strMo76539k = this.f67801d.mo76539k();
            C19040s.m77953a().m77954a(this.f67801d.mo76538j(), strMo76539k, string, strMo76537i, C18241d.m77299a(1001));
        } catch (Throwable unused2) {
        }
    }
}
