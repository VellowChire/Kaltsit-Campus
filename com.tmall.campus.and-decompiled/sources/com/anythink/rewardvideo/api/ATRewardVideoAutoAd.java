package com.anythink.rewardvideo.api;

import android.app.Activity;
import android.content.Context;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdRevenueListener;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.rewardvideo.p227a.C5580c;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ATRewardVideoAutoAd {
    public static void init(Context context, String[] strArr, ATRewardVideoAutoLoadListener aTRewardVideoAutoLoadListener) {
        init(context, strArr, aTRewardVideoAutoLoadListener, null);
    }

    public static void init(Context context, String[] strArr, ATRewardVideoAutoLoadListener aTRewardVideoAutoLoadListener, ATAdRequest aTAdRequest) {
        C5580c.m17174a().m17183a(context, strArr, aTRewardVideoAutoLoadListener, aTAdRequest);
    }

    public static void addPlacementId(String... strArr) {
        addPlacementId(null, strArr);
    }

    public static void addPlacementId(ATAdRequest aTAdRequest, String... strArr) {
        C5580c.m17174a().m17184a(aTAdRequest, strArr);
    }

    public static void removePlacementId(String... strArr) {
        C5580c.m17174a();
        C5580c.m17178a(strArr);
    }

    public static void setLocalExtra(String str, Map<String, Object> map) {
        C5580c.m17174a();
        C5580c.m17177a(str, map);
    }

    public static void show(Activity activity, String str, ATRewardVideoAutoEventListener aTRewardVideoAutoEventListener) {
        show(activity, str, "", aTRewardVideoAutoEventListener);
    }

    @Deprecated
    public static void show(Activity activity, String str, String str2, ATRewardVideoAutoEventListener aTRewardVideoAutoEventListener) {
        show(activity, str, C5201o.m14638e(str2), aTRewardVideoAutoEventListener);
    }

    public static void show(Activity activity, String str, ATShowConfig aTShowConfig, ATRewardVideoAutoEventListener aTRewardVideoAutoEventListener) {
        show(activity, str, aTShowConfig, aTRewardVideoAutoEventListener, null);
    }

    public static void show(Activity activity, String str, ATShowConfig aTShowConfig, ATRewardVideoAutoEventListener aTRewardVideoAutoEventListener, ATAdRevenueListener aTAdRevenueListener) {
        C5580c.m17174a().m17182a(activity, str, aTShowConfig, aTRewardVideoAutoEventListener, aTAdRevenueListener);
    }

    public static boolean isAdReady(String str) {
        return C5580c.m17174a().m17187b(str);
    }

    public static ATAdStatusInfo checkAdStatus(String str) {
        return C5580c.m17174a().m17188c(str);
    }

    public static List<ATAdInfo> checkValidAdCaches(String str) {
        return C5580c.m17174a().m17189d(str);
    }

    public static void entryAdScenario(String str, String str2) {
        C5580c.m17174a();
        C5580c.m17176a(str, str2, null);
    }

    public static void entryAdScenario(String str, String str2, Map<String, Object> map) {
        C5580c.m17174a();
        C5580c.m17176a(str, str2, map);
    }

    public static void setAutoLoadListener(ATRewardVideoAutoLoadListener aTRewardVideoAutoLoadListener) {
        C5580c.m17174a().m17186a(aTRewardVideoAutoLoadListener);
    }

    public static void setNativeAdCustomRender(ATNativeAdCustomRender aTNativeAdCustomRender) {
        C5580c.m17174a().m17185a(aTNativeAdCustomRender);
    }
}
