package com.kwad.components.core.innerEc.live.p988a;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13645c extends AbstractC14127w {

    /* JADX INFO: renamed from: TD */
    private final LiveInfo f58864TD;

    public C13645c(LiveInfo liveInfo) {
        this.f58864TD = liveInfo;
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        interfaceC15242c.mo64925b(this.f58864TD);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getLiveDetailInfo";
    }
}
