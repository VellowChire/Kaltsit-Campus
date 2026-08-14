package p007cj.mobile.p010ad.supply.interstitial;

/* JADX INFO: loaded from: classes.dex */
public interface InterstitialListener {
    void onClick(int i, String str);

    void onClose();

    void onError(String str, String str2);

    void onLoad();

    void onShow(int i, String str);
}
