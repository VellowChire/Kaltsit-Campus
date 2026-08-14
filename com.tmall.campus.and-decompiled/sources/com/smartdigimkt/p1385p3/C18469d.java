package com.smartdigimkt.p1385p3;

import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.p3.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18469d {

    /* JADX INFO: renamed from: a */
    public final String f68266a;

    /* JADX INFO: renamed from: b */
    public final long[] f68267b;

    /* JADX INFO: renamed from: c */
    public boolean f68268c;

    /* JADX INFO: renamed from: d */
    public C18468c f68269d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18471f f68270e;

    public C18469d(C18471f c18471f, String str) {
        this.f68270e = c18471f;
        this.f68266a = str;
        this.f68267b = new long[c18471f.f68277f];
    }

    /* JADX INFO: renamed from: a */
    public final File m77438a(int i) {
        return new File(this.f68270e.f68272a, this.f68266a + "." + i);
    }

    /* JADX INFO: renamed from: b */
    public final File m77439b(int i) {
        return new File(this.f68270e.f68272a, this.f68266a + "." + i + ".tmp");
    }
}
