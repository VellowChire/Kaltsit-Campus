package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C14112h extends AbstractC14127w {
    private a atL;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.h$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo61806a(C14112h c14112h);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.h$b */
    @KsJson
    public static class b extends C15131a {
        public int atM;
    }

    /* JADX INFO: renamed from: a */
    public final void m65174a(a aVar) {
        this.atL = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getPlayEndType";
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        super.mo59961a(str, interfaceC15242c);
        a aVar = this.atL;
        if (aVar != null) {
            aVar.mo61806a(this);
        }
    }

    /* JADX INFO: renamed from: bn */
    public final void m65175bn(boolean z) {
        int i = z ? 1 : 2;
        b bVar = new b();
        bVar.atM = i;
        mo61228a(bVar);
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        super.onDestroy();
        this.atL = null;
    }
}
