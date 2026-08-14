package com.kwad.sdk.commercial.convert;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.convert.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14475a {
    /* JADX INFO: renamed from: a */
    private static void m66840a(AdTemplate adTemplate, AbstractC14472a abstractC14472a) {
        abstractC14472a.setAdTemplate(adTemplate);
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.001d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_convert_method_call", "method_name").m66885A(abstractC14472a));
    }

    /* JADX INFO: renamed from: h */
    public static void m66863h(AdTemplate adTemplate, boolean z) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("adUserClick").m66865bC(z));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bK */
    public static void m66841bK(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("adClick"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bL */
    public static void m66842bL(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("startH5Page"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bM */
    public static void m66843bM(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("dplinkStart"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bN */
    public static void m66844bN(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("smallAppSuccess"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bO */
    public static void m66845bO(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("appstoreStart"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bP */
    public static void m66846bP(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("disableClick"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bQ */
    public static void m66847bQ(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toVideoH5Web"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bR */
    public static void m66848bR(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toDownload"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bS */
    public static void m66849bS(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toOpenApp"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bT */
    public static void m66850bT(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toInstallApp"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bU */
    public static void m66851bU(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toDownloadDialog"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bV */
    public static void m66852bV(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toDownloadThirdDialog"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bW */
    public static void m66853bW(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toDownloadPage"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bX */
    public static void m66854bX(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toDownloadPause"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bY */
    public static void m66855bY(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toDownloadResume"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bZ */
    public static void m66856bZ(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toDownloadNoNet"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: ca */
    public static void m66857ca(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toDoNoting"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: cb */
    public static void m66858cb(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toOpenAppDialog"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: cc */
    public static void m66859cc(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toOpenDeeplinkDialog"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: cd */
    public static void m66860cd(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toH5PageDialog"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: ce */
    public static void m66861ce(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toMiddlePageDialog"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: cf */
    public static void m66862cf(AdTemplate adTemplate) {
        try {
            m66840a(adTemplate, C14476b.m66864Iq().m66867dt("toSmallAppDialog"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
