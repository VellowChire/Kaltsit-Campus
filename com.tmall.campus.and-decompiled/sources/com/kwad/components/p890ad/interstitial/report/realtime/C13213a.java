package com.kwad.components.p890ad.interstitial.report.realtime;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.components.p890ad.interstitial.report.realtime.model.InterstitialRealTimeInfo;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15673a;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.report.realtime.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13213a {
    private C13213a() {
    }

    public /* synthetic */ C13213a(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.report.realtime.a$a */
    public static class a {

        /* JADX INFO: renamed from: ou */
        private static final C13213a f56159ou = new C13213a(0);
    }

    /* JADX INFO: renamed from: fd */
    public static C13213a m60530fd() {
        return a.f56159ou;
    }

    /* JADX INFO: renamed from: a */
    public static void m60527a(C15085e c15085e) {
        try {
            InterstitialRealTimeInfo interstitialRealTimeInfo = new InterstitialRealTimeInfo();
            interstitialRealTimeInfo.setErrorCode(c15085e.errorCode);
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_interstitial_data_result_monitor", "error_code").m66889b(BusinessType.AD_INTERSTITIAL).m66885A(interstitialRealTimeInfo).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m60525J(AdTemplate adTemplate) {
        try {
            InterstitialRealTimeInfo interstitialRealTimeInfo = new InterstitialRealTimeInfo();
            interstitialRealTimeInfo.setRenderType(C15136e.m69168eO(adTemplate).adMatrixInfo.adDataV2.interstitialCardInfo.renderType);
            interstitialRealTimeInfo.setAdTemplate(adTemplate);
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_interstitial_data_check_monitor", "monitor_index").m66889b(BusinessType.AD_INTERSTITIAL).m66885A(interstitialRealTimeInfo).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m60528a(String str, AdTemplate adTemplate) {
        try {
            InterstitialRealTimeInfo interstitialRealTimeInfo = new InterstitialRealTimeInfo();
            interstitialRealTimeInfo.setAdTemplate(adTemplate);
            interstitialRealTimeInfo.setErrorMsg(str);
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_interstitial_render_result_monitor", "monitor_index").m66889b(BusinessType.AD_INTERSTITIAL).m66885A(interstitialRealTimeInfo).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m60526K(AdTemplate adTemplate) {
        try {
            InterstitialRealTimeInfo interstitialRealTimeInfo = new InterstitialRealTimeInfo();
            interstitialRealTimeInfo.setAdTemplate(adTemplate);
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_interstitial_service_call_monitor", "monitor_index").m66889b(BusinessType.AD_INTERSTITIAL).m66885A(interstitialRealTimeInfo).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m60529b(String str, AdTemplate adTemplate) {
        try {
            AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
            InterstitialRealTimeInfo interstitialRealTimeInfo = new InterstitialRealTimeInfo();
            interstitialRealTimeInfo.setAdTemplate(adTemplate);
            interstitialRealTimeInfo.setErrorMsg(str);
            interstitialRealTimeInfo.setMaterialUrl(C15132a.m68775M(adInfoM69168eO));
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_interstitial_resource_monitor", "monitor_index").m66889b(BusinessType.AD_INTERSTITIAL).m66885A(interstitialRealTimeInfo).m66888a(C15673a.buA));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
