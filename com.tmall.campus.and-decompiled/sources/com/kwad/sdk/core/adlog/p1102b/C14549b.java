package com.kwad.sdk.core.adlog.p1102b;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.b.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14549b extends AbstractC14472a {
    public int aKI;
    public int aLP;
    public String aLQ;
    public boolean aLZ;
    public int aMa;
    public int aMb;
    public long aMc;
    public int retryCount;
    public int status;

    /* JADX INFO: renamed from: Jd */
    public static C14549b m67090Jd() {
        return new C14549b();
    }

    /* JADX INFO: renamed from: dK */
    public final C14549b m67094dK(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: bE */
    public final C14549b m67092bE(boolean z) {
        this.aLZ = z;
        return this;
    }

    /* JADX INFO: renamed from: dL */
    public final C14549b m67095dL(int i) {
        this.aKI = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: cD, reason: merged with bridge method [inline-methods] */
    public final C14549b setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        return this;
    }

    /* JADX INFO: renamed from: dM */
    public final C14549b m67096dM(int i) {
        this.retryCount = i;
        return this;
    }

    /* JADX INFO: renamed from: dN */
    public final C14549b m67097dN(int i) {
        this.aLP = i;
        return this;
    }

    /* JADX INFO: renamed from: dY */
    public final C14549b m67100dY(String str) {
        this.aLQ = str;
        return this;
    }

    /* JADX INFO: renamed from: dO */
    public final C14549b m67098dO(int i) {
        this.aMa = i;
        return this;
    }

    /* JADX INFO: renamed from: dP */
    public final C14549b m67099dP(int i) {
        this.aMb = i;
        return this;
    }

    /* JADX INFO: renamed from: az */
    public final C14549b m67091az(long j) {
        this.aMc = j;
        return this;
    }
}
