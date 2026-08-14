package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ay */
/* JADX INFO: loaded from: classes5.dex */
public final class C14058ay implements InterfaceC15240a {
    private InterfaceC15242c apx;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ay$a */
    @KsJson
    public static final class a extends C15131a implements InterfaceC14555b {
        public String aru;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerFocusListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.apx = interfaceC15242c;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.apx = null;
    }

    /* JADX INFO: renamed from: bl */
    public final void m65086bl(boolean z) {
        if (z) {
            m65085aG("windowFocusGet");
        } else {
            m65085aG("windowFocusLost");
        }
    }

    /* JADX INFO: renamed from: aG */
    private void m65085aG(String str) {
        if (this.apx != null) {
            a aVar = new a();
            aVar.aru = str;
            this.apx.mo64925b(aVar);
        }
    }
}
