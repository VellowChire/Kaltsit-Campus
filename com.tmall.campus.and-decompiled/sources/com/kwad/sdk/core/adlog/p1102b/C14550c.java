package com.kwad.sdk.core.adlog.p1102b;

import androidx.annotation.Nullable;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.core.adlog.p1101a.C14544a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.taobao.android.dinamicx.DXError;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.b.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14550c {
    /* JADX INFO: renamed from: a */
    private static void m67103a(AdTemplate adTemplate, @Nullable C14544a c14544a, C14551d c14551d) {
        m67104a(adTemplate, c14544a, false, c14551d);
    }

    /* JADX INFO: renamed from: a */
    private static void m67104a(AdTemplate adTemplate, @Nullable C14544a c14544a, boolean z, C14551d c14551d) {
        if (c14544a != null) {
            c14551d.m67113dS(1).m67114dT(c14544a.retryCount);
        }
        C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 0.01d : 1.0E-4d).m66893h(z ? 1.0d : 0.01d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_adlog_performance", "status").m66885A(c14551d));
    }

    /* JADX INFO: renamed from: a */
    public static void m67101a(AdTemplate adTemplate, int i, C14544a c14544a) {
        try {
            m67103a(adTemplate, c14544a, C14551d.m67109Je().m67111dQ(1).m67112dR(i).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m67105b(AdTemplate adTemplate, int i, C14544a c14544a) {
        try {
            m67103a(adTemplate, c14544a, C14551d.m67109Je().m67111dQ(2).m67112dR(i).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m67102a(AdTemplate adTemplate, int i, String str, int i2, String str2, C14544a c14544a) {
        try {
            m67103a(adTemplate, c14544a, C14551d.m67109Je().m67111dQ(5).m67112dR(i).m67116dZ(str).setErrorCode(DXError.DX_ERROR_CODE_AST_EVENT_EXECUTE_EXCEPTION).setErrorMsg(str2).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m67106b(AdTemplate adTemplate, int i, String str, int i2, String str2, C14544a c14544a) {
        try {
            m67104a(adTemplate, c14544a, true, C14551d.m67109Je().m67111dQ(5).m67112dR(i).m67116dZ(str).setErrorCode(i2).setErrorMsg(str2).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m67107c(AdTemplate adTemplate, int i, String str, int i2, String str2, C14544a c14544a) {
        try {
            m67104a(adTemplate, c14544a, true, C14551d.m67109Je().m67111dQ(4).m67112dR(i).m67116dZ(str).setErrorCode(i2).setErrorMsg(str2).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m67108d(AdTemplate adTemplate, int i, String str, int i2, String str2, C14544a c14544a) {
        try {
            m67104a(adTemplate, c14544a, true, C14551d.m67109Je().m67111dQ(3).m67112dR(i).m67116dZ(str).setErrorCode(i2).setErrorMsg(str2).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
