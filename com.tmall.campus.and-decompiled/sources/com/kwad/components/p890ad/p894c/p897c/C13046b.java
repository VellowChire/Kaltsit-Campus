package com.kwad.components.p890ad.p894c.p897c;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;

/* JADX INFO: renamed from: com.kwad.components.ad.c.c.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13046b extends AbstractC14472a {
    public int adNum;

    /* JADX INFO: renamed from: cP */
    public int f55012cP;

    /* JADX INFO: renamed from: cQ */
    public long f55013cQ;

    /* JADX INFO: renamed from: cR */
    public int f55014cR;
    public long loadTime;
    public int materialType;
    public String materialUrl;
    public long renderTime;
    public int renderType;
    public int status;

    /* JADX INFO: renamed from: av */
    public static C13046b m59096av() {
        return new C13046b();
    }

    /* JADX INFO: renamed from: v */
    public final C13046b m59102v(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public final C13046b m59103w(int i) {
        this.adNum = i;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final C13046b m59098e(long j) {
        this.loadTime = j;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C13046b m59099f(long j) {
        this.renderTime = j;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C13046b m59100g(long j) {
        this.f55013cQ = j;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public final C13046b m59104x(int i) {
        this.materialType = i;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final C13046b m59101p(String str) {
        this.materialUrl = str;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public final C13046b m59105y(int i) {
        this.renderType = i;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public final C13046b m59106z(int i) {
        this.f55012cP = i;
        return this;
    }

    /* JADX INFO: renamed from: A */
    public final C13046b m59097A(int i) {
        this.f55014cR = i;
        return this;
    }
}
