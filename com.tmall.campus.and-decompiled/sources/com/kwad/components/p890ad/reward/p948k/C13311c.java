package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.c */
/* JADX INFO: loaded from: classes5.dex */
public class C13311c implements InterfaceC15240a {

    /* JADX INFO: renamed from: BT */
    private a f56772BT;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.c$a */
    public interface a {
    }

    /* JADX INFO: renamed from: kt */
    public void mo61205kt() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "callButtonImpressionWhenPlay";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        mo61205kt();
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f56772BT = null;
    }
}
