package com.kwad.components.p890ad.reward.monitor;

import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.monitor.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13349c {
    /* JADX INFO: renamed from: c */
    public static void m61330c(boolean z, int i) {
        String str;
        if (z) {
            str = "ad_sdk_neo_request_monitor";
        } else {
            str = "ad_sdk_fullscreen_request_monitor";
        }
        m61328a(z, str, null, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m61327a(boolean z, AdTemplate adTemplate) {
        String str;
        if (z) {
            str = "ad_sdk_neo_video_cache_monitor";
        } else {
            str = "ad_sdk_fullscreen_video_cache_monitor";
        }
        m61328a(z, str, adTemplate, z ? 102001 : 103001);
    }

    /* JADX INFO: renamed from: b */
    public static void m61329b(boolean z, AdTemplate adTemplate) {
        String str;
        if (z) {
            str = "ad_sdk_neo_page_enter_monitor";
        } else {
            str = "ad_sdk_fullscreen_page_enter_monitor";
        }
        m61328a(z, str, adTemplate, z ? 102002 : 103002);
    }

    /* JADX INFO: renamed from: a */
    public static void m61326a(AdTemplate adTemplate, TKRenderFailReason tKRenderFailReason) {
        String str;
        int i;
        boolean z = C15136e.m69162eI(adTemplate) == 2;
        if (z) {
            str = "ad_sdk_neo_page_native_monitor";
        } else {
            str = "ad_sdk_fullscreen_page_native_monitor";
        }
        if (TKRenderFailReason.SWITCH_CLOSE.equals(tKRenderFailReason)) {
            i = z ? 102003 : 103003;
        } else {
            i = TKRenderFailReason.TK_FILE_LOAD_ERROR.equals(tKRenderFailReason) ? z ? 102004 : 103004 : 102005;
        }
        m61328a(z, str, adTemplate, i);
    }

    /* JADX INFO: renamed from: c */
    public static void m61331c(boolean z, AdTemplate adTemplate) {
        String str;
        if (z) {
            str = "ad_sdk_neo_video_play_monitor";
        } else {
            str = "ad_sdk_fullscreen_video_play_monitor";
        }
        m61328a(z, str, adTemplate, z ? 102007 : 103007);
    }

    /* JADX INFO: renamed from: a */
    private static void m61328a(boolean z, String str, AdTemplate adTemplate, int i) {
        AdInfo adInfoM69168eO;
        C14471c.m66783a(z, str, new RewardMonitorInfo().setErrorCode(i).setCreativeId((adTemplate == null || (adInfoM69168eO = C15136e.m69168eO(adTemplate)) == null) ? 0L : C15132a.m68774L(adInfoM69168eO)).setAdTemplate(adTemplate));
    }
}
