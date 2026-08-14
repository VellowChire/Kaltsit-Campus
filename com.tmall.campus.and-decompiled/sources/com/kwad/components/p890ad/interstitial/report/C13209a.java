package com.kwad.components.p890ad.interstitial.report;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15673a;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.report.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13209a {

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.report.a$a */
    public static class a {

        /* JADX INFO: renamed from: oq */
        private static final C13209a f56155oq = new C13209a();
    }

    /* JADX INFO: renamed from: eV */
    public static C13209a m60492eV() {
        return a.f56155oq;
    }

    /* JADX INFO: renamed from: a */
    private static void m60491a(String str, AbstractC14472a abstractC14472a) {
        if (C15472o.m70427Gs().m70448Fx()) {
            try {
                C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_interstitial_callback", str).m66889b(BusinessType.AD_INTERSTITIAL).m66885A(abstractC14472a).m66888a(C15673a.buA));
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m60495a(AdTemplate adTemplate, long j, long j2) {
        m60491a("action_type", new InterstitialReportInfo().setActionType(1L).setClickSceneType(j).setItemClickType(j2).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public final void m60494a(AdTemplate adTemplate, double d) {
        m60491a("action_type", new InterstitialReportInfo().setActionType(2L).setVisiblePercent(d).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: z */
    public final void m60497z(AdTemplate adTemplate) {
        m60491a("callback_type", new InterstitialReportInfo().setCallbackType(1L).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: b */
    public final void m60496b(AdTemplate adTemplate, long j, long j2) {
        m60491a("callback_type", new InterstitialReportInfo().setCallbackType(2L).setClickSceneType(j).setItemClickType(j2).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: A */
    public final void m60493A(AdTemplate adTemplate) {
        m60491a("callback_type", new InterstitialReportInfo().setCallbackType(3L).setAdTemplate(adTemplate));
    }
}
