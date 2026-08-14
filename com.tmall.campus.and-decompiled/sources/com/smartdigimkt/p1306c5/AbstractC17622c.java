package com.smartdigimkt.p1306c5;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1411t3.C18969g;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1424v4.C19120m;
import com.smartdigimkt.p1430w4.C19185e;

/* JADX INFO: renamed from: com.smartdigimkt.c5.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17622c {

    /* JADX INFO: renamed from: a */
    public AbstractC17622c f65343a;

    /* JADX INFO: renamed from: b */
    public C17621b f65344b;

    /* JADX INFO: renamed from: a */
    public final void m76589a(C17620a c17620a) {
        synchronized (this) {
            try {
                if (this.f65344b != null) {
                    C18969g.m77886a().mo77881a(this.f65344b);
                    this.f65344b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC17622c abstractC17622c = this.f65343a;
        if (abstractC17622c != null) {
            abstractC17622c.m76591c(c17620a);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo76590b(C17620a c17620a);

    /* JADX INFO: renamed from: c */
    public final void m76591c(C17620a c17620a) {
        try {
            if (c17620a.f65336q != null) {
                m76592d(c17620a);
                return;
            }
            boolean zMo76590b = mo76590b(c17620a);
            if (c17620a.f65336q != null) {
                m76592d(c17620a);
                return;
            }
            if (zMo76590b) {
                m76589a(c17620a);
                return;
            }
            synchronized (this) {
                try {
                    if (this.f65344b != null) {
                        C18969g.m77886a().mo77881a(this.f65344b);
                    }
                    this.f65344b = new C17621b(this, c17620a, this.f65343a);
                    C18969g.m77886a().f70062a.mo77882a(this.f65344b, 300000L);
                } finally {
                }
            }
        } catch (Throwable th) {
            c17620a.m76588a(AbstractC17996b.m77003a(C4691b.f13854i, "load ad with an error." + th));
            m76592d(c17620a);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m76592d(C17620a c17620a) {
        if (c17620a.f65325f.get()) {
            return;
        }
        c17620a.f65325f.set(true);
        synchronized (this) {
            try {
                if (this.f65344b != null) {
                    C18969g.m77886a().mo77881a(this.f65344b);
                    this.f65344b = null;
                }
                C18969g.m77886a().mo77881a(c17620a.f65329j);
            } finally {
            }
        }
        System.currentTimeMillis();
        InterfaceC17505o interfaceC17505o = c17620a.f65323d;
        if (interfaceC17505o != null) {
            interfaceC17505o.onAdLoadFail(c17620a.f65336q);
        }
        C18238a c18238a = c17620a.f65338s;
        C17995a c17995a = c17620a.f65336q;
        try {
            C18240c c18240c = new C18240c("", null);
            c18240c.f67763a = "3000001";
            if (c18238a != null) {
                c18240c.m77298a(c18238a);
                C19185e c19185eM78071a = C19120m.m78070a().m78071a(c18238a.f67705a);
                c18240c.f67771i = c19185eM78071a != null ? c19185eM78071a.f70700C : "";
            }
            if (c17995a != null) {
                c18240c.f67774l = c17995a.getErrorInfo();
                c18240c.f67775m = c17995a.getCode();
            }
            AbstractC19029h.m77931a(c18240c);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m76593e(C17620a c17620a) {
        if (c17620a.f65325f.get()) {
            return;
        }
        c17620a.f65325f.set(true);
        synchronized (this) {
            try {
                if (this.f65344b != null) {
                    C18969g.m77886a().mo77881a(this.f65344b);
                    this.f65344b = null;
                }
                C18969g.m77886a().mo77881a(c17620a.f65329j);
            } catch (Throwable th) {
                throw th;
            }
        }
        System.currentTimeMillis();
        C17623d c17623d = c17620a.f65337r;
        InterfaceC17505o interfaceC17505o = c17620a.f65323d;
        if (interfaceC17505o != null) {
            interfaceC17505o.onAdLoaded(c17623d.f65345a);
        }
    }
}
