package com.kwad.sdk.commercial.p1089b;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14469a {
    /* JADX INFO: renamed from: a */
    private static void m66754a(AdTemplate adTemplate, AbstractC14472a abstractC14472a) {
        m66757a(adTemplate, false, abstractC14472a);
    }

    /* JADX INFO: renamed from: a */
    private static void m66757a(AdTemplate adTemplate, boolean z, AbstractC14472a abstractC14472a) {
        abstractC14472a.setAdTemplate(adTemplate);
        C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_appstore_performance", "status").m66885A(abstractC14472a));
    }

    /* JADX INFO: renamed from: c */
    public static void m66759c(AdTemplate adTemplate, String str, int i, int i2) {
        try {
            m66756a(adTemplate, "", str, i, i2, "marketUrl is empty");
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66755a(AdTemplate adTemplate, String str, String str2, int i, int i2) {
        try {
            m66754a(adTemplate, C14470b.m66760Ip().m66763dx(1).m66761dr(str).m66762ds(str2).m66765dz(i).m66764dy(i2));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66758b(AdTemplate adTemplate, String str, String str2, int i, int i2) {
        try {
            m66754a(adTemplate, C14470b.m66760Ip().m66763dx(2).m66761dr(str).m66762ds(str2).m66765dz(i).m66764dy(i2));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66756a(AdTemplate adTemplate, String str, String str2, int i, int i2, String str3) {
        try {
            m66757a(adTemplate, true, C14470b.m66760Ip().m66763dx(4).m66761dr(str).m66762ds(str2).m66765dz(i).m66764dy(i2).setErrorCode(100006).setErrorMsg(str3));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
