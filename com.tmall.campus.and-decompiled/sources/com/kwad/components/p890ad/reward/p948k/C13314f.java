package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.f */
/* JADX INFO: loaded from: classes5.dex */
public class C13314f implements InterfaceC15240a {

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.f$a */
    @KsJson
    public static class a extends C15131a {

        /* JADX INFO: renamed from: BY */
        public boolean f56777BY;
    }

    /* JADX INFO: renamed from: W */
    public void mo61210W(boolean z) {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "closeVideo";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(final String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.k.f.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                boolean z;
                try {
                    a aVar = new a();
                    aVar.parseJson(new JSONObject(str));
                    z = aVar.f56777BY;
                } catch (Exception unused) {
                    z = false;
                }
                C13314f.this.mo61210W(z);
            }
        });
    }
}
