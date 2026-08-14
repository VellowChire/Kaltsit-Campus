package com.kwad.sdk.commercial.p1095h;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.h.a */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14491a extends AbstractC14472a {
    public String aKA;
    public String aKB;
    public String aKC;
    public String aKs;

    /* JADX INFO: renamed from: Ix */
    public static C14491a m66948Ix() {
        return new C14491a();
    }

    /* JADX INFO: renamed from: dD */
    public final C14491a m66950dD(String str) {
        this.aKC = str;
        return this;
    }

    /* JADX INFO: renamed from: dE */
    public final C14491a m66951dE(String str) {
        this.aKs = str;
        return this;
    }

    /* JADX INFO: renamed from: dF */
    public final C14491a m66952dF(String str) {
        this.aKA = str;
        return this;
    }

    /* JADX INFO: renamed from: dG */
    public final C14491a m66953dG(String str) {
        this.aKB = str;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: ck, reason: merged with bridge method [inline-methods] */
    public final C14491a setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        return this;
    }
}
