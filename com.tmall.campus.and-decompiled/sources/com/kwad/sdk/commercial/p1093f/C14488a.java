package com.kwad.sdk.commercial.p1093f;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.f.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14488a {
    /* JADX INFO: renamed from: a */
    private static void m66931a(AdTemplate adTemplate, AbstractC14472a abstractC14472a) {
        m66932a(adTemplate, false, abstractC14472a);
    }

    /* JADX INFO: renamed from: a */
    private static void m66932a(AdTemplate adTemplate, boolean z, AbstractC14472a abstractC14472a) {
        abstractC14472a.setAdTemplate(adTemplate);
        C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_landing_page_performance", "status").m66885A(abstractC14472a));
    }

    /* JADX INFO: renamed from: b */
    private static void m66934b(AdTemplate adTemplate, AbstractC14472a abstractC14472a) {
        abstractC14472a.setAdTemplate(adTemplate);
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.001d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_landing_page_performance", "status").m66885A(abstractC14472a));
    }

    /* JADX INFO: renamed from: k */
    public static void m66935k(AdTemplate adTemplate, int i, String str) {
        try {
            m66931a(adTemplate, C14489b.m66939Iu().m66941dC(1).m66940dB(str).m66942dD(i));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66930a(AdTemplate adTemplate, int i, String str, String str2) {
        try {
            m66932a(adTemplate, true, C14489b.m66939Iu().m66941dC(3).m66940dB(str).m66942dD(i).setErrorCode(100009).setErrorMsg(str2));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m66936l(AdTemplate adTemplate, int i, String str) {
        try {
            m66931a(adTemplate, C14489b.m66939Iu().m66941dC(2).m66940dB(str).m66942dD(i));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m66937m(AdTemplate adTemplate, int i, String str) {
        try {
            m66931a(adTemplate, C14489b.m66939Iu().m66941dC(4).m66940dB(str).m66942dD(i));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m66938n(AdTemplate adTemplate, int i, String str) {
        try {
            m66931a(adTemplate, C14489b.m66939Iu().m66941dC(5).m66940dB(str).m66942dD(i));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66929a(AdTemplate adTemplate, int i, String str, int i2, String str2) {
        try {
            m66932a(adTemplate, true, C14489b.m66939Iu().m66941dC(6).m66940dB(str).m66942dD(i).setErrorCode(i2).setErrorMsg(str2));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66933b(AdTemplate adTemplate, int i, String str, int i2, String str2) {
        try {
            m66934b(adTemplate, C14489b.m66939Iu().m66941dC(7).m66940dB(str).m66942dD(i).setErrorCode(i2).setErrorMsg(str2));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
