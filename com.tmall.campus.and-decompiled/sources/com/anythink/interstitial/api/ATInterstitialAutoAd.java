package com.anythink.interstitial.api;

import android.app.Activity;
import android.content.Context;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdRevenueListener;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.interstitial.p219a.C5291d;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ATInterstitialAutoAd {
    public static void init(Context context, String[] strArr, ATInterstitialAutoLoadListener aTInterstitialAutoLoadListener) {
        init(context, strArr, aTInterstitialAutoLoadListener, null);
    }

    public static void init(Context context, String[] strArr, ATInterstitialAutoLoadListener aTInterstitialAutoLoadListener, ATAdRequest aTAdRequest) {
        C5291d.m15882a().m15892a(context, strArr, aTInterstitialAutoLoadListener, aTAdRequest);
    }

    public static void addPlacementId(String... strArr) {
        addPlacementId(null, strArr);
    }

    public static void addPlacementId(ATAdRequest aTAdRequest, String... strArr) {
        C5291d.m15882a().m15893a(aTAdRequest, strArr);
    }

    public static void removePlacementId(String... strArr) {
        C5291d.m15882a();
        C5291d.m15886a(strArr);
    }

    public static void setLocalExtra(String str, Map<String, Object> map) {
        C5291d.m15882a();
        C5291d.m15885a(str, map);
    }

    public static void show(Activity activity, String str, ATInterstitialAutoEventListener aTInterstitialAutoEventListener) {
        show(activity, str, (ATShowConfig) null, aTInterstitialAutoEventListener);
    }

    @Deprecated
    public static void show(Activity activity, String str, String str2, ATInterstitialAutoEventListener aTInterstitialAutoEventListener) {
        show(activity, str, C5201o.m14638e(str2), aTInterstitialAutoEventListener);
    }

    public static void show(Activity activity, String str, ATShowConfig aTShowConfig, ATInterstitialAutoEventListener aTInterstitialAutoEventListener) {
        show(activity, str, aTShowConfig, aTInterstitialAutoEventListener, null);
    }

    public static void show(Activity activity, String str, ATShowConfig aTShowConfig, ATInterstitialAutoEventListener aTInterstitialAutoEventListener, ATAdRevenueListener aTAdRevenueListener) {
        C5291d.m15882a().m15891a(activity, str, aTShowConfig, aTInterstitialAutoEventListener, aTAdRevenueListener);
    }

    public static boolean isAdReady(String str) {
        return C5291d.m15882a().m15896b(str);
    }

    public static ATAdStatusInfo checkAdStatus(String str) {
        return C5291d.m15882a().m15897c(str);
    }

    public static List<ATAdInfo> checkValidAdCaches(String str) {
        C5291d.m15882a();
        return C5291d.m15888d(str);
    }

    public static void entryAdScenario(String str, String str2) {
        C5291d.m15882a();
        C5291d.m15884a(str, str2, null);
    }

    public static void entryAdScenario(String str, String str2, Map<String, Object> map) {
        C5291d.m15882a();
        C5291d.m15884a(str, str2, map);
    }

    public static void setNativeAdCustomRender(ATNativeAdCustomRender aTNativeAdCustomRender) {
        C5291d.m15882a().m15894a(aTNativeAdCustomRender);
    }

    public static void setAutoLoadListener(ATInterstitialAutoLoadListener aTInterstitialAutoLoadListener) {
        C5291d.m15882a().m15895a(aTInterstitialAutoLoadListener);
    }
}
