package com.kwad.sdk.commercial.convert;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.convert.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14476b extends AbstractC14472a {
    public boolean aKo;
    public boolean aKp;
    public String aKq;
    public int adNum;
    public String adSource;
    public String methodName;

    /* JADX INFO: renamed from: Iq */
    public static C14476b m66864Iq() {
        return new C14476b();
    }

    /* JADX INFO: renamed from: dt */
    public final C14476b m66867dt(String str) {
        this.methodName = str;
        return this;
    }

    /* JADX INFO: renamed from: bC */
    public final C14476b m66865bC(boolean z) {
        this.aKo = z;
        return this;
    }

    /* JADX INFO: renamed from: dA */
    public final C14476b m66866dA(int i) {
        this.adNum = i;
        return this;
    }

    /* JADX INFO: renamed from: du */
    public final C14476b m66868du(String str) {
        this.aKq = str;
        return this;
    }

    /* JADX INFO: renamed from: dv */
    public final C14476b m66869dv(String str) {
        this.adSource = str;
        return this;
    }
}
