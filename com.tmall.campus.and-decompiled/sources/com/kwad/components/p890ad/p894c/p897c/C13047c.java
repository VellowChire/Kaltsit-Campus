package com.kwad.components.p890ad.p894c.p897c;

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

/* JADX INFO: renamed from: com.kwad.components.ad.c.c.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13047c {
    /* JADX INFO: renamed from: a */
    public static void m59112a(SceneImpl sceneImpl, int i) {
        m59107a(C13046b.m59096av().m59102v(1).m59103w(sceneImpl.getAdNum()).m59097A(i).setPosId(sceneImpl.getPosId()), false);
    }

    /* JADX INFO: renamed from: a */
    public static void m59114a(SceneImpl sceneImpl, int i, long j, int i2) {
        m59107a(C13046b.m59096av().m59102v(2).m59100g(j).m59097A(i2).m59103w(i).setPosId(sceneImpl.getPosId()), false);
    }

    /* JADX INFO: renamed from: a */
    public static void m59115a(SceneImpl sceneImpl, int i, String str, long j, int i2) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(0.01d).m66889b(BusinessType.OTHER).m66886Q("ad_sdk_banner_load", "status").m66885A(C13046b.m59096av().m59102v(3).m59100g(j).m59097A(i2).m59103w(0).setPosId(sceneImpl.getPosId()).setErrorCode(i).setErrorMsg(str)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m59124f(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59107a(C13046b.m59096av().m59104x(C15132a.m68881bk(adInfoM69168eO)).m59101p(C15132a.m68775M(adInfoM69168eO)).m59102v(4).setAdTemplate(adTemplate), true);
    }

    /* JADX INFO: renamed from: a */
    public static void m59113a(SceneImpl sceneImpl, int i, long j) {
        m59107a(C13046b.m59096av().m59102v(5).m59098e(j).m59103w(i).setPosId(sceneImpl.getPosId()), false);
    }

    /* JADX INFO: renamed from: aw */
    public static void m59116aw() {
        m59118b(C13045a.m59092au().m59093s(1), false);
    }

    /* JADX INFO: renamed from: d */
    public static void m59121d(int i, String str) {
        m59118b(C13045a.m59092au().m59093s(2).setErrorMsg(str).setErrorCode(i), true);
    }

    /* JADX INFO: renamed from: ax */
    public static void m59117ax() {
        m59107a((AbstractC14472a) C13046b.m59096av().m59102v(6), false);
    }

    /* JADX INFO: renamed from: a */
    public static void m59110a(AdTemplate adTemplate, long j, int i, int i2, boolean z) {
        try {
            AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
            C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 0.01d : 0.001d).m66889b(BusinessType.AD_BANNER).m66886Q("ad_sdk_banner_load", "status").m66885A(C13046b.m59096av().m59102v(7).m59099f(j).m59104x(C15132a.m68881bk(adInfoM69168eO)).m59101p(C15132a.m68878bh(adInfoM69168eO)).m59105y(i).m59106z(i2).setAdTemplate(adTemplate)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m59108a(AdTemplate adTemplate, int i, int i2) {
        m59118b(C13045a.m59092au().m59093s(3).m59094t(i).m59095u(i2).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: a */
    public static void m59111a(AdTemplate adTemplate, long j, String str) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59107a(C13046b.m59096av().m59102v(8).m59099f(j).m59104x(C15132a.m68881bk(adInfoM69168eO)).m59101p(C15132a.m68878bh(adInfoM69168eO)).setAdTemplate(adTemplate).setErrorMsg(str), true);
    }

    /* JADX INFO: renamed from: a */
    public static void m59109a(AdTemplate adTemplate, long j, int i, int i2) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59107a(C13046b.m59096av().m59102v(9).m59104x(C15132a.m68881bk(adInfoM69168eO)).m59099f(j).m59101p(C15132a.m68878bh(adInfoM69168eO)).m59105y(i).m59106z(i2).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: b */
    public static void m59119b(AdTemplate adTemplate, int i, int i2) {
        m59118b(C13045a.m59092au().m59093s(4).m59094t(i).m59095u(i2).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: c */
    public static void m59120c(AdTemplate adTemplate, int i, int i2) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59107a(C13046b.m59096av().m59102v(10).m59105y(1).m59106z(i2).m59104x(C15132a.m68881bk(adInfoM69168eO)).m59101p(C15132a.m68878bh(adInfoM69168eO)).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: d */
    public static void m59122d(AdTemplate adTemplate, int i, int i2) {
        m59118b(C13045a.m59092au().m59093s(5).m59094t(1).m59095u(i2).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: e */
    public static void m59123e(AdTemplate adTemplate, int i, int i2) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59107a(C13046b.m59096av().m59102v(11).m59105y(1).m59104x(C15132a.m68881bk(adInfoM69168eO)).m59101p(C15132a.m68878bh(adInfoM69168eO)).m59106z(i2).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: f */
    public static void m59125f(AdTemplate adTemplate, int i, int i2) {
        m59118b(C13045a.m59092au().m59093s(6).m59094t(1).m59095u(i2).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: a */
    private static void m59107a(AbstractC14472a abstractC14472a, boolean z) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.001d).m66889b(BusinessType.OTHER).m66886Q("ad_sdk_banner_load", "status").m66885A(abstractC14472a));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m59118b(AbstractC14472a abstractC14472a, boolean z) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.001d).m66889b(BusinessType.OTHER).m66886Q("ad_sdk_banner_callback", "callback_type").m66885A(abstractC14472a));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
