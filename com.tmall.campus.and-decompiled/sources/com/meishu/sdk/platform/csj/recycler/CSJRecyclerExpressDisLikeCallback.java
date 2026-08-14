package com.meishu.sdk.platform.csj.recycler;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;

/* JADX INFO: loaded from: classes5.dex */
public class CSJRecyclerExpressDisLikeCallback implements TTAdDislike.DislikeInteractionCallback {

    /* JADX INFO: renamed from: ad */
    private TTNativeExpressAd f61134ad;
    private CSJTTAdNativeWrapper adNativeWrapper;
    private RecylcerAdInteractionListener recylcerAdInteractionListener;

    public CSJRecyclerExpressDisLikeCallback(CSJTTAdNativeWrapper cSJTTAdNativeWrapper, TTNativeExpressAd tTNativeExpressAd, RecylcerAdInteractionListener recylcerAdInteractionListener) {
        this.adNativeWrapper = cSJTTAdNativeWrapper;
        this.f61134ad = tTNativeExpressAd;
        this.recylcerAdInteractionListener = recylcerAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
    public void onCancel() {
    }

    public void onRefuse() {
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
    public void onSelected(int i, String str, boolean z) {
        try {
            CSJTTAdNativeWrapper cSJTTAdNativeWrapper = this.adNativeWrapper;
            if (cSJTTAdNativeWrapper != null && cSJTTAdNativeWrapper.getLoaderListener() != null) {
                this.adNativeWrapper.getLoaderListener().onAdClosed();
            }
            RecylcerAdInteractionListener recylcerAdInteractionListener = this.recylcerAdInteractionListener;
            if (recylcerAdInteractionListener != null) {
                recylcerAdInteractionListener.onAdClosed();
            }
            TTNativeExpressAd tTNativeExpressAd = this.f61134ad;
            if (tTNativeExpressAd != null) {
                View expressAdView = tTNativeExpressAd.getExpressAdView();
                if (expressAdView != null && expressAdView.getParent() != null && (expressAdView.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) expressAdView.getParent()).removeView(expressAdView);
                }
                this.f61134ad.destroy();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
    public void onShow() {
    }

    public void onSelected(int i, String str) {
        try {
            CSJTTAdNativeWrapper cSJTTAdNativeWrapper = this.adNativeWrapper;
            if (cSJTTAdNativeWrapper != null && cSJTTAdNativeWrapper.getLoaderListener() != null) {
                this.adNativeWrapper.getLoaderListener().onAdClosed();
            }
            RecylcerAdInteractionListener recylcerAdInteractionListener = this.recylcerAdInteractionListener;
            if (recylcerAdInteractionListener != null) {
                recylcerAdInteractionListener.onAdClosed();
            }
            TTNativeExpressAd tTNativeExpressAd = this.f61134ad;
            if (tTNativeExpressAd != null) {
                View expressAdView = tTNativeExpressAd.getExpressAdView();
                if (expressAdView != null && expressAdView.getParent() != null && (expressAdView.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) expressAdView.getParent()).removeView(expressAdView);
                }
                this.f61134ad.destroy();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
