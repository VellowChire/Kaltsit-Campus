package com.kwad.sdk.crash.online.monitor;

import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.online.monitor.block.C15299e;
import com.kwad.sdk.crash.online.monitor.p1144a.C15290a;
import com.kwad.sdk.crash.online.monitor.p1144a.C15292c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.online.monitor.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15289a {
    private static volatile boolean hasInit = false;

    public static /* synthetic */ boolean access$002(boolean z) {
        hasInit = true;
        return true;
    }

    /* JADX INFO: renamed from: dC */
    public static void m69723dC(final String str) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.crash.online.monitor.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C15289a.hasInit) {
                    return;
                }
                C14994c.m68247d("perfMonitor.MonitorManager", "configStr:" + str);
                C15292c c15292cM69724gt = C15289a.m69724gt(str);
                C14994c.m68247d("perfMonitor.MonitorManager", c15292cM69724gt.toJson().toString());
                C15299e.m69749d(c15292cM69724gt.bfC);
                C15289a.access$002(true);
            }
        });
    }

    /* JADX INFO: renamed from: gt */
    public static C15292c m69724gt(String str) {
        if (TextUtils.isEmpty(str)) {
            return m69722Qv();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C15292c c15292c = new C15292c();
            c15292c.parseJson(jSONObject);
            return c15292c;
        } catch (Exception e) {
            C14994c.m68257w("perfMonitor.MonitorManager", e);
            return m69722Qv();
        }
    }

    /* JADX INFO: renamed from: Qv */
    private static C15292c m69722Qv() {
        C15292c c15292c = new C15292c();
        C15290a c15290a = new C15290a();
        c15292c.bfC = c15290a;
        c15290a.bft = 5;
        return c15292c;
    }
}
