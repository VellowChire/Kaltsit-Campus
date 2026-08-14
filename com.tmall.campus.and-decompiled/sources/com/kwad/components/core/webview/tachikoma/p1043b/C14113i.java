package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C14113i implements InterfaceC15240a {
    private a atN;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.i$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo60244a(C15252a c15252a);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14113i(a aVar) {
        this.atN = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "notifyClickAd";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C15252a c15252a = new C15252a();
        try {
            c15252a.parseJson(new JSONObject(str));
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
        }
        a aVar = this.atN;
        if (aVar != null) {
            aVar.mo60244a(c15252a);
        }
    }
}
