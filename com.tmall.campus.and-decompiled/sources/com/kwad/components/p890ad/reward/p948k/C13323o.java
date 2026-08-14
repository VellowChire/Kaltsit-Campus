package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.playable.C13907a;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.sdk.core.InterfaceC14555b;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C13323o extends AbstractC14127w implements C14052as.b {

    /* JADX INFO: renamed from: sA */
    @Nullable
    private C13907a f56781sA;

    public C13323o(C13290g c13290g) {
        C13907a c13907a = c13290g.f56605sA;
        this.f56781sA = c13907a;
        if (c13907a != null) {
            c13907a.m64505a(this);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerPlayableStatusListener";
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        super.onDestroy();
        C13907a c13907a = this.f56781sA;
        if (c13907a != null) {
            c13907a.m64508b(this);
            this.f56781sA = null;
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.C14052as.b
    /* JADX INFO: renamed from: a */
    public final void mo59366a(C14052as.a aVar) {
        mo61228a((InterfaceC14555b) aVar);
    }
}
