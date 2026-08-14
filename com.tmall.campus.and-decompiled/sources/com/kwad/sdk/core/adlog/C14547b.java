package com.kwad.sdk.core.adlog;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C15349h;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.core.adlog.p1101a.C14544a;
import com.kwad.sdk.core.adlog.p1101a.C14545b;
import com.kwad.sdk.core.adlog.p1102b.C14550c;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.network.C15081c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.core.track.C15166a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15599by;
import com.taobao.android.dinamicx.DXError;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14547b {
    /* JADX INFO: renamed from: a */
    public static void m67077a(@NonNull final C14553a c14553a) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.adlog.b.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14543a c14543a = new C14543a(c14553a);
                C14547b.m67078a(c14543a.getUrl(), c14543a.getBody(), c14553a, null);
            }
        });
    }

    /* JADX INFO: renamed from: IS */
    public static void m67076IS() {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.adlog.b.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14544a c14544aM67072IY = C14545b.m67065IV().m67072IY();
                if (c14544aM67072IY != null) {
                    JSONObject jSONObject = c14544aM67072IY.aLM;
                    C15548ac.putValue(jSONObject, "retryCount", c14544aM67072IY.retryCount);
                    C15548ac.putValue(jSONObject, "cacheType", 1);
                    C14547b.m67078a(c14544aM67072IY.url, jSONObject, c14544aM67072IY.aLN, c14544aM67072IY);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m67078a(String str, JSONObject jSONObject, @NonNull C14553a c14553a, @Nullable C14544a c14544a) {
        AdTemplate adTemplate = c14553a.adTemplate;
        int i = c14553a.aKI;
        try {
            C14550c.m67101a(adTemplate, i, c14544a);
            if (!C15562aq.isNetworkConnected(ServiceProvider.getContext())) {
                C14994c.m68256w("AdLogRequestManager", "no network while report log");
                C14550c.m67102a(adTemplate, i, str, DXError.DX_ERROR_CODE_AST_EVENT_EXECUTE_EXCEPTION, "no network", c14544a);
                C14545b.m67065IV().m67073a(c14544a, str, jSONObject, c14553a, DXError.DX_ERROR_CODE_AST_EVENT_EXECUTE_EXCEPTION, "no network");
                return;
            }
            if (C15599by.m71281ir(str)) {
                C14550c.m67106b(adTemplate, i, str, 100001, "", c14544a);
                return;
            }
            C15081c c15081cDoPost = C15349h.m69943EG().doPost(str, (Map<String, String>) null, jSONObject);
            AdLogRequestResult adLogRequestResult = new AdLogRequestResult();
            adLogRequestResult.parseResult(c15081cDoPost.aSY);
            int i2 = c15081cDoPost.code;
            if (i2 != 200) {
                int iM66913dt = C14484e.m66913dt(i2);
                String str2 = c15081cDoPost.aSY;
                C14550c.m67108d(adTemplate, i, str, iM66913dt, str2, c14544a);
                C14545b.m67065IV().m67073a(c14544a, str, jSONObject, c14553a, iM66913dt, str2);
                return;
            }
            if (adLogRequestResult.isResultOk()) {
                C14550c.m67105b(adTemplate, i, c14544a);
                m67079b(c14553a);
                C14545b.m67065IV().m67071IW();
                return;
            }
            if (adLogRequestResult.isCheatingFlow()) {
                adTemplate.setCheatingFlow(adLogRequestResult.isCheatingFlow());
                C14550c.m67107c(adTemplate, i, str, adLogRequestResult.result, adLogRequestResult.errorMsg, c14544a);
                return;
            }
            int i3 = adLogRequestResult.result;
            String str3 = adLogRequestResult.errorMsg;
            C14994c.m68256w("AdLogRequestManager", "request fail code:" + i3 + ", errorMsg:" + str3 + ", url=" + str);
            C14550c.m67107c(adTemplate, i, str, i3, str3, c14544a);
            C14545b.m67065IV().m67073a(c14544a, str, jSONObject, c14553a, i3, str3);
        } catch (Throwable th) {
            C14550c.m67106b(adTemplate, i, "", 100000, C15599by.m71284y(th), c14544a);
            C14994c.printStackTrace(th);
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m67079b(@NonNull C14553a c14553a) {
        try {
            C15166a.m69257e(c14553a);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
