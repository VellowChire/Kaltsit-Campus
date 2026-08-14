package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C14119o extends AbstractC14127w {
    private a atS;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.o$a */
    public interface a {
        boolean isMuted();
    }

    /* JADX INFO: renamed from: a */
    public final void m65180a(a aVar) {
        this.atS = aVar;
    }

    /* JADX INFO: renamed from: c */
    public final void m65181c(C14144n c14144n) {
        super.mo61228a(c14144n);
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        super.mo59961a(str, interfaceC15242c);
        if (this.atS != null) {
            C14144n c14144n = new C14144n();
            c14144n.aut = this.atS.isMuted();
            interfaceC15242c.mo64925b(c14144n);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerMuteStateListener";
    }
}
