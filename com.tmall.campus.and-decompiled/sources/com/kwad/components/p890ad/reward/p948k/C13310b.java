package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13310b implements InterfaceC15240a {

    /* JADX INFO: renamed from: BS */
    private a f56771BS;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.b$a */
    public interface a {
    }

    /* JADX INFO: renamed from: kt */
    public void mo61204kt() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "callButtonImpressionWhenFinish";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        mo61204kt();
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f56771BS = null;
    }
}
