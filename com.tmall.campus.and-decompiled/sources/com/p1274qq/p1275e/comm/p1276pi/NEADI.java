package com.p1274qq.p1275e.comm.p1276pi;

import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.rewardvideo.ServerSideVerificationOptions;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;

/* JADX INFO: loaded from: classes6.dex */
public interface NEADI extends IBiddingLoss {
    String getAdNetWorkName();

    void loadAd(int i);

    void loadAd(int i, LoadAdParams loadAdParams);

    void setMaxVideoDuration(int i);

    void setMinVideoDuration(int i);

    void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions);

    void setVideoOption(VideoOption videoOption);
}
