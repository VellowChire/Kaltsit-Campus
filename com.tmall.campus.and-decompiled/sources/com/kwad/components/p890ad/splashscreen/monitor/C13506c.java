package com.kwad.components.p890ad.splashscreen.monitor;

import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.monitor.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13506c {
    /* JADX INFO: renamed from: ax */
    public static void m62412ax(AdTemplate adTemplate) {
        C14471c.m66807g(new SplashWebMonitorInfo().setEvent("ad_show").setSceneId("ad_splash").setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: ay */
    public static void m62413ay(AdTemplate adTemplate) {
        C14471c.m66807g(new SplashWebMonitorInfo().setEvent("webview_init").setSceneId("ad_splash").setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: d */
    public static void m62415d(String str, AdTemplate adTemplate) {
        C14471c.m66807g(new SplashWebMonitorInfo().setEvent("webview_load_url").setSceneId("ad_splash").setUrl(str).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m62411a(AdTemplate adTemplate, String str, long j, int i, String str2) {
        C14471c.m66807g(new SplashWebMonitorInfo().setEvent("webview_timeout").setSceneId("ad_splash").setDurationMs(j).setTimeType(i).setUrl(str).setErrorMsg(str2).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: b */
    public static void m62414b(AdTemplate adTemplate, String str, long j) {
        C14471c.m66807g(new SplashWebMonitorInfo().setEvent("webview_load_finish").setSceneId("ad_splash").setDurationMs(j).setUrl(str).setAdTemplate(adTemplate));
    }
}
