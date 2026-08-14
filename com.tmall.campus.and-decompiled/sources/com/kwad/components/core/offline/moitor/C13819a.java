package com.kwad.components.core.offline.moitor;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.C15673a;

/* JADX INFO: renamed from: com.kwad.components.core.offline.moitor.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13819a {
    /* JADX INFO: renamed from: a */
    private static void m64084a(C13820b c13820b) {
        m64085a(c13820b, false);
    }

    /* JADX INFO: renamed from: a */
    private static void m64085a(C13820b c13820b, boolean z) {
        C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66886Q("ad_sdk_offline_component_monitor", "load_status").m66885A(c13820b).m66888a(C15673a.buA));
    }

    /* JADX INFO: renamed from: c */
    public static void m64090c(String str, long j) {
        try {
            m64084a(new C13820b().m64096aS(str).m64095L(j).m64094K(1L));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64086a(String str, long j, int i, String str2, String str3) {
        try {
            m64085a(new C13820b().m64096aS(str).m64095L(j).setErrorCode(i).m64098aU(str3).m64097aT(str2).m64094K(7L), true);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64088b(String str, long j, int i) {
        try {
            m64084a(new C13820b().m64096aS(str).m64095L(j).m64099bs(i).m64094K(2L));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64087a(String str, long j, String str2) {
        try {
            m64084a(new C13820b().m64096aS(str).m64098aU(str2).m64095L(j).m64094K(5L));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64089b(String str, long j, String str2) {
        try {
            m64084a(new C13820b().m64096aS(str).m64095L(j).m64098aU(str2).m64094K(3L));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m64092c(String str, long j, String str2) {
        try {
            m64084a(new C13820b().m64096aS(str).m64095L(j).m64098aU(str2).m64094K(4L));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m64093d(String str, long j) {
        try {
            m64084a(new C13820b().m64096aS(str).m64095L(j).m64094K(6L));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m64091c(String str, long j, int i) {
        try {
            m64084a(new C13820b().m64096aS(str).m64094K(8L).m64099bs(i).m64095L(j));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
