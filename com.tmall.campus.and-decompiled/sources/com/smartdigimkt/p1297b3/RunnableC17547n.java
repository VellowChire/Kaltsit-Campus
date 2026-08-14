package com.smartdigimkt.p1297b3;

import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18073b;

/* JADX INFO: renamed from: com.smartdigimkt.b3.n */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17547n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65128a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18074c f65129b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17549p f65130c;

    public RunnableC17547n(C17549p c17549p, String str, C18073b c18073b) {
        this.f65130c = c17549p;
        this.f65128a = str;
        this.f65129b = c18073b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17549p c17549p = this.f65130c;
        String str = c17549p.f65135a;
        synchronized (c17549p.f65139e) {
            try {
                C17549p c17549p2 = this.f65130c;
                c17549p2.getClass();
                long jM76514c = C17549p.m76514c();
                if (c17549p2.f65138d != jM76514c) {
                    c17549p2.f65137c.clear();
                    c17549p2.f65138d = jM76514c;
                }
                C17551r c17551r = (C17551r) this.f65130c.f65137c.get(this.f65128a);
                if (c17551r == null) {
                    c17551r = new C17551r();
                    this.f65130c.f65137c.put(this.f65128a, c17551r);
                }
                c17551r.m76519b(((C18073b) this.f65129b).f67010o0);
            } catch (Throwable th) {
                throw th;
            }
        }
        C17549p.m76512a(this.f65130c, 4, this.f65128a, this.f65129b);
    }
}
