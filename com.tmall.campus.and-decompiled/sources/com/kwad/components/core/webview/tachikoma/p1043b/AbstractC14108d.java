package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14137g;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14108d implements InterfaceC15240a {
    /* JADX INFO: renamed from: a */
    public abstract void mo64963a(C14137g c14137g);

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "commonLog";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C14137g c14137g = new C14137g();
        try {
            c14137g.parseJson(new JSONObject(str));
            mo64963a(c14137g);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
