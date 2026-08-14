package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.jshandler.C14039af;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C13320l extends AbstractC14127w {
    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerAggregationDataListener";
    }

    /* JADX INFO: renamed from: g */
    public final void m61216g(@NonNull List<AdTemplate> list) {
        AdResultData adResultData = new AdResultData();
        adResultData.setAdTemplateList(list);
        mo61228a(new C14039af.a(adResultData));
    }
}
