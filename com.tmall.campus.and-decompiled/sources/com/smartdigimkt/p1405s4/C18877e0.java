package com.smartdigimkt.p1405s4;

import java.lang.ref.ReferenceQueue;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.s4.e0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18877e0 {

    /* JADX INFO: renamed from: a */
    public final HashMap f68925a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final ReferenceQueue f68926b = new ReferenceQueue();

    /* JADX INFO: renamed from: a */
    public final synchronized Object m77668a(String str) {
        C18875d0 c18875d0;
        m77669a();
        c18875d0 = (C18875d0) this.f68925a.get(str);
        return c18875d0 != null ? c18875d0.get() : null;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m77672b(String str) {
        this.f68925a.remove(str);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m77671b() {
        this.f68925a.clear();
        m77669a();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77670a(Object obj, String str) {
        C18875d0 c18875d0;
        try {
            m77669a();
            if (obj != null && ((c18875d0 = (C18875d0) this.f68925a.get(str)) == null || c18875d0.get() != obj)) {
                this.f68925a.put(str, new C18875d0(str, obj, this.f68926b));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77669a() {
        C18875d0 c18875d0 = (C18875d0) this.f68926b.poll();
        while (c18875d0 != null) {
            C18875d0 c18875d02 = (C18875d0) this.f68925a.get(c18875d0.f68923a);
            if (c18875d02 != null && c18875d02.get() == 0) {
                this.f68925a.remove(c18875d0.f68923a);
            }
            c18875d0 = (C18875d0) this.f68926b.poll();
        }
    }
}
