package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14147q;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13312d implements InterfaceC15240a {

    /* JADX INFO: renamed from: BU */
    private a f56773BU;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo61207a(C14147q c14147q);
    }

    /* JADX INFO: renamed from: a */
    public final void m61206a(a aVar) {
        this.f56773BU = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "clickCall";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C14147q c14147q = new C14147q();
        try {
            c14147q.parseJson(new JSONObject(str));
            a aVar = this.f56773BU;
            if (aVar != null) {
                aVar.mo61207a(c14147q);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f56773BU = null;
    }
}
