package p007cj.mobile.adsdk.lib.interf;

/* JADX INFO: loaded from: classes.dex */
public interface PtgVideoAdListener {
    void onVideoComplete();

    void onVideoError(int i, String str);

    void onVideoPause();

    void onVideoProgressUpdate(long j, long j2);

    void onVideoResume();

    void onVideoStart();
}
