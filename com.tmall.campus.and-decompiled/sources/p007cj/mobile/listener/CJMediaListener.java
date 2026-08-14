package p007cj.mobile.listener;

/* JADX INFO: loaded from: classes.dex */
public interface CJMediaListener {
    void onVideoClicked();

    void onVideoCompleted();

    void onVideoError(String str, String str2);

    void onVideoInit();

    void onVideoLoaded(int i);

    void onVideoLoading();

    void onVideoPause();

    void onVideoReady();

    void onVideoResume();

    void onVideoStart();

    void onVideoStop();
}
