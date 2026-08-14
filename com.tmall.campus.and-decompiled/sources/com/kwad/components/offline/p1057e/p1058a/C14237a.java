package com.kwad.components.offline.p1057e.p1058a;

import com.kwad.components.offline.api.p1051tk.jsbridge.IOfflineCompoCallBackFunction;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.core.webview.p1138c.C15244e;
import com.kwad.sdk.core.webview.p1138c.C15245f;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.offline.e.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14237a implements InterfaceC15242c {
    private final IOfflineCompoCallBackFunction ayi;

    public C14237a(IOfflineCompoCallBackFunction iOfflineCompoCallBackFunction) {
        this.ayi = iOfflineCompoCallBackFunction;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15242c
    /* JADX INFO: renamed from: b */
    public final void mo64925b(final InterfaceC14555b interfaceC14555b) {
        if (C14969e.m68119JN()) {
            GlobalThreadPools.m69226Oi().submit(new Runnable() { // from class: com.kwad.components.offline.e.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    final String string = new C15245f(interfaceC14555b).toJson().toString();
                    C15599by.runOnUiThread(new Runnable() { // from class: com.kwad.components.offline.e.a.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (C14237a.this.ayi != null) {
                                C14237a.this.ayi.onSuccess(string);
                            }
                        }
                    });
                }
            });
            return;
        }
        String string = new C15245f(interfaceC14555b).toJson().toString();
        IOfflineCompoCallBackFunction iOfflineCompoCallBackFunction = this.ayi;
        if (iOfflineCompoCallBackFunction != null) {
            iOfflineCompoCallBackFunction.onSuccess(string);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15242c
    public final void onError(int i, String str) {
        String string = new C15244e(i, str).toJson().toString();
        IOfflineCompoCallBackFunction iOfflineCompoCallBackFunction = this.ayi;
        if (iOfflineCompoCallBackFunction != null) {
            iOfflineCompoCallBackFunction.onError(string);
        }
    }
}
