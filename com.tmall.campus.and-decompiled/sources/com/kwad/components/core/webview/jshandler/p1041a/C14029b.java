package com.kwad.components.core.webview.jshandler.p1041a;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14029b implements InterfaceC15240a {
    private InterfaceC14030c aoE;

    public C14029b(InterfaceC14030c interfaceC14030c) {
        this.aoE = interfaceC14030c;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "exitWebView";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C15599by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.a.b.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C14029b.this.aoE != null) {
                    C14029b.this.aoE.mo64216ug();
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.aoE = null;
    }
}
