package com.kwad.components.p890ad.interstitial.report;

import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15673a;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.report.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13212d {

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.report.d$a */
    public static class a {

        /* JADX INFO: renamed from: ot */
        private static final C13212d f56158ot = new C13212d();
    }

    /* JADX INFO: renamed from: fb */
    public static C13212d m60520fb() {
        return a.f56158ot;
    }

    /* JADX INFO: renamed from: a */
    private static void m60519a(boolean z, AbstractC14472a abstractC14472a) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66886Q("ad_sdk_interstitial_play", "status").m66889b(BusinessType.AD_INTERSTITIAL).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m60521I(@NonNull AdTemplate adTemplate) {
        m60519a(false, new InterstitialReportInfo(adTemplate).setStatus(1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: b */
    public final void m60523b(@NonNull AdTemplate adTemplate, long j) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m60519a(false, new InterstitialReportInfo(adTemplate).setStatus(3).setCreativeId(C15136e.m69178eY(adTemplate)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(((long) C15132a.m68776N(adInfoM69168eO)) * 1000).setPlayStartedDuration(j).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: b */
    public final void m60522b(@NonNull AdTemplate adTemplate, int i, String str) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m60519a(true, new InterstitialReportInfo(adTemplate).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setStatus(2).setErrorMsg(str).setErrorCode(i).setAdTemplate(adTemplate));
    }
}
