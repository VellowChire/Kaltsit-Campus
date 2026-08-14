package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14148r;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13319k implements InterfaceC15240a {

    /* JADX INFO: renamed from: Cb */
    private a f56780Cb;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.k$a */
    public interface a {
        /* JADX INFO: renamed from: d */
        void mo61215d(C14148r c14148r);
    }

    /* JADX INFO: renamed from: a */
    public final void m61214a(a aVar) {
        this.f56780Cb = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "showPlayEnd";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (this.f56780Cb != null) {
            C14148r c14148r = new C14148r();
            try {
                c14148r.parseJson(new JSONObject(str));
                this.f56780Cb.mo61215d(c14148r);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f56780Cb = null;
    }
}
