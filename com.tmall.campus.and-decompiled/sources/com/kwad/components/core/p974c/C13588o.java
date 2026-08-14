package com.kwad.components.core.p974c;

import androidx.annotation.NonNull;
import com.kwad.components.core.p1007o.C13777a;
import com.kwad.components.core.request.C13938a;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.p890ad.p892b.InterfaceC13037i;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.response.model.AdResultData;

/* JADX INFO: renamed from: com.kwad.components.core.c.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C13588o implements InterfaceC13576c {
    @Override // com.kwad.components.core.p974c.InterfaceC13576c
    public final String getName() {
        return "StrategyNetworkOnlyFetcher";
    }

    @Override // com.kwad.components.core.p974c.InterfaceC13576c
    /* JADX INFO: renamed from: d */
    public final void mo63005d(C13951a c13951a) {
        m63060a(c13951a, new C13584k(c13951a));
    }

    /* JADX INFO: renamed from: a */
    public static void m63060a(final C13951a c13951a, @NonNull C13584k c13584k) {
        new C13777a(c13951a.abn) { // from class: com.kwad.components.core.c.o.1
            @Override // com.kwad.components.core.p1007o.C13777a, com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: pe */
            public final C13938a createRequest() {
                if (c13951a.getAdStyle() == 4) {
                    InterfaceC13037i interfaceC13037i = (InterfaceC13037i) C14513d.m67002f(InterfaceC13037i.class);
                    c13951a.ajM = interfaceC13037i.mo59043W();
                }
                return new C13938a(c13951a);
            }

            @Override // com.kwad.components.core.p1007o.C13777a, com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            /* JADX INFO: renamed from: aj, reason: merged with bridge method [inline-methods] */
            public final AdResultData parseData(String str) {
                AdResultData adResultDataCreateFromResponseJson = AdResultData.createFromResponseJson(str, c13951a.abn.adScene);
                adResultDataCreateFromResponseJson.setAdSource("network");
                return adResultDataCreateFromResponseJson;
            }
        }.request(c13584k);
    }
}
