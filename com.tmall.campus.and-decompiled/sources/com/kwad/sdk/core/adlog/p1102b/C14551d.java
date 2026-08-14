package com.kwad.sdk.core.adlog.p1102b;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.b.d */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14551d extends AbstractC14472a {
    public String aKB;
    public int aKI;
    public int aMd;
    public int retryCount;
    public int status;

    /* JADX INFO: renamed from: Je */
    public static C14551d m67109Je() {
        return new C14551d();
    }

    /* JADX INFO: renamed from: dQ */
    public final C14551d m67111dQ(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: dZ */
    public final C14551d m67116dZ(String str) {
        this.aKB = str;
        return this;
    }

    /* JADX INFO: renamed from: dR */
    public final C14551d m67112dR(int i) {
        this.aKI = i;
        return this;
    }

    /* JADX INFO: renamed from: dS */
    public final C14551d m67113dS(int i) {
        this.aMd = 1;
        return this;
    }

    /* JADX INFO: renamed from: dT */
    public final C14551d m67114dT(int i) {
        this.retryCount = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: ea, reason: merged with bridge method [inline-methods] */
    public final C14551d setErrorMsg(String str) {
        super.setErrorMsg(str);
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: dU, reason: merged with bridge method [inline-methods] */
    public final C14551d setErrorCode(int i) {
        super.setErrorCode(i);
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: cE, reason: merged with bridge method [inline-methods] */
    public final C14551d setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        return this;
    }
}
