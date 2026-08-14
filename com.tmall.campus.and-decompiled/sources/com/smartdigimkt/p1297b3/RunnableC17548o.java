package com.smartdigimkt.p1297b3;

import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18073b;

/* JADX INFO: renamed from: com.smartdigimkt.b3.o */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17548o implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65131a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18074c f65132b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17549p f65133c;

    public RunnableC17548o(C17549p c17549p, String str, C18073b c18073b) {
        this.f65133c = c17549p;
        this.f65131a = str;
        this.f65132b = c18073b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f65133c.f65139e) {
            try {
                C17549p c17549p = this.f65133c;
                String str = c17549p.f65135a;
                long jM76514c = C17549p.m76514c();
                if (c17549p.f65138d != jM76514c) {
                    c17549p.f65137c.clear();
                    c17549p.f65138d = jM76514c;
                }
                C17551r c17551r = (C17551r) this.f65133c.f65137c.get(this.f65131a);
                if (c17551r == null) {
                    c17551r = new C17551r();
                    this.f65133c.f65137c.put(this.f65131a, c17551r);
                }
                AbstractC18074c abstractC18074c = this.f65132b;
                if (abstractC18074c instanceof C18073b) {
                    c17551r.m76517a(((C18073b) abstractC18074c).f67010o0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C17549p.m76512a(this.f65133c, 6, this.f65131a, this.f65132b);
    }
}
