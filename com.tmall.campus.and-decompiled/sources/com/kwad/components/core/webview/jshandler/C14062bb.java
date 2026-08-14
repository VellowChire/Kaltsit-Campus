package com.kwad.components.core.webview.jshandler;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bb */
/* JADX INFO: loaded from: classes5.dex */
public final class C14062bb implements InterfaceC15240a {
    private final a arA;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bb$a */
    public interface a {
        @MainThread
        /* JADX INFO: renamed from: cR */
        void mo59859cR();
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14062bb(a aVar) {
        this.arA = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerMotionListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull final InterfaceC15242c interfaceC15242c) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.bb.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C14062bb.this.arA != null) {
                    C14062bb.this.arA.mo59859cR();
                }
                interfaceC15242c.mo64925b(null);
            }
        });
    }
}
