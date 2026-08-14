package com.ubix.ssp.open.nativee;

import com.ubix.ssp.open.AdError;

/* JADX INFO: loaded from: classes7.dex */
public interface UBiXVideoInteractionListener {
    void onVideoCached();

    void onVideoClicked();

    void onVideoComplete();

    void onVideoError(AdError adError);

    void onVideoLoading();

    void onVideoPause();

    void onVideoProgressUpdate(long j, long j2);

    void onVideoResume();

    void onVideoStart();
}
