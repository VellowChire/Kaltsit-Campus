package com.meishu.sdk.core.loader;

/* JADX INFO: loaded from: classes5.dex */
public interface IAdLoadListener<T> {
    void onAdClosed();

    void onAdError();

    void onAdExposure();

    void onAdLoaded(T t);

    void onAdPlatformError(AdPlatformError adPlatformError);

    void onAdReady(T t);

    void onAdRenderFail(String str, int i);
}
