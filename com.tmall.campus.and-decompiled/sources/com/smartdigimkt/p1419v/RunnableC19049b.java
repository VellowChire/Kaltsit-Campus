package com.smartdigimkt.p1419v;

import com.smartdigimkt.p1396r1.C18692p;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.v.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19049b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70245a = "1";

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18692p f70246b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19053d f70247c;

    public RunnableC19049b(C19053d c19053d, C18692p c18692p) {
        this.f70247c = c19053d;
        this.f70246b = c18692p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f70247c) {
            try {
                List list = (List) this.f70247c.f70253a.get(this.f70245a);
                if (list != null) {
                    list.remove(this.f70246b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
