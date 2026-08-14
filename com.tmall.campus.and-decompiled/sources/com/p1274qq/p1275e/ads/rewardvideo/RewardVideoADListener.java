package com.p1274qq.p1275e.ads.rewardvideo;

import com.p1274qq.p1275e.comm.util.AdError;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface RewardVideoADListener {
    void onADClick();

    void onADClose();

    void onADExpose();

    void onADLoad();

    void onADShow();

    void onError(AdError adError);

    void onReward(Map<String, Object> map);

    void onVideoCached();

    void onVideoComplete();
}
