package com.kwad.sdk.commercial.p1096i;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.i.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14493b extends AbstractC14472a {
    public String aKA;
    public String aKB;
    public int aKI;
    public int requestType;
    public int status;

    /* JADX INFO: renamed from: IB */
    public static C14493b m66965IB() {
        return new C14493b();
    }

    /* JADX INFO: renamed from: dF */
    public final C14493b m66967dF(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: dG */
    public final C14493b m66968dG(int i) {
        this.aKI = i;
        return this;
    }

    /* JADX INFO: renamed from: dL */
    public final C14493b m66971dL(String str) {
        this.aKA = str;
        return this;
    }

    /* JADX INFO: renamed from: dM */
    public final C14493b m66972dM(String str) {
        this.aKB = str;
        return this;
    }

    /* JADX INFO: renamed from: dH */
    public final C14493b m66969dH(int i) {
        this.requestType = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: dI, reason: merged with bridge method [inline-methods] */
    public final C14493b setErrorCode(int i) {
        super.setErrorCode(i);
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: dN, reason: merged with bridge method [inline-methods] */
    public final C14493b setErrorMsg(String str) {
        super.setErrorMsg(str);
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: cl, reason: merged with bridge method [inline-methods] */
    public final C14493b setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        return this;
    }
}
