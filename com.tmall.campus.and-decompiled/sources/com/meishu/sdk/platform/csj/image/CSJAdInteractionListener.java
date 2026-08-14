package com.meishu.sdk.platform.csj.image;

import android.view.View;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.meishu.sdk.core.p1175ad.image.InterfaceC15915a;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: loaded from: classes5.dex */
public class CSJAdInteractionListener implements TTNativeAd.AdInteractionListener {
    private static final String TAG = "CSJAdInteractionListene";
    private CSJImageAdDataAdapter csjNativeAdDataAdapter;
    private InterfaceC15915a meishuInteractionListener;

    public CSJAdInteractionListener(CSJImageAdDataAdapter cSJImageAdDataAdapter, InterfaceC15915a interfaceC15915a) {
        this.csjNativeAdDataAdapter = cSJImageAdDataAdapter;
        this.meishuInteractionListener = interfaceC15915a;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
    public void onAdClicked(View view, TTNativeAd tTNativeAd) {
        this.meishuInteractionListener.onAdClicked();
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
    public void onAdCreativeClick(View view, TTNativeAd tTNativeAd) {
        LogUtil.m71801d(TAG, "onAdCreativeClick: 创意被点击");
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
    public void onAdShow(TTNativeAd tTNativeAd) {
        if (this.csjNativeAdDataAdapter.getAdListener() != null) {
            this.csjNativeAdDataAdapter.getAdListener().onAdExposure();
        }
    }
}
