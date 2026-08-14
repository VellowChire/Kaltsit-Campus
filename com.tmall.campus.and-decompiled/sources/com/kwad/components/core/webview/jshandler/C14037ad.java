package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.byazt.p334dt.C7555a;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ad */
/* JADX INFO: loaded from: classes5.dex */
public final class C14037ad implements InterfaceC15240a {
    private final C15229b apJ;
    private a aql;

    /* JADX INFO: renamed from: jk */
    private Handler f59441jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ad$a */
    public interface a {
        /* JADX INFO: renamed from: cQ */
        void mo59858cQ();
    }

    public C14037ad(C15229b c15229b, a aVar) {
        this.apJ = c15229b;
        this.aql = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.f59441jk.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.ad.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14037ad.this.aql.mo59858cQ();
            }
        });
        interfaceC15242c.mo64925b(null);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f59441jk.removeCallbacksAndMessages(null);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return C7555a.AD_TAG_DISLIKE;
    }
}
