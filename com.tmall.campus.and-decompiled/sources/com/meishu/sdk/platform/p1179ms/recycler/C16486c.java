package com.meishu.sdk.platform.p1179ms.recycler;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.recycler.InterfaceC15928a;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.utils.C16099m;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.platform.p1179ms.AbstractC16477g;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.c */
/* JADX INFO: compiled from: MeishuAdNativeWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16486c extends AbstractC16477g<C16233f, RecyclerMixAdLoader, InterfaceC15928a> {

    /* JADX INFO: renamed from: b */
    public C16276v f61228b;

    /* JADX INFO: renamed from: c */
    public C16484a f61229c;

    public C16486c(RecyclerMixAdLoader recyclerMixAdLoader, C16233f c16233f) {
        super(recyclerMixAdLoader, c16233f);
        this.f61228b = new C16276v(recyclerMixAdLoader.getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        try {
            if (getLoaderListener() != 0) {
                ((InterfaceC15928a) getLoaderListener()).onAdLoaded(null);
            }
            this.f61229c = new C16484a(this, (InterfaceC15928a) getLoaderListener());
            boolean isVideoAutoPlay = ((RecyclerMixAdLoader) getAdLoader()).getIsVideoAutoPlay();
            if (AdSdk.isTestMode) {
                isVideoAutoPlay = ((C16233f) this.f61198a).f60712z;
            }
            boolean z = isVideoAutoPlay;
            C16276v c16276v = this.f61228b;
            C16233f c16233f = (C16233f) this.f61198a;
            C16484a c16484a = this.f61229c;
            boolean zIsShowDetail = ((RecyclerMixAdLoader) getAdLoader()).isShowDetail();
            float fM71931b = C16099m.m71931b(getContext(), ((RecyclerMixAdLoader) getAdLoader()).getAccept_ad_width().intValue());
            float fM71931b2 = C16099m.m71931b(getContext(), ((RecyclerMixAdLoader) getAdLoader()).getAccept_ad_height().intValue());
            c16276v.getClass();
            try {
                c16276v.f60870d = c16233f.getEventUrl();
            } catch (Exception e) {
                e.printStackTrace();
            }
            c16276v.m72166a(c16233f, (InterfaceC16228a) c16484a, true, zIsShowDetail, z, fM71931b, fM71931b2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
