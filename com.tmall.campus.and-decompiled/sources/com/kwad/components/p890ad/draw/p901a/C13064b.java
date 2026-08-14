package com.kwad.components.p890ad.draw.p901a;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.a.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13064b extends AbstractC14472a {
    public int adNum;
    public int adStyle;

    /* JADX INFO: renamed from: cP */
    public int f55091cP;

    /* JADX INFO: renamed from: cQ */
    public long f55092cQ;
    public long loadTime;
    public int materialType;
    public String materialUrl;
    public String methodName;
    public long renderTime;
    public int renderType;
    public int status;

    /* JADX INFO: renamed from: aS */
    public static C13064b m59224aS() {
        return new C13064b();
    }

    /* JADX INFO: renamed from: D */
    public final C13064b m59225D(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final C13064b m59234q(String str) {
        this.methodName = str;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public final C13064b m59226E(int i) {
        this.adNum = i;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final C13064b m59231h(long j) {
        this.loadTime = j;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final C13064b m59232i(long j) {
        this.renderTime = j;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final C13064b m59233j(long j) {
        this.f55092cQ = j;
        return this;
    }

    /* JADX INFO: renamed from: F */
    public final C13064b m59227F(int i) {
        this.materialType = i;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final C13064b m59235r(String str) {
        this.materialUrl = str;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public final C13064b m59228G(int i) {
        this.renderType = i;
        return this;
    }

    /* JADX INFO: renamed from: H */
    public final C13064b m59229H(int i) {
        this.f55091cP = i;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final C13064b m59230I(int i) {
        this.adStyle = i;
        return this;
    }
}
