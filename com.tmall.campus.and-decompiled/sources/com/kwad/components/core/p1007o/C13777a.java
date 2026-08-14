package com.kwad.components.core.p1007o;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.request.C13938a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.o.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13777a extends AbstractC15096l<C13938a, AdResultData> {
    private ImpInfo abn;

    public C13777a(ImpInfo impInfo) {
        this.abn = impInfo;
    }

    @Override // com.kwad.sdk.core.network.AbstractC15071a
    @NonNull
    /* JADX INFO: renamed from: pe */
    public C13938a createRequest() {
        return new C13938a(this.abn);
    }

    @Override // com.kwad.sdk.core.network.AbstractC15096l
    @NonNull
    /* JADX INFO: renamed from: aj */
    public AdResultData parseData(String str) {
        JSONObject jSONObject = new JSONObject(str);
        AdResultData adResultData = new AdResultData(this.abn.adScene);
        adResultData.parseJson(jSONObject);
        return adResultData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.AbstractC15096l
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void afterParseData(AdResultData adResultData) {
        super.afterParseData(adResultData);
        m63968p(adResultData);
    }

    /* JADX INFO: renamed from: p */
    private static void m63968p(AdResultData adResultData) {
        for (AdTemplate adTemplate : adResultData.getProceedTemplateList()) {
            AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
            if (C15132a.m68880bj(adInfoM69168eO)) {
                if (C15132a.m68877bg(adInfoM69168eO).size() == 0) {
                    C13823a.m64115vL().m64139j(adTemplate, 21005);
                }
            } else if (C15132a.m68885bo(adInfoM69168eO) && TextUtils.isEmpty(C15132a.m68775M(adInfoM69168eO))) {
                C13823a.m64115vL().m64139j(adTemplate, 21006);
            }
        }
    }

    @Override // com.kwad.sdk.core.network.AbstractC15071a
    public ExecutorService getExecutor() {
        return GlobalThreadPools.m69222Oe();
    }
}
