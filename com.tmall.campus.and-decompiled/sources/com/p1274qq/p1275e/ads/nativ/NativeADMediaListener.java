package com.p1274qq.p1275e.ads.nativ;

import com.p1274qq.p1275e.comm.util.AdError;

/* JADX INFO: loaded from: classes6.dex */
public interface NativeADMediaListener {
    void onVideoClicked();

    void onVideoCompleted();

    void onVideoError(AdError adError);

    void onVideoInit();

    void onVideoLoaded(int i);

    void onVideoLoading();

    void onVideoPause();

    void onVideoReady();

    void onVideoResume();

    void onVideoStart();

    void onVideoStop();
}
