package com.meizu.cloud.pushsdk.p1195d.p1201e.p1202a;

import com.meizu.cloud.pushsdk.p1195d.p1197b.p1198a.C16631b;
import com.meizu.cloud.pushsdk.p1195d.p1199c.C16640b;
import com.meizu.cloud.pushsdk.p1195d.p1201e.AbstractC16645a;
import com.meizu.cloud.pushsdk.p1195d.p1201e.C16647b;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.e.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16646a extends AbstractC16645a {

    /* JADX INFO: renamed from: n */
    public static final String f61995n = "a";

    /* JADX INFO: renamed from: o */
    public static ScheduledExecutorService f61996o;

    public C16646a(AbstractC16645a.a aVar) {
        super(aVar);
        C16631b.m72827a(this.f61979k);
        m72894c();
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1201e.AbstractC16645a
    /* JADX INFO: renamed from: a */
    public void mo72886a(final C16640b c16640b, final boolean z) {
        C16631b.m72828a(new Runnable() { // from class: com.meizu.cloud.pushsdk.d.e.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                C16646a.super.mo72886a(c16640b, z);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m72894c() {
        if (f61996o == null && this.f61977i) {
            C16651c.m72925b(f61995n, "Session checking has been resumed.", new Object[0]);
            final C16647b c16647b = this.f61972d;
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            f61996o = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            Runnable runnable = new Runnable() { // from class: com.meizu.cloud.pushsdk.d.e.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    c16647b.m72896b();
                }
            };
            long j = this.f61978j;
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(runnable, j, j, this.f61980l);
        }
    }
}
