package com.anythink.core.common.p121h;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.anythink.core.common.h.aj */
/* JADX INFO: loaded from: classes2.dex */
public final class C4611aj {

    /* JADX INFO: renamed from: a */
    private String f12525a;

    /* JADX INFO: renamed from: b */
    private int f12526b;

    /* JADX INFO: renamed from: c */
    private long f12527c;

    /* JADX INFO: renamed from: d */
    private long f12528d;

    private C4611aj() {
    }

    /* JADX INFO: renamed from: a */
    public static C4611aj m8988a(String str, int i) {
        C4611aj c4611aj = new C4611aj();
        c4611aj.f12525a = str;
        c4611aj.f12526b = i;
        return c4611aj;
    }

    /* JADX INFO: renamed from: a */
    public final void m8990a(long j) {
        this.f12527c = j;
        if (j > 0) {
            this.f12528d = System.currentTimeMillis() + j;
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m8989a() {
        return this.f12528d;
    }

    /* JADX INFO: renamed from: b */
    public final long m8991b() {
        return this.f12527c;
    }

    /* JADX INFO: renamed from: c */
    public final String m8992c() {
        String str = this.f12525a;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: d */
    public final int m8993d() {
        return this.f12526b;
    }

    public final String toString() {
        return "DynWFAdSourceFilterEntity{adSourceId='" + this.f12525a + DinamicTokenizer.TokenSQ + ", filterReason=" + this.f12526b + ", reqLimitIntervalTime=" + this.f12527c + ", reqLimitEndTime=" + this.f12528d + DinamicTokenizer.TokenRBR;
    }
}
