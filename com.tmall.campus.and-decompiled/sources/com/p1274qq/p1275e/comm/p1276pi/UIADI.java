package com.p1274qq.p1275e.comm.p1276pi;

import android.app.Activity;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.rewardvideo.ServerSideVerificationOptions;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;

/* JADX INFO: loaded from: classes6.dex */
public interface UIADI extends LADI {
    void close();

    void destroy();

    String getAdNetWorkName();

    int getAdPatternType();

    int getVideoDuration();

    void loadAd();

    void loadFullScreenAD();

    void setLoadAdParams(LoadAdParams loadAdParams);

    void setMaxVideoDuration(int i);

    void setMinVideoDuration(int i);

    void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions);

    void setVideoOption(VideoOption videoOption);

    void show();

    void show(Activity activity);

    void showFullScreenAD(Activity activity);
}
