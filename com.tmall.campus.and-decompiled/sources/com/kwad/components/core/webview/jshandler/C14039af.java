package com.kwad.components.core.webview.jshandler;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.request.C13938a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15599by;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.af */
/* JADX INFO: loaded from: classes5.dex */
public final class C14039af implements InterfaceC15240a {
    private final C15229b apJ;
    private final boolean aqq = false;
    private AbstractC15096l<C13938a, AdResultData> aqr;

    public C14039af(C15229b c15229b) {
        this.apJ = c15229b;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getKsAdData";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (this.aqq) {
            AdTemplate adTemplate = this.apJ.getAdTemplate();
            ImpInfo impInfo = new ImpInfo(adTemplate.mAdScene);
            if (adTemplate.mAdScene != null) {
                impInfo.pageScene = r1.getPageScene();
            }
            impInfo.subPageScene = 106L;
            impInfo.adScene.setAdNum(12);
            impInfo.sdkExtraData = C15136e.m69177eX(adTemplate);
            m65034a(impInfo, interfaceC15242c);
            return;
        }
        if (this.apJ.m69501Pv()) {
            interfaceC15242c.onError(-1, "native adTemplate is null");
        } else {
            interfaceC15242c.mo64925b(new a(this.apJ.m69504iH()));
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        AbstractC15096l<C13938a, AdResultData> abstractC15096l = this.aqr;
        if (abstractC15096l != null) {
            abstractC15096l.cancel();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65034a(final ImpInfo impInfo, final InterfaceC15242c interfaceC15242c) {
        AbstractC15096l<C13938a, AdResultData> abstractC15096l = this.aqr;
        if (abstractC15096l != null) {
            abstractC15096l.cancel();
        }
        AbstractC15096l<C13938a, AdResultData> abstractC15096l2 = new AbstractC15096l<C13938a, AdResultData>() { // from class: com.kwad.components.core.webview.jshandler.af.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: pe, reason: merged with bridge method [inline-methods] */
            public C13938a createRequest() {
                return new C13938a(impInfo);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            /* JADX INFO: renamed from: aj, reason: merged with bridge method [inline-methods] */
            public AdResultData parseData(String str) {
                JSONObject jSONObject = new JSONObject(str);
                AdResultData adResultData = new AdResultData(impInfo.adScene);
                adResultData.parseJson(jSONObject);
                return adResultData;
            }
        };
        this.aqr = abstractC15096l2;
        abstractC15096l2.request(new AbstractC15099o<C13938a, AdResultData>() { // from class: com.kwad.components.core.webview.jshandler.af.2
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str) {
                m65040o(i, str);
            }

            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m65039n((AdResultData) baseResultData);
            }

            /* JADX INFO: renamed from: n */
            private void m65039n(@NonNull final AdResultData adResultData) {
                if (adResultData.isAdResultDataEmpty()) {
                    StringBuilder sb = new StringBuilder("onError:");
                    Object[] objArr = new Object[2];
                    objArr[0] = Integer.valueOf(C15085e.aTe.errorCode);
                    objArr[1] = TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg;
                    sb.append(String.format("code:%s__msg:%s", objArr));
                    C14994c.m68247d("WebCardGetKsAdDataHandler", sb.toString());
                    C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.af.2.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            interfaceC15242c.mo64925b(adResultData);
                        }
                    });
                    return;
                }
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.af.2.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        interfaceC15242c.mo64925b(adResultData);
                    }
                });
            }

            /* JADX INFO: renamed from: o */
            private void m65040o(int i, String str) {
                C14994c.m68247d("WebCardGetKsAdDataHandler", "requestAggregateAd onError code:" + i + " msg: " + str);
                C14039af.this.m65036a(interfaceC15242c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m65036a(final InterfaceC15242c interfaceC15242c) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.af.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdResultData adResultData = new AdResultData();
                adResultData.setAdTemplateList(new ArrayList());
                interfaceC15242c.mo64925b(adResultData);
            }
        });
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.af$a */
    public static final class a implements InterfaceC14555b {
        AdResultData mAdResultData;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
        }

        public a(AdResultData adResultData) {
            this.mAdResultData = adResultData;
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject json;
            AdResultData adResultData = this.mAdResultData;
            if (adResultData == null || (json = adResultData.toJson()) == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (AdTemplate adTemplate : this.mAdResultData.getAdTemplateList()) {
                if (!TextUtils.isEmpty(adTemplate.mOriginJString)) {
                    try {
                        jSONArray.put(new JSONObject(adTemplate.mOriginJString));
                    } catch (JSONException e) {
                        C14994c.printStackTrace(e);
                        jSONArray.put(adTemplate.toJson());
                    }
                } else {
                    jSONArray.put(adTemplate.toJson());
                }
            }
            C15548ac.putValue(json, "impAdInfo", jSONArray);
            return json;
        }
    }
}
