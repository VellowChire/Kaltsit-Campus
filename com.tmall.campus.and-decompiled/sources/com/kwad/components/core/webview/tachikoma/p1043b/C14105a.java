package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdStatusInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14105a extends AbstractC14127w implements Observer {
    private AdTemplate mAdTemplate;

    public C14105a(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getTrackAdStatus";
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        super.mo59961a(str, interfaceC15242c);
        mo61228a(this.mAdTemplate.mAdStatusInfo);
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        AdStatusInfo adStatusInfo = (AdStatusInfo) obj;
        if (adStatusInfo != null) {
            mo61228a(adStatusInfo);
        }
    }
}
