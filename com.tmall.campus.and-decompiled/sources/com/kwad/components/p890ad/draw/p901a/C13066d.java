package com.kwad.components.p890ad.draw.p901a;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13066d {
    /* JADX INFO: renamed from: a */
    public static void m59247a(SceneImpl sceneImpl, String str) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66889b(BusinessType.AD_DRAW).m66886Q("ad_sdk_draw_params_monitor", "method_name").m66885A(C13064b.m59224aS().m59234q(str).setPosId(sceneImpl.getPosId())));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m59251b(SceneImpl sceneImpl) {
        m59243a(C13064b.m59224aS().m59225D(1).m59226E(sceneImpl.getAdNum()).setPosId(sceneImpl.getPosId()), false);
    }

    /* JADX INFO: renamed from: b */
    public static void m59252b(SceneImpl sceneImpl, int i, long j) {
        m59243a(C13064b.m59224aS().m59225D(2).m59233j(j).m59226E(i).setPosId(sceneImpl.getPosId()), false);
    }

    /* JADX INFO: renamed from: a */
    public static void m59246a(SceneImpl sceneImpl, int i, String str, long j) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(0.01d).m66889b(BusinessType.AD_DRAW).m66886Q("ad_sdk_draw_load", "status").m66885A(C13064b.m59224aS().m59225D(3).m59233j(j).m59226E(0).setPosId(sceneImpl.getPosId()).setErrorCode(i).setErrorMsg(str)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m59258l(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59243a(C13064b.m59224aS().m59227F(C15132a.m68881bk(adInfoM69168eO)).m59235r(C15132a.m68775M(adInfoM69168eO)).m59230I(adTemplate.adStyle).m59225D(4).setAdTemplate(adTemplate), true);
    }

    /* JADX INFO: renamed from: c */
    public static void m59255c(SceneImpl sceneImpl, int i, long j) {
        m59243a(C13064b.m59224aS().m59225D(5).m59231h(j).m59226E(i).setPosId(sceneImpl.getPosId()), false);
    }

    /* JADX INFO: renamed from: c */
    public static void m59254c(SceneImpl sceneImpl) {
        m59248b(C13063a.m59221aR().m59223C(1).setPosId(sceneImpl.getPosId()), false);
    }

    /* JADX INFO: renamed from: a */
    public static void m59245a(SceneImpl sceneImpl, int i, String str) {
        m59248b(C13063a.m59221aR().m59223C(2).setErrorCode(i).setErrorMsg(str).setPosId(sceneImpl.getPosId()), true);
    }

    /* JADX INFO: renamed from: m */
    public static void m59259m(AdTemplate adTemplate) {
        m59243a(C13064b.m59224aS().m59225D(6).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: b */
    public static void m59250b(AdTemplate adTemplate, long j, int i, int i2, boolean z) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 0.01d : 0.001d).m66889b(BusinessType.AD_DRAW).m66886Q("ad_sdk_draw_load", "status").m66885A(C13064b.m59224aS().m59225D(7).m59232i(j).m59228G(i).m59229H(i2).setAdTemplate(adTemplate)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m59253c(AdTemplate adTemplate, long j, String str) {
        m59243a(C13064b.m59224aS().m59225D(8).m59232i(j).setAdTemplate(adTemplate).setErrorMsg(str), true);
    }

    /* JADX INFO: renamed from: g */
    public static void m59256g(AdTemplate adTemplate, int i, int i2) {
        m59243a(C13064b.m59224aS().m59225D(9).m59228G(i).m59229H(i2).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: a */
    public static void m59244a(AdTemplate adTemplate, int i) {
        m59248b(C13063a.m59221aR().m59223C(3).m59222B(i).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: h */
    public static void m59257h(AdTemplate adTemplate, int i, int i2) {
        m59243a(C13064b.m59224aS().m59225D(10).m59228G(i).m59229H(i2).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: b */
    public static void m59249b(AdTemplate adTemplate, int i) {
        m59248b(C13063a.m59221aR().m59223C(4).m59222B(i).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: a */
    private static void m59243a(AbstractC14472a abstractC14472a, boolean z) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.001d).m66889b(BusinessType.AD_DRAW).m66886Q("ad_sdk_draw_load", "status").m66885A(abstractC14472a));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m59248b(AbstractC14472a abstractC14472a, boolean z) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.001d).m66889b(BusinessType.AD_DRAW).m66886Q("ad_sdk_draw_callback", "callback_type").m66885A(abstractC14472a));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
