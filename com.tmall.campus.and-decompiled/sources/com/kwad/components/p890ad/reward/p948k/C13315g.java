package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14136f;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13315g implements InterfaceC15240a {

    /* JADX INFO: renamed from: BZ */
    private int f56778BZ;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C13315g(int i) {
        this.f56778BZ = i;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C14136f c14136f = new C14136f();
        c14136f.aul = this.f56778BZ;
        interfaceC15242c.mo64925b(c14136f);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getCloseDelaySeconds";
    }
}
