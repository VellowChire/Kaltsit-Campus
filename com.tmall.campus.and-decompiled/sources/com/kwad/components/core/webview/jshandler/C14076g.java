package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14076g implements InterfaceC15240a {
    private InterfaceC15242c apx;

    /* JADX INFO: renamed from: px */
    private int f59475px;

    /* JADX INFO: renamed from: py */
    private int f59476py;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.g$a */
    @KsJson
    public static class a extends C15131a {
        public int showLiveStatus;
        public int showLiveStyle;
    }

    public C14076g(int i, int i2) {
        this.f59475px = i;
        this.f59476py = i2;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getLiveInfo";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.apx = interfaceC15242c;
        m65118t(this.f59475px, this.f59476py);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.apx = null;
    }

    /* JADX INFO: renamed from: t */
    private void m65118t(int i, int i2) {
        if (this.apx == null) {
            return;
        }
        a aVar = new a();
        aVar.showLiveStatus = i;
        aVar.showLiveStyle = i2;
        this.apx.mo64925b(aVar);
    }
}
