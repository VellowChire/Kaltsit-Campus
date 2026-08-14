package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C14124t implements InterfaceC15240a {
    private a atU;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.t$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo65186b(C14151u c14151u);
    }

    /* JADX INFO: renamed from: a */
    public final void m65185a(a aVar) {
        this.atU = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "skipVideo";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (this.atU != null) {
            C14151u c14151u = new C14151u();
            try {
                try {
                    c14151u.parseJson(new JSONObject(str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            } finally {
                this.atU.mo65186b(c14151u);
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.atU = null;
    }
}
