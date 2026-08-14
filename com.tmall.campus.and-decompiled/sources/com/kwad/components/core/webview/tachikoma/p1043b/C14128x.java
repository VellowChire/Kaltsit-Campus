package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C14128x implements InterfaceC15240a {

    /* JADX INFO: renamed from: CH */
    private OfflineOnAudioConflictListener f59492CH = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.core.webview.tachikoma.b.x.1
        @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
        public final void onAudioBeOccupied() {
            C14128x.this.m65191cj(2);
        }

        @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
        public final void onAudioBeReleased() {
            C14128x.this.m65191cj(3);
        }
    };
    private InterfaceC15242c aqe;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.x$a */
    @KsJson
    public static class a extends C15131a {
        public boolean auc;
        public int aud;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerAudioFocusListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.aqe = interfaceC15242c;
        C13958a.m64675aO(ServiceProvider.getContext()).m64676a(this.f59492CH);
        m65191cj(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cj */
    public void m65191cj(int i) {
        a aVar = new a();
        aVar.auc = C13958a.m64675aO(ServiceProvider.getContext()).m64679wD();
        aVar.aud = i;
        InterfaceC15242c interfaceC15242c = this.aqe;
        if (interfaceC15242c != null) {
            interfaceC15242c.mo64925b(aVar);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        C13958a.m64675aO(ServiceProvider.getContext()).m64677b(this.f59492CH);
        this.aqe = null;
    }
}
