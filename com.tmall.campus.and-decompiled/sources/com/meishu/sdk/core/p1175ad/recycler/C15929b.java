package com.meishu.sdk.core.p1175ad.recycler;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.utils.AdErrorInfo;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.recycler.b */
/* JADX INFO: compiled from: RecyclerAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15929b implements InterfaceC15928a {

    /* JADX INFO: renamed from: a */
    public RecyclerAdEventListener f59790a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f59791b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f59792c;

    public C15929b(RecyclerMixAdLoader recyclerMixAdLoader, RecyclerAdEventListener recyclerAdEventListener) {
        this.f59790a = recyclerAdEventListener;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdClosed() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdError() {
        if (this.f59790a == null || this.f59792c || this.f59791b) {
            return;
        }
        this.f59791b = true;
        if (AdSdk.adConfig() == null) {
            this.f59790a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), "SDK IS NOT INITED ！"));
        } else {
            this.f59790a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), ErrorCodeUtil.AD_LOAD_ERROR_MSG));
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.InterfaceC15928a, com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdExposure() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public /* bridge */ /* synthetic */ void onAdLoaded(List<RecyclerAdData> list) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdPlatformError(AdPlatformError adPlatformError) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdReady(List<RecyclerAdData> list) {
        List<RecyclerAdData> list2 = list;
        RecyclerAdEventListener recyclerAdEventListener = this.f59790a;
        if (recyclerAdEventListener != null) {
            recyclerAdEventListener.onAdReady(list2);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.InterfaceC15928a, com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdRenderFail(String str, int i) {
        if (this.f59790a == null || this.f59791b || this.f59792c) {
            return;
        }
        this.f59792c = true;
        this.f59790a.onAdError(new AdErrorInfo(AdErrorInfo.RENDER_ERROR, i, str));
    }
}
