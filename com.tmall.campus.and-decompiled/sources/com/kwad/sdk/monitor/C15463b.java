package com.kwad.sdk.monitor;

import androidx.annotation.Nullable;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.p1151g.AbstractC15342b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15621i;
import com.kwai.adclient.kscommerciallogger.model.C15673a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.monitor.b */
/* JADX INFO: loaded from: classes5.dex */
public class C15463b {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: renamed from: com.kwad.sdk.monitor.b$a */
    @KsJson
    public static class a extends AbstractC14472a {
        public String bdL;
        public int bjg;
        public String sdkVersion;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.monitor.b$b */
    @KsJson
    public static class b extends AbstractC14472a {
        public int bjh;
        public String bji;
        public String bjj;
        public String bjk;
        public String bjl;
        public String bjm;
    }

    /* JADX INFO: renamed from: Sx */
    public static void m70388Sx() {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.monitor.b.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15463b.m70389Sy();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sy */
    public static void m70389Sy() {
        a aVarM70390a;
        JSONObject jSONObject = (JSONObject) C14969e.m68124JS().getAppConfigData(null, new AbstractC15342b<JSONObject, JSONObject>() { // from class: com.kwad.sdk.monitor.b.2
            @Override // com.kwad.sdk.p1151g.AbstractC15342b
            public final /* synthetic */ JSONObject apply(JSONObject jSONObject2) {
                return m70392p(jSONObject2);
            }

            /* JADX INFO: renamed from: p */
            private static JSONObject m70392p(JSONObject jSONObject2) {
                return jSONObject2.optJSONObject("sdkTTPerfMonitor");
            }
        });
        if (jSONObject == null) {
            return;
        }
        b bVar = new b();
        try {
            bVar.parseJson(jSONObject);
            if (bVar.bjh == 1 && (aVarM70390a = m70390a(ServiceProvider.getContext().getClassLoader(), bVar)) != null) {
                C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_tt_sdk_info", C3770a.f5518t).m66885A(aVarM70390a).m66888a(C15673a.buA));
            }
        } catch (Throwable unused) {
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static a m70390a(ClassLoader classLoader, b bVar) {
        Class<?> clsM70791a = C15547ab.m70791a(bVar.bji, classLoader);
        if (clsM70791a == null) {
            return null;
        }
        a aVar = new a();
        aVar.bjg = C15547ab.classExists(bVar.bjj) ? 1 : 0;
        Object objCallStaticMethod = C15547ab.callStaticMethod(clsM70791a, bVar.bjk, new Object[0]);
        aVar.sdkVersion = (String) C15547ab.callMethod(objCallStaticMethod, bVar.bjl, new Object[0]);
        aVar.bdL = (String) C15547ab.callMethod(objCallStaticMethod, bVar.bjm, new Object[0]);
        return aVar;
    }
}
