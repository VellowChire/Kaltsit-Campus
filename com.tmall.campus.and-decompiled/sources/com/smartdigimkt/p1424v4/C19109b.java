package com.smartdigimkt.p1424v4;

import com.smartdigimkt.p1305c4.C17619f;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.api.AdError;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.v4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19109b implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19111d f70391a;

    public C19109b(C19111d c19111d) {
        this.f70391a = c19111d;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        this.f70391a.f70398c = false;
        C19111d c19111d = this.f70391a;
        c19111d.getClass();
        if (obj instanceof JSONObject) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                C19181a c19181a = c19111d.f70397b;
                if (!c19181a.f70662f) {
                    c19181a.m78141a(null, jSONObject);
                }
                C19181a c19181aM78112c = C19181a.m78112c(jSONObject);
                if (c19181aM78112c != null) {
                    c19181aM78112c.f70666h = System.currentTimeMillis();
                }
                C19202e.m78157a().m78165c(new RunnableC19110c(c19111d, jSONObject, c19181aM78112c));
                if (c19181aM78112c != null) {
                    c19111d.f70397b = c19181aM78112c;
                    C19111d.m78057f();
                    C17619f.m76584a().m76585a(C19229g.m78213f().m78225d());
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        this.f70391a.f70398c = false;
    }
}
