package com.p1274qq.p1275e.ads.splash;

import com.p1274qq.p1275e.comm.util.AdError;

/* JADX INFO: loaded from: classes6.dex */
public interface SplashADListener {
    void onADClicked();

    void onADDismissed();

    void onADExposure();

    void onADLoaded(long j);

    void onADPresent();

    void onADTick(long j);

    void onNoAD(AdError adError);
}
