package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C13322n extends AbstractC14127w {

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.n$a */
    @KsJson
    public static class a extends C15131a {
        public int status;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerNeoStatusListener";
    }

    /* JADX INFO: renamed from: ab */
    public final void m61218ab(boolean z) {
        a aVar = new a();
        aVar.status = z ? 1 : 0;
        mo61228a(aVar);
    }
}
