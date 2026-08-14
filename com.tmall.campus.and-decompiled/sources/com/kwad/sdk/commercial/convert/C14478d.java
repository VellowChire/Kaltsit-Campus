package com.kwad.sdk.commercial.convert;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15673a;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.convert.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14478d {
    /* JADX INFO: renamed from: B */
    private static void m66873B(final AbstractC14472a abstractC14472a) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.convert.d.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                try {
                    C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.001d).m66889b(BusinessType.OTHER).m66886Q("ad_sdk_link_time", "status").m66885A(abstractC14472a).m66888a(C15673a.buA));
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m66874a(int i, long j, int i2) {
        m66873B(AdLinkMonitorMsg.obtain().setAdStyle(i).setDurationTime(j).setStatus(1).setMaterialLoadType(i2));
    }

    /* JADX INFO: renamed from: e */
    public static void m66876e(int i, long j) {
        m66873B(AdLinkMonitorMsg.obtain().setAdStyle(i).setDurationTime(j).setStatus(2));
    }

    /* JADX INFO: renamed from: f */
    public static void m66877f(int i, long j) {
        m66873B(AdLinkMonitorMsg.obtain().setAdStyle(i).setDurationTime(j).setStatus(3));
    }

    /* JADX INFO: renamed from: b */
    public static void m66875b(int i, int i2, long j) {
        m66873B(AdLinkMonitorMsg.obtain().setAdStyle(i).setDurationTime(j).setStatus(4).setRenderType(i2));
    }
}
