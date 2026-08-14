package com.kwad.sdk.core.webview.request;

import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.core.network.C15100p;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.request.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15258a extends AbstractC15084d {
    private String bdl;
    private String mUrl;

    public C15258a(String str, String str2, String str3) {
        JSONObject jSONObject;
        this.mUrl = str;
        this.bdl = str2;
        try {
            jSONObject = new JSONObject(str3);
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
            jSONObject = null;
        }
        C14994c.m68247d("WebCardGetDataRequest", "mBodyParams1 size=" + this.mBodyParams.length());
        if (jSONObject != null) {
            C14994c.m68247d("WebCardGetDataRequest", "paramsJsonObj=" + jSONObject.toString());
        }
        C15548ac.m70817a(this.mBodyParams, jSONObject, true);
        C14994c.m68247d("WebCardGetDataRequest", "mBodyParams2 size=" + this.mBodyParams.length());
        addHeader("user-agent", C15100p.getUserAgent());
        C14994c.m68247d("WebCardGetDataRequest", "user-agent" + C15100p.getUserAgent());
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public String getUrl() {
        return C15352i.m69947EI() + this.mUrl;
    }
}
