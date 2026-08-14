package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14149s;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.r */
/* JADX INFO: loaded from: classes5.dex */
public class C14122r implements InterfaceC15240a {
    /* JADX INFO: renamed from: a */
    public void mo65183a(C14149s c14149s) {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "showTKDialog";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C14149s c14149s = new C14149s();
        try {
            c14149s.parseJson(new JSONObject(str));
            mo65183a(c14149s);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
