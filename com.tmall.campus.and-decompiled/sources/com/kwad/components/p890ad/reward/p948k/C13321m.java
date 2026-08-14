package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C13321m extends AbstractC14127w {

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.m$a */
    @KsJson
    public static class a extends C15131a {
        public String name = "backPressed";
    }

    /* JADX INFO: renamed from: kM */
    public final void m61217kM() {
        mo61228a(new a());
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerBackPressedListener";
    }
}
