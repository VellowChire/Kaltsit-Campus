package p007cj.mobile.p015wm.common.Ibase;

/* JADX INFO: loaded from: classes.dex */
public interface XAdBaseListener {
    void onAdDownloadFail(String str);

    void onAdDownloadSuccess();

    void onAdRequest();

    void onClick();

    void onExposure();

    void onNoAd(String str);
}
