package com.smartdigimkt.p1401s0;

import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.s0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18837b {

    /* JADX INFO: renamed from: d */
    public static final C18837b f68822d = new C18837b(new long[0]);

    /* JADX INFO: renamed from: a */
    public final int f68823a;

    /* JADX INFO: renamed from: b */
    public final long[] f68824b;

    /* JADX INFO: renamed from: c */
    public final C18836a[] f68825c;

    public C18837b(long... jArr) {
        int length = jArr.length;
        this.f68823a = length;
        this.f68824b = Arrays.copyOf(jArr, length);
        this.f68825c = new C18836a[length];
        for (int i = 0; i < length; i++) {
            this.f68825c[i] = new C18836a();
        }
    }
}
