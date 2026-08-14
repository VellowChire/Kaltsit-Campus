package com.kwad.sdk.core.imageloader;

import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15524b;

/* JADX INFO: loaded from: classes5.dex */
public class GlobalImageListener implements OnRenderResultListener<AdTemplate> {
    @Override // com.kwad.sdk.core.imageloader.OnRenderResultListener
    public void onRenderResult(boolean z, AdTemplate adTemplate, String str, String str2) {
        if (!z) {
            ((InterfaceC15524b) ServiceProvider.get(InterfaceC15524b.class)).mo70103K(str, str2);
        }
        if (z) {
            return;
        }
        ((InterfaceC15524b) ServiceProvider.get(InterfaceC15524b.class)).mo70104bm(adTemplate);
    }
}
