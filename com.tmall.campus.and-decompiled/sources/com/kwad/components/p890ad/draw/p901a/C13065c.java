package com.kwad.components.p890ad.draw.p901a;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13065c {
    /* JADX INFO: renamed from: h */
    public static void m59239h(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59236a(C13067e.m59260aT().m59261J(1).m59262K(C15132a.m68881bk(adInfoM69168eO)).m59264s(C15132a.m68878bh(adInfoM69168eO)).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: a */
    public static void m59237a(AdTemplate adTemplate, long j) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59236a(C13067e.m59260aT().m59261J(2).m59262K(C15132a.m68881bk(adInfoM69168eO)).m59264s(C15132a.m68878bh(adInfoM69168eO)).m59263k(j).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: i */
    public static void m59240i(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59236a(C13067e.m59260aT().m59261J(4).m59262K(C15132a.m68881bk(adInfoM69168eO)).m59264s(C15132a.m68878bh(adInfoM69168eO)).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: j */
    public static void m59241j(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59236a(C13067e.m59260aT().m59261J(5).m59262K(C15132a.m68881bk(adInfoM69168eO)).m59264s(C15132a.m68878bh(adInfoM69168eO)).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: k */
    public static void m59242k(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59236a(C13067e.m59260aT().m59261J(6).m59262K(C15132a.m68881bk(adInfoM69168eO)).m59264s(C15132a.m68878bh(adInfoM69168eO)).setAdTemplate(adTemplate), false);
    }

    /* JADX INFO: renamed from: b */
    public static void m59238b(AdTemplate adTemplate, long j, String str) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        m59236a(C13067e.m59260aT().m59261J(3).m59262K(C15132a.m68881bk(adInfoM69168eO)).m59264s(C15132a.m68878bh(adInfoM69168eO)).m59263k(j).setAdTemplate(adTemplate).setErrorMsg(str), true);
    }

    /* JADX INFO: renamed from: a */
    private static void m59236a(AbstractC14472a abstractC14472a, boolean z) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.001d).m66889b(BusinessType.AD_DRAW).m66886Q("ad_sdk_draw_material_load", "status").m66885A(abstractC14472a));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
