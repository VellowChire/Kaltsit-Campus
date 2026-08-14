package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kw.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 68})
public final class C8742lg {

    /* JADX INFO: renamed from: a */
    public int f38791a;

    /* JADX INFO: renamed from: dt */
    public boolean f38792dt;

    /* JADX INFO: renamed from: i */
    public boolean f38793i;

    /* JADX INFO: renamed from: mj */
    public C8742lg f38794mj;

    /* JADX INFO: renamed from: t */
    public int f38795t;

    /* JADX INFO: renamed from: vf */
    public final byte[] f38796vf;

    /* JADX INFO: renamed from: w */
    public C8742lg f38797w;

    public C8742lg() {
        this.f38796vf = new byte[8192];
        this.f38793i = true;
        this.f38792dt = false;
    }

    public C8742lg(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f38796vf = bArr;
        this.f38791a = i;
        this.f38795t = i2;
        this.f38792dt = z;
        this.f38793i = z2;
    }

    /* JADX INFO: renamed from: vf */
    public final C8742lg m40591vf() {
        this.f38792dt = true;
        return new C8742lg(this.f38796vf, this.f38791a, this.f38795t, true, false);
    }

    /* JADX INFO: renamed from: a */
    public final C8742lg m40589a() {
        C8742lg c8742lg = this.f38797w;
        C8742lg c8742lg2 = c8742lg != this ? c8742lg : null;
        C8742lg c8742lg3 = this.f38794mj;
        if (c8742lg3 != null) {
            c8742lg3.f38797w = c8742lg;
        }
        C8742lg c8742lg4 = this.f38797w;
        if (c8742lg4 != null) {
            c8742lg4.f38794mj = c8742lg3;
        }
        this.f38797w = null;
        this.f38794mj = null;
        return c8742lg2;
    }

    /* JADX INFO: renamed from: vf */
    public final C8742lg m40593vf(C8742lg c8742lg) {
        c8742lg.f38794mj = this;
        c8742lg.f38797w = this.f38797w;
        this.f38797w.f38794mj = c8742lg;
        this.f38797w = c8742lg;
        return c8742lg;
    }

    /* JADX INFO: renamed from: vf */
    public final C8742lg m40592vf(int i) {
        C8742lg c8742lgM40601vf;
        if (i <= 0 || i > this.f38795t - this.f38791a) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            c8742lgM40601vf = m40591vf();
        } else {
            c8742lgM40601vf = C8745qa.m40601vf();
            System.arraycopy(this.f38796vf, this.f38791a, c8742lgM40601vf.f38796vf, 0, i);
        }
        c8742lgM40601vf.f38795t = c8742lgM40601vf.f38791a + i;
        this.f38791a += i;
        this.f38794mj.m40593vf(c8742lgM40601vf);
        return c8742lgM40601vf;
    }

    /* JADX INFO: renamed from: t */
    public final void m40590t() {
        C8742lg c8742lg = this.f38794mj;
        if (c8742lg == this) {
            throw new IllegalStateException();
        }
        if (c8742lg.f38793i) {
            int i = this.f38795t - this.f38791a;
            if (i > (8192 - c8742lg.f38795t) + (c8742lg.f38792dt ? 0 : c8742lg.f38791a)) {
                return;
            }
            m40594vf(c8742lg, i);
            m40589a();
            C8745qa.m40602vf(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m40594vf(C8742lg c8742lg, int i) {
        if (!c8742lg.f38793i) {
            throw new IllegalArgumentException();
        }
        int i2 = c8742lg.f38795t;
        if (i2 + i > 8192) {
            if (c8742lg.f38792dt) {
                throw new IllegalArgumentException();
            }
            int i3 = c8742lg.f38791a;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = c8742lg.f38796vf;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            c8742lg.f38795t -= c8742lg.f38791a;
            c8742lg.f38791a = 0;
        }
        System.arraycopy(this.f38796vf, this.f38791a, c8742lg.f38796vf, c8742lg.f38795t, i);
        c8742lg.f38795t += i;
        this.f38791a += i;
    }
}
