package p007cj.mobile.p013jt.core.nativead;

import p007cj.mobile.p013jt.core.modle.AdError;

/* JADX INFO: loaded from: classes.dex */
public interface NativeAdEventListener {
    void onAdClicked();

    void onAdClose();

    void onAdExposed();

    void onShowError(AdError adError);
}
