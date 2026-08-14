package com.kwad.components.core.webview.tachikoma;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14143m;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14096a implements InterfaceC15240a {
    private final AdTemplate mAdTemplate;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14096a(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getLandingPageInfo";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate != null) {
            String strM68815aY = C15132a.m68815aY(C15136e.m69168eO(adTemplate));
            if (TextUtils.isEmpty(strM68815aY)) {
                interfaceC15242c.onError(-1, "landing page url is null");
                return;
            }
            C14143m c14143m = new C14143m();
            c14143m.aus = strM68815aY;
            interfaceC15242c.mo64925b(c14143m);
            return;
        }
        interfaceC15242c.onError(-1, "adTemplate is null");
    }
}
