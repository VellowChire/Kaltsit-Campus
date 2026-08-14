package com.anythink.core.common.p164n.p166b.p167a.p172e;

import java.util.Arrays;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C4981m {

    /* JADX INFO: renamed from: a */
    static final int f15965a = 65535;

    /* JADX INFO: renamed from: b */
    static final int f15966b = 1;

    /* JADX INFO: renamed from: c */
    static final int f15967c = 2;

    /* JADX INFO: renamed from: d */
    static final int f15968d = 4;

    /* JADX INFO: renamed from: e */
    static final int f15969e = 5;

    /* JADX INFO: renamed from: f */
    static final int f15970f = 6;

    /* JADX INFO: renamed from: g */
    static final int f15971g = 7;

    /* JADX INFO: renamed from: h */
    static final int f15972h = 10;

    /* JADX INFO: renamed from: i */
    private int f15973i;

    /* JADX INFO: renamed from: j */
    private final int[] f15974j = new int[10];

    /* JADX INFO: renamed from: a */
    public final void m12371a() {
        this.f15973i = 0;
        Arrays.fill(this.f15974j, 0);
    }

    /* JADX INFO: renamed from: a */
    public final C4981m m12370a(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f15974j;
            if (i < iArr.length) {
                this.f15973i = (1 << i) | this.f15973i;
                iArr[i] = i2;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12373a(int i) {
        return ((1 << i) & this.f15973i) != 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m12375b(int i) {
        return this.f15974j[i];
    }

    /* JADX INFO: renamed from: b */
    public final int m12374b() {
        return Integer.bitCount(this.f15973i);
    }

    /* JADX INFO: renamed from: c */
    public final int m12376c() {
        if ((this.f15973i & 2) != 0) {
            return this.f15974j[1];
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private boolean m12368a(boolean z) {
        if ((this.f15973i & 4) != 0) {
            if (this.f15974j[2] != 1) {
                return false;
            }
        } else if (!z) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final int m12378d() {
        if ((this.f15973i & 16) != 0) {
            return this.f15974j[4];
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: c */
    public final int m12377c(int i) {
        return (this.f15973i & 32) != 0 ? this.f15974j[5] : i;
    }

    /* JADX INFO: renamed from: d */
    private int m12369d(int i) {
        return (this.f15973i & 64) != 0 ? this.f15974j[6] : i;
    }

    /* JADX INFO: renamed from: e */
    public final int m12379e() {
        if ((this.f15973i & 128) != 0) {
            return this.f15974j[7];
        }
        return 65535;
    }

    /* JADX INFO: renamed from: a */
    public final void m12372a(C4981m c4981m) {
        for (int i = 0; i < 10; i++) {
            if (c4981m.m12373a(i)) {
                m12370a(i, c4981m.f15974j[i]);
            }
        }
    }
}
