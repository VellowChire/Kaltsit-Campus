package com.kwad.components.core.innerEc;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.response.model.BaseResultData;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13635d {

    /* JADX INFO: renamed from: SO */
    private AbstractC15096l<C13632b, InnerEcLoginBindResultDate> f58822SO;

    /* JADX INFO: renamed from: a */
    public final void m63433a(final String str, final InterfaceC13634c interfaceC13634c, final String str2) {
        AbstractC15096l<C13632b, InnerEcLoginBindResultDate> abstractC15096l = new AbstractC15096l<C13632b, InnerEcLoginBindResultDate>() { // from class: com.kwad.components.core.innerEc.d.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str3) {
                return m63434ay(str3);
            }

            @NonNull
            /* JADX INFO: renamed from: ay */
            private static InnerEcLoginBindResultDate m63434ay(String str3) {
                JSONObject jSONObject = new JSONObject(str3);
                InnerEcLoginBindResultDate innerEcLoginBindResultDate = new InnerEcLoginBindResultDate();
                innerEcLoginBindResultDate.parseJson(jSONObject);
                return innerEcLoginBindResultDate;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: rd, reason: merged with bridge method [inline-methods] */
            public C13632b createRequest() {
                return new C13632b(str, str2);
            }
        };
        this.f58822SO = abstractC15096l;
        abstractC15096l.request(new AbstractC15099o<C13632b, InnerEcLoginBindResultDate>() { // from class: com.kwad.components.core.innerEc.d.2
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m63436a((InnerEcLoginBindResultDate) baseResultData);
            }

            /* JADX INFO: renamed from: a */
            private void m63436a(@NonNull InnerEcLoginBindResultDate innerEcLoginBindResultDate) {
                if (interfaceC13634c != null) {
                    if (innerEcLoginBindResultDate.isParseSuccess()) {
                        interfaceC13634c.mo63431a(innerEcLoginBindResultDate.getData());
                    } else {
                        interfaceC13634c.mo63432rc();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13632b c13632b, int i, String str3) {
                super.onError(c13632b, i, str3);
                InterfaceC13634c interfaceC13634c2 = interfaceC13634c;
                if (interfaceC13634c2 != null) {
                    interfaceC13634c2.mo63432rc();
                }
            }
        });
    }
}
