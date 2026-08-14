package com.kwad.components.p890ad.splashscreen.monitor;

import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15673a;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.monitor.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13504a {

    /* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.monitor.a$a */
    public static class a {

        /* JADX INFO: renamed from: Hp */
        private static final C13504a f57918Hp = new C13504a();
    }

    /* JADX INFO: renamed from: mt */
    public static C13504a m62360mt() {
        return a.f57918Hp;
    }

    /* JADX INFO: renamed from: d */
    private static void m62358d(AbstractC14472a abstractC14472a) {
        if (C15472o.m70427Gs().m70448Fx()) {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_splash_callback", "callback_type").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m62359e(AbstractC14472a abstractC14472a) {
        if (C15472o.m70427Gs().m70448Fx()) {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_splash_action", "action_type").m66889b(BusinessType.AD_SPLASH).m66885A(abstractC14472a).m66888a(C15673a.buA));
        }
    }

    /* JADX INFO: renamed from: ak */
    private static SplashMonitorInfo m62357ak(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        return new SplashMonitorInfo().setPreloadId(C15132a.m68876bf(adInfoM69168eO)).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setMaterialType(C15132a.m68879bi(adInfoM69168eO) ? 1 : 2).setAdTemplate(adTemplate);
    }

    /* JADX INFO: renamed from: z */
    public final void m62367z(@NonNull AdTemplate adTemplate) {
        m62358d(m62357ak(adTemplate).setCallbackType(1));
    }

    /* JADX INFO: renamed from: al */
    public final void m62362al(@NonNull AdTemplate adTemplate) {
        m62358d(m62357ak(adTemplate).setCallbackType(2));
    }

    /* JADX INFO: renamed from: A */
    public final void m62361A(@NonNull AdTemplate adTemplate) {
        m62358d(m62357ak(adTemplate).setCallbackType(3));
    }

    /* JADX INFO: renamed from: w */
    public final void m62366w(long j) {
        m62358d(new SplashMonitorInfo().setCallbackType(4).setPosId(j));
    }

    /* JADX INFO: renamed from: am */
    public final void m62363am(@NonNull AdTemplate adTemplate) {
        m62358d(m62357ak(adTemplate).setCallbackType(5));
    }

    /* JADX INFO: renamed from: an */
    public final void m62364an(@NonNull AdTemplate adTemplate) {
        m62359e(m62357ak(adTemplate).setActionType(1));
    }

    /* JADX INFO: renamed from: ao */
    public final void m62365ao(@NonNull AdTemplate adTemplate) {
        m62359e(m62357ak(adTemplate).setActionType(2));
    }
}
