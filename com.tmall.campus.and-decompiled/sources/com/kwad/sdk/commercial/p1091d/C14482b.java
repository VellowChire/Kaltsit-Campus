package com.kwad.sdk.commercial.p1091d;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.d.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14482b extends AbstractC14472a {
    public String aKs;
    public String aKt;

    /* JADX INFO: renamed from: Ir */
    public static C14482b m66902Ir() {
        return new C14482b();
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: cj, reason: merged with bridge method [inline-methods] */
    public final C14482b setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        return this;
    }

    /* JADX INFO: renamed from: dw */
    public final C14482b m66904dw(String str) {
        this.aKs = str;
        return this;
    }

    /* JADX INFO: renamed from: dx */
    public final C14482b m66905dx(String str) {
        this.aKt = str;
        return this;
    }
}
