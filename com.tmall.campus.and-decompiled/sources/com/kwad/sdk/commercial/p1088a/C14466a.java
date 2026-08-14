package com.kwad.sdk.commercial.p1088a;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.taobao.android.dinamicx.DXError;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14466a {
    /* JADX INFO: renamed from: a */
    private static void m66736a(AdTemplate adTemplate, AbstractC14472a abstractC14472a) {
        m66737a(adTemplate, false, abstractC14472a);
    }

    /* JADX INFO: renamed from: a */
    private static void m66737a(AdTemplate adTemplate, boolean z, AbstractC14472a abstractC14472a) {
        String str;
        try {
            C14480d c14480dM66884In = C14480d.m66884In();
            if (z) {
                str = ILoggerReporter.Category.ERROR_LOG;
            } else {
                str = ILoggerReporter.Category.APM_LOG;
            }
            C14471c.m66800d(c14480dM66884In.m66890do(str).m66892g(z ? 1.0d : 0.1d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_download_performance", "status").m66885A(abstractC14472a));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m66735B(AdTemplate adTemplate) {
        m66736a(adTemplate, C14467b.m66748Io().m66751du(1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: k */
    public static void m66747k(AdTemplate adTemplate, long j) {
        m66736a(adTemplate, C14467b.m66748Io().m66751du(2).m66749ax(j).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: bC */
    public static void m66738bC(AdTemplate adTemplate) {
        m66736a(adTemplate, C14467b.m66748Io().m66751du(3).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: bD */
    public static void m66739bD(AdTemplate adTemplate) {
        m66736a(adTemplate, C14467b.m66748Io().m66751du(4).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: bE */
    public static void m66740bE(AdTemplate adTemplate) {
        m66736a(adTemplate, C14467b.m66748Io().m66751du(5).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: i */
    public static void m66745i(AdTemplate adTemplate, int i, String str) {
        m66737a(adTemplate, true, C14467b.m66748Io().m66751du(6).setAdTemplate(adTemplate).setErrorCode(i).setErrorMsg(str));
    }

    /* JADX INFO: renamed from: bF */
    public static void m66741bF(AdTemplate adTemplate) {
        m66745i(adTemplate, DXError.DX_ERROR_CODE_METHOD_NODE_EXECUTE_EXCEPTION, "");
    }

    /* JADX INFO: renamed from: bG */
    public static void m66742bG(AdTemplate adTemplate) {
        m66736a(adTemplate, C14467b.m66748Io().m66751du(7).m66752dv(adTemplate.mInstallApkFormUser ? 1 : 2).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: bH */
    public static void m66743bH(AdTemplate adTemplate) {
        int i = 2;
        C14467b c14467bM66752dv = C14467b.m66748Io().m66751du(8).m66752dv(adTemplate.mInstallApkFormUser ? 1 : 2);
        if (adTemplate.mInstallApkFromSDK) {
            i = 1;
        } else if (!adTemplate.mClickOpenAppStore) {
            i = 0;
        }
        m66736a(adTemplate, c14467bM66752dv.m66753dw(i).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: bI */
    public static void m66744bI(AdTemplate adTemplate) {
        int i;
        C14467b c14467bM66751du = C14467b.m66748Io().m66751du(10);
        if (adTemplate.mInstallApkFromSDK) {
            i = 1;
        } else {
            i = adTemplate.mClickOpenAppStore ? 2 : 0;
        }
        m66736a(adTemplate, c14467bM66751du.m66753dw(i).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: j */
    public static void m66746j(AdTemplate adTemplate, int i, String str) {
        m66737a(adTemplate, true, C14467b.m66748Io().m66751du(9).m66752dv(adTemplate.mInstallApkFormUser ? 1 : 2).setAdTemplate(adTemplate).setErrorCode(DXError.DX_ERROR_CODE_AST_EVENT_HANDLER_NOT_FOUND).setErrorMsg(str));
    }
}
