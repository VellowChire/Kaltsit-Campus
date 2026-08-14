package p007cj.mobile.p015wm.common;

import p007cj.mobile.p015wm.common.Iinterface.INativeExpressInterface;
import p007cj.mobile.p015wm.common.Iinterface.INativePotInterface;
import p007cj.mobile.p015wm.common.Iinterface.IRewordInterface;
import p007cj.mobile.p015wm.common.Iinterface.ISplashInterface;
import p007cj.mobile.p015wm.common.Iinterface.InterstitialInterface;

/* JADX INFO: loaded from: classes.dex */
public interface IAdLoader {
    void fetchInterstialAd(InterstitialInterface interstitialInterface);

    void fetchNativeExpressAd(INativeExpressInterface iNativeExpressInterface);

    void fetchNativePotAd(INativePotInterface iNativePotInterface);

    void fetchRewordVideoAd(IRewordInterface iRewordInterface);

    void fetchSplashAd(ISplashInterface iSplashInterface);
}
