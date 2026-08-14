package com.smartdigimkt.p1329g1;

import android.content.Context;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1297b3.AbstractC17545l;
import com.smartdigimkt.p1297b3.C17539f;
import com.smartdigimkt.p1297b3.RunnableC17535b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1323f1.C17853g;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17993q;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.AdError;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.g1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17937b implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18016a f66423a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC17943h f66424b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17853g f66425c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17944i f66426d;

    public C17937b(C17944i c17944i, C18016a c18016a, InterfaceC17943h interfaceC17943h, C17853g c17853g) {
        this.f66426d = c17944i;
        this.f66423a = c18016a;
        this.f66424b = interfaceC17943h;
        this.f66425c = c17853g;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        C18073b c18073bM76511a;
        try {
            C18016a c18016a = this.f66423a;
            c18073bM76511a = AbstractC17545l.m76511a(c18016a.f66596i, (JSONObject) obj, "", c18016a.f66597j, false);
        } catch (Exception unused) {
            c18073bM76511a = null;
        }
        if (c18073bM76511a == null) {
            InterfaceC17943h interfaceC17943h = this.f66424b;
            if (interfaceC17943h != null) {
                interfaceC17943h.mo76827a(null, new C17633f(C4691b.f13854i, obj != null ? obj.toString() : "No Ad Return."));
                return;
            }
            return;
        }
        C18016a c18016a2 = this.f66423a;
        c18073bM76511a.f67014s0 = c18016a2.f66601n;
        this.f66426d.m76927a(c18073bM76511a, c18016a2);
        C17539f c17539fM76507a = C17539f.m76507a();
        Context context = this.f66426d.f66442a;
        C18016a c18016a3 = this.f66423a;
        String str = c18016a3.f66588a;
        String str2 = c18016a3.f66592e;
        String str3 = c18016a3.f66596i;
        String string = obj.toString();
        if (c17539fM76507a.f65115a == null) {
            c17539fM76507a.f65115a = C17993q.m76996a(C17980d.m76955a(context.getApplicationContext()));
        }
        C19202e.m78157a().m78165c(new RunnableC17535b(c17539fM76507a, str, str2, str3, string));
        InterfaceC17943h interfaceC17943h2 = this.f66424b;
        if (interfaceC17943h2 != null) {
            interfaceC17943h2.mo76828b(c18073bM76511a);
        }
        this.f66426d.m76928a(c18073bM76511a, this.f66423a, this.f66425c, this.f66424b);
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        InterfaceC17943h interfaceC17943h = this.f66424b;
        if (interfaceC17943h != null) {
            interfaceC17943h.mo76827a(null, new C17633f(C4691b.f13854i, str));
        }
    }
}
