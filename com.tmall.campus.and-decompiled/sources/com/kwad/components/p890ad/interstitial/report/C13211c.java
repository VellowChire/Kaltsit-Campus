package com.kwad.components.p890ad.interstitial.report;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15673a;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.report.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13211c {

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.report.c$a */
    public static class a {

        /* JADX INFO: renamed from: os */
        private static final C13211c f56157os = new C13211c();
    }

    /* JADX INFO: renamed from: eZ */
    public static C13211c m60505eZ() {
        return a.f56157os;
    }

    /* JADX INFO: renamed from: a */
    private static void m60504a(boolean z, AbstractC14472a abstractC14472a) {
        if (C15472o.m70427Gs().m70448Fx()) {
            C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66886Q("ad_sdk_interstitial_load", "status").m66889b(BusinessType.AD_INTERSTITIAL).m66885A(abstractC14472a).m66888a(C15673a.buA));
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m60517p(long j) {
        m60504a(false, new InterstitialReportInfo().setStatus(1).setPosId(j));
    }

    /* JADX INFO: renamed from: C */
    public final void m60506C(AdTemplate adTemplate) {
        m60504a(false, new InterstitialReportInfo(adTemplate).setStatus(6).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: D */
    public final void m60507D(AdTemplate adTemplate) {
        try {
            m60504a(false, new InterstitialReportInfo(adTemplate).setStatus(8).setType(adTemplate.notNetworkRequest ? 2 : 1).setMaterialType(C15132a.m68881bk(C15136e.m69168eO(adTemplate))).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m60513a(AdTemplate adTemplate, int i, String str) {
        m60504a(true, new InterstitialReportInfo(adTemplate).setStatus(9).setErrorCode(i).setErrorMsg(str).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public final void m60514a(@NonNull AdTemplate adTemplate, boolean z) {
        m60504a(false, new InterstitialReportInfo(adTemplate).setStatus(2).setType(z ? 2 : 1).setLoadDataTime(adTemplate.loadDataTime).setExpectedRenderType().setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: b */
    public final void m60515b(@NonNull AdTemplate adTemplate, boolean z) {
        adTemplate.notNetworkRequest = z;
        m60504a(false, new InterstitialReportInfo(adTemplate).setStatus(3).setType(adTemplate.notNetworkRequest ? 2 : 1).setDownloadDuration(adTemplate.downloadDuration).setDownloadSize(adTemplate.getDownloadSize()).setDownloadType(adTemplate.getDownloadType()).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: E */
    public final void m60508E(@NonNull AdTemplate adTemplate) {
        m60504a(false, new InterstitialReportInfo(adTemplate).setStatus(10).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: F */
    public final void m60509F(@NonNull AdTemplate adTemplate) {
        m60504a(false, new InterstitialReportInfo(adTemplate).setStatus(7).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: G */
    public final void m60510G(@NonNull AdTemplate adTemplate) {
        m60504a(true, new InterstitialReportInfo(adTemplate).setStatus(12).setRenderType(C15133b.m69014dJ(adTemplate) ? 3 : 1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: H */
    public final void m60511H(@NonNull AdTemplate adTemplate) {
        m60504a(true, new InterstitialReportInfo(adTemplate).setStatus(11).setRenderType(1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: c */
    public final void m60516c(@NonNull AdTemplate adTemplate, int i) {
        m60504a(false, new InterstitialReportInfo(adTemplate).setStatus(4).setType(adTemplate.notNetworkRequest ? 2 : 1).setMaterialType(C15132a.m68881bk(C15136e.m69168eO(adTemplate))).setRenderDuration(SystemClock.elapsedRealtime() - adTemplate.adShowStartTimeStamp).setRenderType(i).setExpectedRenderType().setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public final void m60512a(int i, String str, long j) {
        m60504a(true, new InterstitialReportInfo().setStatus(5).setErrorCode(i).setErrorMsg(str).setPosId(j));
    }
}
