package com.kwad.components.core.webview.jshandler;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.webview.tachikoma.p1044c.C14141k;
import com.kwad.sdk.core.p1100a.C14537c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.crash.utils.C15319a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C14075f implements InterfaceC15240a {

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.f$a */
    @KsJson
    public static class a extends C15131a {
        public String data;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "base64";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C14141k c14141k = new C14141k();
        try {
            c14141k.parseJson(new JSONObject(str));
        } catch (Exception unused) {
        }
        a aVar = new a();
        if (TextUtils.isEmpty(c14141k.data)) {
            aVar.data = "";
        } else {
            aVar.data = new String(C14537c.m67038LN().encode(c14141k.data.getBytes()), C15319a.UTF_8);
        }
        interfaceC15242c.mo64925b(aVar);
    }
}
