package com.smartdigimkt.p1368m4;

import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1374n4.AbstractC18349d;
import com.smartdigimkt.p1374n4.C18357l;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.api.AdError;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.smartdigimkt.m4.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18256n extends AbstractC18244b {

    /* JADX INFO: renamed from: j */
    public volatile CopyOnWriteArraySet f67813j;

    /* JADX INFO: renamed from: k */
    public final Object f67814k;

    public C18256n(C18357l c18357l) {
        super(c18357l);
        this.f67814k = new Object();
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final Object mo76527a(Object obj) {
        try {
            AbstractC18349d abstractC18349d = this.f67801d;
            AbstractC19029h.m77913a(this.f67806i, System.currentTimeMillis(), "placement", abstractC18349d instanceof C18357l ? ((C18357l) abstractC18349d).f68026a : "");
        } catch (Throwable unused) {
        }
        return obj;
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: b */
    public final boolean mo77310b() {
        return true;
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: b */
    public final void mo76530b(AdError adError) {
        String code = adError.getCode();
        String message = adError.getMessage();
        AbstractC18349d abstractC18349d = this.f67801d;
        String strMo76539k = abstractC18349d != null ? abstractC18349d.mo76539k() : "";
        AbstractC18349d abstractC18349d2 = this.f67801d;
        AbstractC19029h.m77937a("placement", code, message, strMo76539k, abstractC18349d2 instanceof C18357l ? ((C18357l) abstractC18349d2).f68026a : "", "", "");
    }

    /* JADX INFO: renamed from: a */
    public final void m77312a(InterfaceC18021b interfaceC18021b) {
        synchronized (this.f67814k) {
            try {
                if (this.f67813j == null) {
                    this.f67813j = new CopyOnWriteArraySet();
                }
                this.f67813j.add(interfaceC18021b);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
