package com.amap.api.col.p094s;

import java.io.File;

/* JADX INFO: renamed from: com.amap.api.col.s.el */
/* JADX INFO: compiled from: FileNumUpdateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4235el extends AbstractC4239ep {

    /* JADX INFO: renamed from: a */
    public int f8930a;

    /* JADX INFO: renamed from: b */
    public String f8931b;

    public C4235el(String str, AbstractC4239ep abstractC4239ep) {
        super(abstractC4239ep);
        this.f8930a = 30;
        this.f8931b = str;
    }

    @Override // com.amap.api.col.p094s.AbstractC4239ep
    /* JADX INFO: renamed from: a */
    public final boolean mo6553a() {
        return m6552a(this.f8931b) >= this.f8930a;
    }

    /* JADX INFO: renamed from: a */
    public static int m6552a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.list().length;
            }
            return 0;
        } catch (Throwable th) {
            C4198da.m6321c(th, "fus", "gfn");
            return 0;
        }
    }
}
