package com.kwad.sdk.commercial.convert;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.convert.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14479e {
    /* JADX INFO: renamed from: a */
    private static void m66879a(final SceneImpl sceneImpl, final AbstractC14472a abstractC14472a) {
        GlobalThreadPools.m69226Oi().execute(new Runnable() { // from class: com.kwad.sdk.commercial.convert.e.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.001d).m66889b(C14484e.m66912ds(sceneImpl.getAdStyle())).m66886Q("ad_convert_method_call", "method_name").m66885A(abstractC14472a));
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static void m66883d(SceneImpl sceneImpl) {
        try {
            m66879a(sceneImpl, C14476b.m66864Iq().m66867dt("loadRequest").m66866dA(sceneImpl.getAdNum()).setPosId(sceneImpl.getPosId()));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m66882c(SceneImpl sceneImpl, String str) {
        try {
            m66879a(sceneImpl, C14476b.m66864Iq().m66867dt("requestStart").m66866dA(sceneImpl.getAdNum()).m66868du(str).setPosId(sceneImpl.getPosId()));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66880a(SceneImpl sceneImpl, String str, String str2) {
        try {
            m66879a(sceneImpl, C14476b.m66864Iq().m66867dt("requestFinish").m66866dA(sceneImpl.getAdNum()).m66868du(str).m66869dv(str2).setPosId(sceneImpl.getPosId()));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66881b(SceneImpl sceneImpl, int i) {
        try {
            m66879a(sceneImpl, C14476b.m66864Iq().m66867dt("dataReady").m66866dA(i));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66878a(int i, int i2, String str, String str2) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66889b(C14484e.m66912ds(i)).m66886Q("ad_convert_method_call", "method_name").m66885A(C14476b.m66864Iq().m66867dt("requestError").m66868du(str2).setErrorCode(C14484e.m66913dt(i2)).setErrorMsg(str)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
