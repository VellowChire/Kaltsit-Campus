package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.model.RewardFraudVerifyRespInfo;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C13326r implements InterfaceC15240a {

    /* JADX INFO: renamed from: ua */
    private WeakReference<C13290g> f56789ua;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.r$a */
    @KsJson
    public static class a extends C15131a {

        /* JADX INFO: renamed from: Cg */
        public RewardFraudVerifyRespInfo.FraudDataInfo f56790Cg;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C13326r(WeakReference<C13290g> weakReference) {
        this.f56789ua = weakReference;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "rewardFraudVerify";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        WeakReference<C13290g> weakReference = this.f56789ua;
        C13290g c13290g = weakReference != null ? weakReference.get() : null;
        try {
            JSONObject jSONObject = new JSONObject(str);
            a aVar = new a();
            aVar.parseJson(jSONObject);
            c13290g.f56627sW = aVar.f56790Cg.isFraud() ? 3 : 2;
            c13290g.f56628sX = aVar.f56790Cg.getCode();
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }
}
