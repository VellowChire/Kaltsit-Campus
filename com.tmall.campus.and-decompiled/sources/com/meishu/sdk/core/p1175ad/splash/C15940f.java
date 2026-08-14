package com.meishu.sdk.core.p1175ad.splash;

import com.meishu.sdk.core.loader.C15974b;
import com.meishu.sdk.core.loader.InterfaceC15986d;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.splash.f */
/* JADX INFO: compiled from: SplashAdListenerProxy.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15940f extends C15974b<ISplashAd, InterfaceC15938d> implements InterfaceC15938d {
    public C15940f(InterfaceC15986d interfaceC15986d, InterfaceC15938d interfaceC15938d) {
        super(interfaceC15986d, interfaceC15938d);
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d
    public void onAdPresent(ISplashAd iSplashAd) {
        K k = this.f59880b;
        if (k != 0) {
            ((InterfaceC15938d) k).onAdPresent(iSplashAd);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d
    public void onAdSkip(ISplashAd iSplashAd) {
        K k = this.f59880b;
        if (k != 0) {
            ((InterfaceC15938d) k).onAdSkip(iSplashAd);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d
    public void onAdTick(long j) {
        K k = this.f59880b;
        if (k != 0) {
            ((InterfaceC15938d) k).onAdTick(j);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d
    public void onAdTimeOver(ISplashAd iSplashAd) {
        K k = this.f59880b;
        if (k != 0) {
            ((InterfaceC15938d) k).onAdTimeOver(iSplashAd);
        }
    }
}
