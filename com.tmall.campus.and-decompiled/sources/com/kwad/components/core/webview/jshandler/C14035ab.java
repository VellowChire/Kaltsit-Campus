package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1014f.p1015a.C13784a;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.model.WebViewCommercialMsg;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ab */
/* JADX INFO: loaded from: classes5.dex */
public final class C14035ab implements InterfaceC15240a {
    private C15229b apJ;

    public C14035ab() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14035ab(C15229b c15229b) {
        this.apJ = c15229b;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "commercialLog";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C15229b c15229b;
        AdTemplate adTemplate;
        AdResultData adResultDataM63974bp;
        try {
            C14994c.m68247d("CommercialLogHandler", "handleJsCall : " + str);
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("adCacheId");
            AdInfo adInfoM69146s = (iOptInt == 0 || (adResultDataM63974bp = C13784a.m63974bp(iOptInt)) == null) ? null : C15134c.m69146s(adResultDataM63974bp);
            if (adInfoM69146s == null && (c15229b = this.apJ) != null && (adTemplate = c15229b.getAdTemplate()) != null) {
                adInfoM69146s = C15136e.m69168eO(adTemplate);
            }
            WebViewCommercialMsg webViewCommercialMsg = new WebViewCommercialMsg(adInfoM69146s);
            webViewCommercialMsg.parseJson(jSONObject);
            m65024a(webViewCommercialMsg);
            interfaceC15242c.mo64925b(null);
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
            interfaceC15242c.onError(-1, e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m65024a(@NonNull WebViewCommercialMsg webViewCommercialMsg) {
        C14994c.m68247d("CommercialLogHandler", "handleH5Log actionType actionType" + webViewCommercialMsg.category);
        C14471c.m66778a(webViewCommercialMsg.category, webViewCommercialMsg);
    }
}
