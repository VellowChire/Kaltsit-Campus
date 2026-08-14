package p007cj.mobile.p013jt.core.nativead;

import p007cj.mobile.p013jt.core.modle.AdError;

/* JADX INFO: loaded from: classes.dex */
public interface NativeVideoListener {
    void onVideoComplete();

    void onVideoError(AdError adError);

    void onVideoLoaded();

    void onVideoPause();

    void onVideoProgressUpdate(long j, long j2);

    void onVideoResume();

    void onVideoStart();
}
