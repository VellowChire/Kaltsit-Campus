package p007cj.mobile.p015wm.common.Ilistener;

import p007cj.mobile.p015wm.common.Ibase.XAdBaseListener;

/* JADX INFO: loaded from: classes.dex */
public interface XAdSplashListener extends XAdBaseListener {
    void onAdDismissed();

    void onAdZoomOut();

    void onAdZoomOutClick();

    void onAdZoomOutDismissed();

    void onExposureFailed(String str);
}
