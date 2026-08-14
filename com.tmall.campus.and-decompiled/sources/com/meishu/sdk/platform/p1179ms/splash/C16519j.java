package com.meishu.sdk.platform.p1179ms.splash;

import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.j */
/* JADX INFO: compiled from: SplashAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16519j extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f61492a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16516g f61493b;

    public C16519j(C16516g c16516g, long j) {
        this.f61493b = c16516g;
        this.f61492a = j;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        InterfaceC15938d interfaceC15938d = this.f61493b.f61475b;
        if (interfaceC15938d != null) {
            interfaceC15938d.onAdTick(this.f61492a);
        }
    }
}
