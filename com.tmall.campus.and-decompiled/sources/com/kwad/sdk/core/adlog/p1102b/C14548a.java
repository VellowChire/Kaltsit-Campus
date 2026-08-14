package com.kwad.sdk.core.adlog.p1102b;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.core.adlog.p1101a.C14544a;
import com.kwad.sdk.core.adlog.p1101a.C14546c;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14548a {
    /* JADX INFO: renamed from: a */
    private static void m67083a(C14544a c14544a, C14546c c14546c, C14549b c14549b) {
        m67084a(c14544a, c14546c, false, c14549b);
    }

    /* JADX INFO: renamed from: a */
    private static void m67084a(C14544a c14544a, C14546c c14546c, boolean z, C14549b c14549b) {
        C14553a c14553a = c14544a.aLN;
        AdTemplate adTemplate = c14553a.adTemplate;
        c14549b.m67095dL(c14553a.aKI).m67096dM(c14544a.retryCount).m67097dN(c14544a.aLP).m67100dY(c14544a.aLQ).m67098dO(c14546c.aLY).m67092bE(c14546c.aLZ).setAdTemplate(adTemplate);
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.1d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_adlog_retry", "status").m66885A(c14549b));
    }

    /* JADX INFO: renamed from: a */
    public static void m67081a(C14544a c14544a, C14546c c14546c, int i) {
        try {
            m67083a(c14544a, c14546c, C14549b.m67090Jd().m67094dK(1).m67099dP(i));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m67085b(C14544a c14544a, C14546c c14546c, int i) {
        try {
            m67083a(c14544a, c14546c, C14549b.m67090Jd().m67094dK(2).m67099dP(i));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m67087c(C14544a c14544a, C14546c c14546c, int i) {
        try {
            m67084a(c14544a, c14546c, true, C14549b.m67090Jd().m67094dK(3).m67099dP(i));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m67088d(C14544a c14544a, C14546c c14546c, int i) {
        try {
            m67083a(c14544a, c14546c, C14549b.m67090Jd().m67094dK(4).m67099dP(i));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m67082a(C14544a c14544a, C14546c c14546c, int i, long j) {
        try {
            m67083a(c14544a, c14546c, C14549b.m67090Jd().m67094dK(5).m67099dP(i).m67091az(j));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m67086b(C14544a c14544a, C14546c c14546c, int i, long j) {
        try {
            m67084a(c14544a, c14546c, true, C14549b.m67090Jd().m67094dK(6).m67099dP(i).m67091az(j));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m67089e(C14544a c14544a, C14546c c14546c, int i) {
        try {
            m67084a(c14544a, c14546c, true, C14549b.m67090Jd().m67094dK(7).m67099dP(i));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
