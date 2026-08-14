package com.ubix.ssp.p1504ad.p1509e.p1520r.p1523s;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.s.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23229a extends Exception {

    /* JADX INFO: renamed from: a */
    private int f72511a;

    public C23229a(String str) {
        super(str);
        this.f72511a = 30000;
    }

    public C23229a(String str, String str2) {
        super(str);
        try {
            this.f72511a = Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            this.f72511a = 0;
        }
    }

    public C23229a(Throwable th) {
        super(th);
    }
}
