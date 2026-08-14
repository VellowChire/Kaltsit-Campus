package com.smartdigimkt.p1424v4;

import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1368m4.C18251i;
import com.smartdigimkt.p1368m4.C18256n;
import com.smartdigimkt.p1374n4.C18357l;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.v4.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C19124q {

    /* JADX INFO: renamed from: b */
    public final Object f70442b = new Object();

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f70441a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final void m78074a(C18357l c18357l, C19122o c19122o) {
        String str = c18357l.f68026a;
        synchronized (this.f70442b) {
            try {
                C18256n c18256n = (C18256n) this.f70441a.get(c18357l.f68026a);
                if (c18256n != null) {
                    c18256n.m77312a((InterfaceC18021b) c19122o);
                    return;
                }
                C18256n c18256n2 = new C18256n(c18357l);
                this.f70441a.put(str, c18256n2);
                c18256n2.m77312a((InterfaceC18021b) new C19123p(str, c19122o, this.f70441a));
                c18256n2.mo76528a(0, (InterfaceC18021b) new C18251i(c18256n2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
