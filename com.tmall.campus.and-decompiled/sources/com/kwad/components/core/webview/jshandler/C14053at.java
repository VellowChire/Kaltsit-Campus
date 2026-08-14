package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.at */
/* JADX INFO: loaded from: classes5.dex */
public final class C14053at implements InterfaceC15240a {
    private InterfaceC15242c apx;
    private a arl = new a();

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerAnimationListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.apx = interfaceC15242c;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.apx = null;
    }

    /* JADX INFO: renamed from: ce */
    public final void m65078ce(int i) {
        m65077v(1, 2);
    }

    /* JADX INFO: renamed from: v */
    private void m65077v(int i, int i2) {
        InterfaceC15242c interfaceC15242c = this.apx;
        if (interfaceC15242c != null) {
            a aVar = this.arl;
            aVar.f59462id = i;
            aVar.status = 2;
            interfaceC15242c.mo64925b(aVar);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.at$a */
    @KsJson
    public class a extends C15131a implements InterfaceC14555b {

        /* JADX INFO: renamed from: id */
        public int f59462id;
        public int status;

        public a() {
        }
    }
}
