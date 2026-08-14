package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bh */
/* JADX INFO: loaded from: classes5.dex */
public final class C14068bh implements InterfaceC15240a {
    private a arM;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bh$a */
    public interface a {
        /* JADX INFO: renamed from: yg */
        void mo64959yg();
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14068bh(a aVar) {
        this.arM = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "showDownloadTips";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        m65111yD();
    }

    /* JADX INFO: renamed from: yD */
    private void m65111yD() {
        if (AlertDialogC13602b.m63143pG()) {
            return;
        }
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.bh.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C14068bh.this.arM != null) {
                    C14068bh.this.arM.mo64959yg();
                }
            }
        });
    }
}
