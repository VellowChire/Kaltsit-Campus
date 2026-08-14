package com.meishu.sdk.platform.p1179ms.interstitial;

import com.meishu.sdk.core.p1175ad.interstitial.InterfaceC15919b;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.meishu_ad.interstitial.C16206b;
import com.meishu.sdk.meishu_ad.interstitial.C16207c;
import com.meishu.sdk.meishu_ad.interstitial.InterfaceC16205a;
import com.meishu.sdk.platform.p1179ms.C16466d;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.interstitial.a */
/* JADX INFO: compiled from: MeishuAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16478a implements InterfaceC16205a {

    /* JADX INFO: renamed from: a */
    public InterfaceC15919b f61199a;

    /* JADX INFO: renamed from: b */
    public C16479b f61200b;

    public C16478a(C16479b c16479b, InterfaceC15919b interfaceC15919b) {
        this.f61200b = c16479b;
        this.f61199a = interfaceC15919b;
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onADLoaded(C16207c c16207c) {
        C16207c c16207c2 = c16207c;
        InterfaceC15919b interfaceC15919b = this.f61199a;
        if (interfaceC15919b != null) {
            MeishuInterstitialAdAdapter meishuInterstitialAdAdapter = new MeishuInterstitialAdAdapter(c16207c2, interfaceC15919b);
            meishuInterstitialAdAdapter.setAdView(c16207c2.getAdView());
            this.f61199a.onAdReady(meishuInterstitialAdAdapter);
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onAdRenderFail(String str, int i) {
        if (((C16206b) this.f61200b.f61198a).getErrorUrl() != null) {
            C16063a0.m71819a(((C16206b) this.f61200b.f61198a).getErrorUrl()[0], Integer.valueOf(i), str);
        }
        InterfaceC15919b interfaceC15919b = this.f61199a;
        if (interfaceC15919b != null) {
            interfaceC15919b.onAdPlatformError(new C16466d(str, Integer.valueOf(i)));
            this.f61199a.onAdRenderFail(str, i);
        }
    }
}
