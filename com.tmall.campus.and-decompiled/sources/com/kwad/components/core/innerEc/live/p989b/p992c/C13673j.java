package com.kwad.components.core.innerEc.live.p989b.p992c;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.base.C13675b;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13661a;
import com.kwad.components.core.innerEc.live.p998h.C13713a;
import com.kwad.components.core.innerEc.live.p999i.C13718e;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.EmptyResultData;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.c.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C13673j extends C13661a {

    /* JADX INFO: renamed from: TQ */
    private AdTemplate f59062TQ;

    @Override // com.kwad.components.core.innerEc.live.p989b.p990a.C13661a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f59062TQ = this.f58883Ub.mAdTemplate;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        m63674sB();
    }

    /* JADX INFO: renamed from: sB */
    private void m63674sB() {
        new AbstractC15096l<C13713a, EmptyResultData>() { // from class: com.kwad.components.core.innerEc.live.b.c.j.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m63675aL(str);
            }

            @NonNull
            /* JADX INFO: renamed from: aL */
            private static EmptyResultData m63675aL(String str) {
                JSONObject jSONObject = new JSONObject(str);
                EmptyResultData emptyResultData = new EmptyResultData();
                emptyResultData.parseJson(jSONObject);
                return emptyResultData;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: sC, reason: merged with bridge method [inline-methods] */
            public C13713a createRequest() {
                C13675b c13675bM63683aE = C13675b.m63679rv().m63682aD(C13718e.m63762aM(C13673j.this.f59062TQ)).m63681aC(C13718e.m63763aN(C13673j.this.f59062TQ)).m63683aE(C13718e.getKwaiUserId());
                C14994c.m68247d("LiveStopPlayPresenter", "liveParam: " + c13675bM63683aE.toString());
                Map mapM63463rj = C13637f.m63463rj();
                if (mapM63463rj == null) {
                    mapM63463rj = new HashMap();
                }
                return new C13713a(c13675bM63683aE, mapM63463rj);
            }
        }.request(new AbstractC15099o<C13713a, EmptyResultData>() { // from class: com.kwad.components.core.innerEc.live.b.c.j.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C13713a c13713a, @NonNull EmptyResultData emptyResultData) {
                super.onSuccess(c13713a, emptyResultData);
                C14994c.m68247d("LiveStopPlayPresenter", "requestStopPlay success");
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13713a c13713a, int i, String str) {
                super.onError(c13713a, i, str);
                C14994c.m68247d("LiveStopPlayPresenter", "requestStartPlay error");
            }
        });
    }
}
