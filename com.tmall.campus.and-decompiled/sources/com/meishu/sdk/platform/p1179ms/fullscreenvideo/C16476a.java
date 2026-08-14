package com.meishu.sdk.platform.p1179ms.fullscreenvideo;

import com.meishu.sdk.core.loader.IAdLoadListener;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.FullScreenVideoAdLoader;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.InterfaceC15913c;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.platform.p1179ms.AbstractC16477g;
import com.meishu.sdk.platform.p1179ms.reward.AbstractC16505a;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.fullscreenvideo.a */
/* JADX INFO: compiled from: MeishuFullScreenVideoAdWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16476a extends AbstractC16477g<C16233f, FullScreenVideoAdLoader, InterfaceC15913c> {

    /* JADX INFO: renamed from: b */
    public C16276v f61197b;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.fullscreenvideo.a$a */
    /* JADX INFO: compiled from: MeishuFullScreenVideoAdWrapper.java */
    public class a extends AbstractC16505a {
        public a(C16476a c16476a, AbstractC16477g abstractC16477g, IAdLoadListener iAdLoadListener, C16233f c16233f) {
            super(abstractC16477g, iAdLoadListener, c16233f);
        }
    }

    public C16476a(FullScreenVideoAdLoader fullScreenVideoAdLoader, C16233f c16233f) {
        super(fullScreenVideoAdLoader, c16233f);
        this.f61197b = new C16276v(fullScreenVideoAdLoader.getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.meishu.sdk.core.loader.IAdLoadListener] */
    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        if (getLoaderListener() != 0) {
            ((InterfaceC15913c) getLoaderListener()).onAdLoaded(null);
        }
        ?? loaderListener = getLoaderListener();
        C16233f c16233f = (C16233f) this.f61198a;
        a aVar = new a(this, this, loaderListener, c16233f);
        C16276v c16276v = this.f61197b;
        FullScreenVideoAdLoader fullScreenVideoAdLoader = (FullScreenVideoAdLoader) getAdLoader();
        c16276v.getClass();
        try {
            c16276v.f60870d = c16233f.getEventUrl();
        } catch (Exception e) {
            e.printStackTrace();
        }
        c16276v.m72165a(c16233f, aVar, fullScreenVideoAdLoader);
    }
}
