package com.meishu.sdk.core.p1175ad.recycler;

/* JADX INFO: loaded from: classes5.dex */
public interface RecyclerAdMediaListener {
    default void onProgressUpdate(long j, long j2) {
    }

    void onVideoCompleted();

    void onVideoError();

    default void onVideoLoaded() {
    }

    void onVideoPause();

    void onVideoResume();

    void onVideoStart();
}
