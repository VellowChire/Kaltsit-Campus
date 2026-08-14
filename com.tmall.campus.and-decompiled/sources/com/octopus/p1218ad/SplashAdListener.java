package com.octopus.p1218ad;

/* JADX INFO: loaded from: classes6.dex */
public interface SplashAdListener {
    void onAdCacheLoaded(boolean z);

    void onAdClicked();

    void onAdClosed();

    void onAdFailedToLoad(int i);

    void onAdLoaded();

    void onAdShown();

    void onAdTick(long j);
}
