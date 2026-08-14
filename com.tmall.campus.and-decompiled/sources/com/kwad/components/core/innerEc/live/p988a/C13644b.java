package com.kwad.components.core.innerEc.live.p988a;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13644b implements InterfaceC15240a {

    /* JADX INFO: renamed from: TC */
    private final a f58863TC;

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.b$a */
    public interface a {
        /* JADX INFO: renamed from: aJ */
        void mo63484aJ(boolean z);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C13644b(a aVar) {
        this.f58863TC = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "explainCardHide";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        boolean zOptBoolean;
        if (this.f58863TC != null) {
            try {
                zOptBoolean = new JSONObject(str).optBoolean("isHide");
            } catch (Exception e) {
                C14994c.printStackTrace(e);
                zOptBoolean = false;
            }
            this.f58863TC.mo63484aJ(zOptBoolean);
        }
    }
}
