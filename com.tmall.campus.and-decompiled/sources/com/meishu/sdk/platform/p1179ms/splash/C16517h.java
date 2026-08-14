package com.meishu.sdk.platform.p1179ms.splash;

import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.h */
/* JADX INFO: compiled from: SplashAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16517h extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16516g f61490a;

    public C16517h(C16516g c16516g) {
        this.f61490a = c16516g;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            C16516g c16516g = this.f61490a;
            InterfaceC15938d interfaceC15938d = c16516g.f61475b;
            if (interfaceC15938d != null) {
                interfaceC15938d.onAdSkip(c16516g.f61477d);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
