package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C13329u extends AbstractC14127w {
    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        super.mo59961a(str, interfaceC15242c);
        C14994c.m68256w("jky", "UpdateRewardTopBarHandler handleJsCall " + interfaceC15242c);
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w
    /* JADX INFO: renamed from: a */
    public final void mo61228a(InterfaceC14555b interfaceC14555b) {
        super.mo61228a(interfaceC14555b);
        C14994c.m68256w("jky", "UpdateRewardTopBarHandler setData " + interfaceC14555b);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "updateRewardTopBar";
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        super.onDestroy();
        C14994c.m68256w("jky", "UpdateRewardTopBarHandler destroy");
    }
}
