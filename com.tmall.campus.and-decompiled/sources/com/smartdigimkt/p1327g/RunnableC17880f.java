package com.smartdigimkt.p1327g;

import com.smartdigimkt.p1331g3.C17983g;

/* JADX INFO: renamed from: com.smartdigimkt.g.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17880f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f66101a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17889o f66102b;

    public RunnableC17880f(C17889o c17889o, C17892r c17892r) {
        this.f66102b = c17889o;
        this.f66101a = c17892r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17889o c17889o = this.f66102b;
        C17983g c17983g = c17889o.f66122b;
        if (c17983g != null) {
            try {
                c17983g.m76966a(C17889o.m76849a(c17889o, this.f66101a));
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
