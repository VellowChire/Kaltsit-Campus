package com.smartdigimkt.p1294b0;

import com.smartdigimkt.p1442y4.AbstractC19253q;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.b0.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17519a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17523e f65072a;

    public RunnableC17519a(C17523e c17523e) {
        this.f65072a = c17523e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strM78357c;
        C17523e c17523e = this.f65072a;
        synchronized (c17523e.f65083d) {
            strM78357c = C17523e.f65079g;
            if (c17523e.f65082c != null) {
                try {
                    File file = new File(c17523e.f65082c, "tracker_mapping.txt");
                    if (file.exists() && file.canRead()) {
                        strM78357c = AbstractC19253q.m78357c(file);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        c17523e.f65081b = strM78357c;
        C17523e c17523e2 = this.f65072a;
        c17523e2.m76499a(c17523e2.f65081b);
    }
}
