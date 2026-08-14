package com.meishu.sdk.platform.p1179ms.splash;

import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.meishu_ad.splash.C16265d;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.i */
/* JADX INFO: compiled from: SplashAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16518i extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16516g f61491a;

    public C16518i(C16516g c16516g) {
        this.f61491a = c16516g;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            C16516g c16516g = this.f61491a;
            InterfaceC15938d interfaceC15938d = c16516g.f61475b;
            if (interfaceC15938d != null) {
                interfaceC15938d.onAdTimeOver(c16516g.f61477d);
            }
            if (this.f61491a.f61477d.getSplashFinishingTouchListener() != null) {
                C16516g c16516g2 = this.f61491a;
                if (c16516g2.f61481h) {
                    c16516g2.f61477d.getSplashFinishingTouchListener().m71662a(false);
                } else if (c16516g2.f61476c != null) {
                    c16516g2.f61477d.getSplashFinishingTouchListener().m71662a(((C16265d) this.f61491a.f61476c.f61198a).f60825H == 1);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
