package com.kwad.components.core.urlReplace;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.response.model.BaseResultData;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.urlReplace.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13986c {

    /* JADX INFO: renamed from: SO */
    private AbstractC15096l<C13985b, MarketUrlReplaceData> f59399SO;

    /* JADX INFO: renamed from: a */
    public final void m64770a(final String str, final InterfaceC13984a interfaceC13984a) {
        AbstractC15096l<C13985b, MarketUrlReplaceData> abstractC15096l = new AbstractC15096l<C13985b, MarketUrlReplaceData>() { // from class: com.kwad.components.core.urlReplace.c.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str2) {
                return m64772bk(str2);
            }

            @NonNull
            /* JADX INFO: renamed from: bk */
            private static MarketUrlReplaceData m64772bk(String str2) {
                JSONObject jSONObject = new JSONObject(str2);
                MarketUrlReplaceData marketUrlReplaceData = new MarketUrlReplaceData();
                marketUrlReplaceData.parseJson(jSONObject);
                return marketUrlReplaceData;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: wC, reason: merged with bridge method [inline-methods] */
            public C13985b createRequest() {
                return new C13985b(str);
            }
        };
        this.f59399SO = abstractC15096l;
        abstractC15096l.request(new AbstractC15099o<C13985b, MarketUrlReplaceData>() { // from class: com.kwad.components.core.urlReplace.c.2
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m64774a((MarketUrlReplaceData) baseResultData);
            }

            /* JADX INFO: renamed from: a */
            private void m64774a(@NonNull MarketUrlReplaceData marketUrlReplaceData) {
                if (marketUrlReplaceData.isParseSuccess() && marketUrlReplaceData.isReplaceSuccess()) {
                    interfaceC13984a.onSuccess(marketUrlReplaceData.getMiMarketUrl());
                }
            }
        });
    }

    /* JADX INFO: renamed from: wB */
    public final void m64771wB() {
        AbstractC15096l<C13985b, MarketUrlReplaceData> abstractC15096l = this.f59399SO;
        if (abstractC15096l != null) {
            abstractC15096l.cancel();
            this.f59399SO = null;
        }
    }
}
