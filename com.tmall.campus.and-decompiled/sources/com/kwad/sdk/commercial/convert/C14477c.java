package com.kwad.sdk.commercial.convert;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.convert.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14477c {
    /* JADX INFO: renamed from: a */
    private static void m66870a(AdTemplate adTemplate, AbstractC14472a abstractC14472a) {
        abstractC14472a.setAdTemplate(adTemplate);
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.001d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_convert_method_call", "method_name").m66885A(abstractC14472a));
    }

    /* JADX INFO: renamed from: cg */
    public static void m66871cg(AdTemplate adTemplate) {
        try {
            m66870a(adTemplate, C14476b.m66864Iq().m66867dt("callShow"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: ch */
    public static void m66872ch(AdTemplate adTemplate) {
        try {
            m66870a(adTemplate, C14476b.m66864Iq().m66867dt("adShowSuccess"));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
