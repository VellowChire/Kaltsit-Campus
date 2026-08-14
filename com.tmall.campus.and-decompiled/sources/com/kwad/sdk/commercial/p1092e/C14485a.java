package com.kwad.sdk.commercial.p1092e;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.e.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14485a {
    /* JADX INFO: renamed from: a */
    private static void m66915a(AdTemplate adTemplate, AbstractC14472a abstractC14472a) {
        m66916a(adTemplate, false, abstractC14472a);
    }

    /* JADX INFO: renamed from: a */
    private static void m66916a(AdTemplate adTemplate, boolean z, AbstractC14472a abstractC14472a) {
        abstractC14472a.setAdTemplate(adTemplate);
        C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_deeplink_performance", "status").m66885A(abstractC14472a));
    }

    /* JADX INFO: renamed from: o */
    public static void m66918o(AdTemplate adTemplate, String str) {
        try {
            m66915a(adTemplate, C14486b.m66923It().m66925dB(1).m66924dA(str));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m66919p(AdTemplate adTemplate, String str) {
        try {
            m66915a(adTemplate, C14486b.m66923It().m66925dB(2).m66924dA(str));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m66920q(AdTemplate adTemplate, String str) {
        try {
            m66915a(adTemplate, C14486b.m66923It().m66925dB(3).m66924dA(str));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m66921r(AdTemplate adTemplate, String str) {
        try {
            m66915a(adTemplate, C14486b.m66923It().m66925dB(4).m66924dA(str));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m66922s(AdTemplate adTemplate, String str) {
        try {
            m66915a(adTemplate, C14486b.m66923It().m66925dB(5).m66924dA(str));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m66917d(AdTemplate adTemplate, String str, String str2) {
        try {
            m66916a(adTemplate, true, C14486b.m66923It().m66925dB(6).m66924dA(str).setErrorCode(100007).setErrorMsg(str2));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
