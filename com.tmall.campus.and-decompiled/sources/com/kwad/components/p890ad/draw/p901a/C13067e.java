package com.kwad.components.p890ad.draw.p901a;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.a.e */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13067e extends AbstractC14472a {

    /* JADX INFO: renamed from: dP */
    public long f55093dP;
    public int materialType;
    public String materialUrl;
    public int status;

    /* JADX INFO: renamed from: aT */
    public static C13067e m59260aT() {
        return new C13067e();
    }

    /* JADX INFO: renamed from: J */
    public final C13067e m59261J(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public final C13067e m59262K(int i) {
        this.materialType = i;
        return this;
    }

    /* JADX INFO: renamed from: s */
    public final C13067e m59264s(String str) {
        this.materialUrl = str;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final C13067e m59263k(long j) {
        this.f55093dP = j;
        return this;
    }
}
