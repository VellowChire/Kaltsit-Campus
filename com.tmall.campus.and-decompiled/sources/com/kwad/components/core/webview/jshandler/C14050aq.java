package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.p1039a.C14015b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.aq */
/* JADX INFO: loaded from: classes5.dex */
public final class C14050aq implements InterfaceC15240a {
    private a ari;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.aq$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo59866a(C14015b c14015b);
    }

    public C14050aq(a aVar) {
        this.ari = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "openNewPage";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C14015b c14015b = new C14015b();
        try {
            c14015b.parseJson(new JSONObject(str));
            a aVar = this.ari;
            if (aVar != null) {
                aVar.mo59866a(c14015b);
            }
        } catch (Exception e) {
            interfaceC15242c.onError(-1, "");
            C14994c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.ari = null;
    }
}
