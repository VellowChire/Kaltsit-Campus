package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C14126v implements InterfaceC15240a {
    private a atW;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.v$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo65189b(C14144n c14144n);
    }

    /* JADX INFO: renamed from: a */
    public final void m65188a(a aVar) {
        this.atW = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "updateVideoMuteState";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (this.atW != null) {
            C14144n c14144n = new C14144n();
            try {
                c14144n.parseJson(new JSONObject(str));
                this.atW.mo65189b(c14144n);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.atW = null;
    }
}
