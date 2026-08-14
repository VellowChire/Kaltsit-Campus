package com.smartdigimkt.p1368m4;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4913q;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1374n4.C18346a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m4.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18245c extends AbstractC18244b {
    public C18245c(C18016a c18016a) {
        super(new C18346a(c18016a));
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: b */
    public final void mo77309b(int i, Object obj) {
        if (obj == null) {
            m77305a(i, C4913q.f15307m, "Return Empty Ad.", AbstractC17996b.m77003a("10010", "Return Empty Ad."));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(obj.toString());
            if (TextUtils.isEmpty(jSONObject.optString("data"))) {
                m77305a(i, C4913q.f15308n, "Return Empty Ad.", AbstractC17996b.m77003a("10010", obj.toString()));
                return;
            }
            if (this.f67805h) {
                return;
            }
            this.f67805h = true;
            InterfaceC18021b interfaceC18021b = this.f67799b;
            if (interfaceC18021b != null) {
                interfaceC18021b.mo76495a(i, jSONObject);
            }
            m77307a(200, jSONObject);
        } catch (Throwable unused) {
            m77305a(i, C4913q.f15309o, "Return Empty Ad.", AbstractC17996b.m77003a("10010", obj.toString()));
        }
    }
}
