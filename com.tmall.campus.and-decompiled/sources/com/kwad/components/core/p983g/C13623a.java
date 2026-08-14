package com.kwad.components.core.p983g;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.g.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13623a {

    /* JADX INFO: renamed from: RY */
    public static int f58766RY;

    /* JADX INFO: renamed from: RZ */
    public static AtomicInteger f58767RZ = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public static void m63383a(final BusinessType businessType) {
        GlobalThreadPools.m69226Oi().execute(new Runnable() { // from class: com.kwad.components.core.g.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    String strM68162KN = C14969e.m68162KN();
                    if (strM68162KN == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(strM68162KN);
                    boolean zOptBoolean = jSONObject.optBoolean("isCheatUser", false);
                    boolean zOptBoolean2 = jSONObject.optBoolean("enableAdClientCheaterReport", false);
                    C13623a.f58766RY = jSONObject.optInt("maxCollectCount", 0);
                    if (zOptBoolean2 && C13623a.f58767RZ.incrementAndGet() <= C13623a.f58766RY) {
                        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(1.0d).m66889b(businessType).m66886Q("ad_sdk_feature_info_collect", "default_type").m66895i(C13624b.m63391qV().m63393aI(zOptBoolean).m63394aU(C13623a.f58766RY).toJson()));
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
    }
}
