package com.amap.api.col.p0933l;

import java.io.File;

/* JADX INFO: renamed from: com.amap.api.col.3l.it */
/* JADX INFO: compiled from: FileNumUpdateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4039it extends AbstractC4043ix {

    /* JADX INFO: renamed from: a */
    public int f7441a;

    /* JADX INFO: renamed from: b */
    public String f7442b;

    public C4039it(String str, AbstractC4043ix abstractC4043ix) {
        super(abstractC4043ix);
        this.f7441a = 30;
        this.f7442b = str;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4043ix
    /* JADX INFO: renamed from: c */
    public final boolean mo4682c() {
        return m5111a(this.f7442b) >= this.f7441a;
    }

    /* JADX INFO: renamed from: a */
    public static int m5111a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.list().length;
            }
            return 0;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "fus", "gfn");
            return 0;
        }
    }
}
