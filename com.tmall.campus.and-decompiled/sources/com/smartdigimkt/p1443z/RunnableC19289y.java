package com.smartdigimkt.p1443z;

import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.smartdigimkt.z.y */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19289y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ExecutorService f71106a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC19290z f71107b;

    public RunnableC19289y(RunnableC19290z runnableC19290z, ExecutorService executorService) {
        this.f71107b = runnableC19290z;
        this.f71106a = executorService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C19264a0 c19264a0M78371a = AbstractC19266b0.m78371a(C18479n.m77464a().m77471b(4, AbstractC19245i.m78314b(this.f71107b.f71108a.f66777i)));
            if (c19264a0M78371a != null) {
                AbstractC18074c abstractC18074c = this.f71107b.f71108a;
                abstractC18074c.f66749K = c19264a0M78371a.f71044a;
                abstractC18074c.f66750L = c19264a0M78371a.f71045b;
            }
        } catch (Throwable unused) {
        }
        try {
            synchronized (this.f71106a) {
                this.f71106a.notifyAll();
            }
        } catch (Throwable unused2) {
        }
    }
}
