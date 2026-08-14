package com.byazt.p621rb;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rb.w */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1921, 80})
public final class C9707w {

    /* JADX INFO: renamed from: a */
    public int f43597a;

    /* JADX INFO: renamed from: dt */
    public boolean f43598dt;

    /* JADX INFO: renamed from: i */
    public boolean f43599i;

    /* JADX INFO: renamed from: mj */
    public C9707w f43600mj;

    /* JADX INFO: renamed from: t */
    public int f43601t;

    /* JADX INFO: renamed from: vf */
    public final byte[] f43602vf;

    /* JADX INFO: renamed from: w */
    public C9707w f43603w;

    public C9707w() {
        this.f43602vf = new byte[8192];
        this.f43599i = true;
        this.f43598dt = false;
    }

    public C9707w(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f43602vf = bArr;
        this.f43597a = i;
        this.f43601t = i2;
        this.f43598dt = z;
        this.f43599i = z2;
    }

    /* JADX INFO: renamed from: vf */
    public final C9707w m46559vf() {
        this.f43598dt = true;
        return new C9707w(this.f43602vf, this.f43597a, this.f43601t, true, false);
    }

    /* JADX INFO: renamed from: a */
    public final C9707w m46558a() {
        C9707w c9707w = this.f43603w;
        C9707w c9707w2 = c9707w != this ? c9707w : null;
        C9707w c9707w3 = this.f43600mj;
        if (c9707w3 != null) {
            c9707w3.f43603w = c9707w;
        }
        C9707w c9707w4 = this.f43603w;
        if (c9707w4 != null) {
            c9707w4.f43600mj = c9707w3;
        }
        this.f43603w = null;
        this.f43600mj = null;
        return c9707w2;
    }

    /* JADX INFO: renamed from: vf */
    public final C9707w m46560vf(C9707w c9707w) {
        c9707w.f43600mj = this;
        c9707w.f43603w = this.f43603w;
        this.f43603w.f43600mj = c9707w;
        this.f43603w = c9707w;
        return c9707w;
    }
}
