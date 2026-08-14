package com.kwad.components.core.offline.moitor;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.C15673a;

/* JADX INFO: renamed from: com.kwad.components.core.offline.moitor.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13821c {
    /* JADX INFO: renamed from: a */
    private static void m64101a(C13822d c13822d, boolean z) {
        C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.01d).m66886Q("ad_sdk_offline_component_update", "load_status").m66885A(c13822d).m66888a(C15673a.buA));
    }

    /* JADX INFO: renamed from: d */
    public static void m64104d(String str, long j, String str2) {
        try {
            m64101a(new C13822d().m64108aV(str).m64110aX(str2).m64106N(j).m64105M(1L), false);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64103b(String str, long j, int i, String str2, String str3) {
        try {
            m64101a(new C13822d().m64108aV(str).m64106N(j).setErrorCode(i).m64110aX(str2).m64109aW(str3).m64105M(2L), true);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64102a(String str, long j, long j2, String str2) {
        try {
            m64101a(new C13822d().m64108aV(str).m64106N(j).m64107O(j2).m64110aX(str2).m64105M(3L), false);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
