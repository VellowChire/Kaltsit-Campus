package com.meishu.sdk.core.p1175ad.recycler;

/* JADX INFO: loaded from: classes5.dex */
public interface ExpressMediaListener {
    void onVideoCompleted();

    void onVideoError(int i, String str);

    void onVideoLoaded();

    void onVideoPause();

    void onVideoResume();

    void onVideoStart();
}
