package com.kwad.components.core.webview.jshandler.p1041a;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.webview.jshandler.C14074e;
import com.kwad.sdk.core.response.p1125a.C15131a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14028a extends C14074e {

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a.a$a */
    @KsJson
    public static class a extends C15131a {
        public String arX;
    }

    @Override // com.kwad.components.core.webview.jshandler.C14074e, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "checkAppInstalled";
    }

    @Override // com.kwad.components.core.webview.jshandler.C14074e
    /* JADX INFO: renamed from: bC */
    public final String mo65011bC(String str) {
        try {
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            return aVar.arX;
        } catch (Throwable unused) {
            return null;
        }
    }
}
