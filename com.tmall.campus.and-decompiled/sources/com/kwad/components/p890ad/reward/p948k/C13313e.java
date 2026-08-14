package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13313e implements InterfaceC15240a {

    /* JADX INFO: renamed from: BV */
    private a f56774BV;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.e$a */
    public interface a {
        /* JADX INFO: renamed from: ks */
        void mo61209ks();
    }

    /* JADX INFO: renamed from: a */
    public final void m61208a(a aVar) {
        this.f56774BV = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "clickGift";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        a aVar = this.f56774BV;
        if (aVar != null) {
            aVar.mo61209ks();
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f56774BV = null;
    }
}
