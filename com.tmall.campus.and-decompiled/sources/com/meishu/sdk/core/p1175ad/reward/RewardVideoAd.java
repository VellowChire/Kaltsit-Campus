package com.meishu.sdk.core.p1175ad.reward;

import android.app.Activity;
import com.meishu.sdk.core.p1175ad.IAd;

/* JADX INFO: loaded from: classes5.dex */
public interface RewardVideoAd extends IAd {
    void destroy();

    void setMediaListener(RewardAdMediaListener rewardAdMediaListener);

    void showAd();

    void showAd(Activity activity);
}
