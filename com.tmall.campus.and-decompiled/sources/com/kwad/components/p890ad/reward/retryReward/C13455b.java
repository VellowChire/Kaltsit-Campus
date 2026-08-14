package com.kwad.components.p890ad.reward.retryReward;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.retryReward.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13455b {
    /* JADX INFO: renamed from: a */
    public static void m62125a(C13459f c13459f) {
        m62126a(c13459f.mAdTemplate, C13456c.m62133kE().m62138c(c13459f).m62136aq(1), false);
    }

    /* JADX INFO: renamed from: b */
    public static void m62129b(C13459f c13459f) {
        if (c13459f == null) {
            return;
        }
        m62126a(c13459f.mAdTemplate, C13456c.m62133kE().m62138c(c13459f).m62136aq(2), false);
    }

    /* JADX INFO: renamed from: ac */
    public static void m62127ac(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return;
        }
        m62126a(adTemplate, C13456c.m62133kE().m62135ae(adTemplate).m62136aq(4), false);
    }

    /* JADX INFO: renamed from: ad */
    public static void m62128ad(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return;
        }
        m62126a(adTemplate, C13456c.m62133kE().m62135ae(adTemplate).m62136aq(3), false);
    }

    /* JADX INFO: renamed from: kC */
    public static void m62131kC() {
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66889b(BusinessType.AD_REWARD).m66886Q("ad_sdk_reward_retry_task_performance", "status").m66885A(C13456c.m62133kE().m62136aq(5)));
    }

    /* JADX INFO: renamed from: kD */
    public static void m62132kD() {
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66889b(BusinessType.AD_REWARD).m66886Q("ad_sdk_reward_retry_task_performance", "status").m66885A(C13456c.m62133kE().m62136aq(6)));
    }

    /* JADX INFO: renamed from: i */
    public static void m62130i(int i, String str) {
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.1d).m66889b(BusinessType.AD_REWARD).m66886Q("ad_sdk_reward_retry_task_performance", "status").m66885A(C13456c.m62133kE().m62136aq(7).setErrorMsg(str).setErrorCode(i)));
    }

    /* JADX INFO: renamed from: a */
    private static void m62126a(AdTemplate adTemplate, AbstractC14472a abstractC14472a, boolean z) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_reward_retry_task_performance", "status").m66885A(abstractC14472a));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
