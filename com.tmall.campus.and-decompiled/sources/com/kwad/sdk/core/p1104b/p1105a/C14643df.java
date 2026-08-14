package com.kwad.sdk.core.p1104b.p1105a;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.p890ad.splashscreen.SplashPreloadManager;
import com.kwad.components.p890ad.splashscreen.local.C13502a;
import com.kwad.components.p890ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.components.p890ad.splashscreen.monitor.SplashMonitorInfo;
import com.kwad.components.p890ad.splashscreen.monitor.SplashWebMonitorInfo;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.df */
/* JADX INFO: loaded from: classes5.dex */
public final class C14643df {
    @InvokeBy(invokerClass = C14757hl.class, methodId = "registerHolder")
    /* JADX INFO: renamed from: LS */
    public static void m67417LS() {
        C14757hl.m67636LT().put(SplashSkipViewModel.class, new C14892ml());
        C14757hl.m67636LT().put(SplashWebMonitorInfo.class, new C14895mo());
        C14757hl.m67636LT().put(SplashPreloadManager.PreLoadItem.class, new C14838kl());
        C14757hl.m67636LT().put(SplashMonitorInfo.class, new C14888mh());
        C14757hl.m67636LT().put(C13502a.class, new C14887mg());
    }
}
