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
import com.kwai.adclient.kscommerciallogger.model.C15674b;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.report.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13210b {

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.report.b$a */
    public static class a {

        /* JADX INFO: renamed from: or */
        private static final C13210b f56156or = new C13210b();
    }

    /* JADX INFO: renamed from: eX */
    public static C13210b m60500eX() {
        return a.f56156or;
    }

    /* JADX INFO: renamed from: a */
    private static void m60499a(boolean z, AbstractC14472a abstractC14472a) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66886Q("ad_sdk_interstitial_download_error", "status").m66889b(BusinessType.AD_INTERSTITIAL).m66885A(abstractC14472a).m66888a(C15674b.buT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m60501B(@NonNull AdTemplate adTemplate) {
        m60499a(false, new InterstitialReportInfo().setDownloadType(adTemplate.getDownloadType()).setStatus(1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: b */
    public final void m60502b(@NonNull AdTemplate adTemplate, String str) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m60499a(true, new InterstitialReportInfo().setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setDownloadSize(adTemplate.getDownloadSize()).setDownloadType(adTemplate.getDownloadType()).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setStatus(2).setErrorMsg(str).setAdTemplate(adTemplate));
    }
}
