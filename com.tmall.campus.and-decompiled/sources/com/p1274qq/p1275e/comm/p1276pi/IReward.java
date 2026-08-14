package com.p1274qq.p1275e.comm.p1276pi;

import com.p1274qq.p1275e.ads.rewardvideo.ServerSideVerificationOptions;
import com.p1274qq.p1275e.comm.listeners.ADRewardListener;

/* JADX INFO: loaded from: classes6.dex */
public interface IReward {
    public static final String AD_VIEW = "adView";
    public static final String DEV_EXT = "devExt";

    void setRewardListener(ADRewardListener aDRewardListener);

    void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions);
}
