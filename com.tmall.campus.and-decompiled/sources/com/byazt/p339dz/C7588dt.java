package com.byazt.p339dz;

import com.byazt.p271az.C7088k;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11134ot;

/* JADX INFO: renamed from: com.byazt.dz.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 153, 71})
public class C7588dt {

    /* JADX INFO: renamed from: a */
    public final TTBaseVideoActivity f32269a;

    /* JADX INFO: renamed from: dt */
    public C7587a f32270dt;

    /* JADX INFO: renamed from: i */
    public C7589i f32271i;

    /* JADX INFO: renamed from: t */
    public C7088k f32272t;

    /* JADX INFO: renamed from: vf */
    public boolean f32273vf;

    /* JADX INFO: renamed from: w */
    public boolean f32274w = false;

    public C7588dt(TTBaseVideoActivity tTBaseVideoActivity) {
        this.f32269a = tTBaseVideoActivity;
    }

    /* JADX INFO: renamed from: vf */
    public void m32529vf(C7587a c7587a, C7088k c7088k, String str, C7589i c7589i) {
        if (this.f32274w) {
            return;
        }
        this.f32274w = true;
        this.f32270dt = c7587a;
        this.f32272t = c7088k;
        this.f32271i = c7589i;
    }

    /* JADX INFO: renamed from: vf */
    public void m32526vf() {
        if (C11134ot.m54447a(this.f32272t) && !this.f32270dt.m32513xj()) {
            m32523dt();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32530vf(boolean z) {
        C7587a c7587a = this.f32270dt;
        if (c7587a != null && c7587a.m32482mg()) {
            this.f32273vf = z;
            this.f32271i.m32540dt(z);
            this.f32270dt.m32508vf(this.f32273vf);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32521a() {
        if (C11134ot.m54447a(this.f32272t)) {
            if (this.f32270dt.m32513xj() || m32523dt()) {
                boolean z = !this.f32273vf;
                this.f32273vf = z;
                this.f32270dt.m32508vf(z);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32531vf(boolean z, boolean z2) {
        this.f32270dt.m32489pw();
        m32530vf(z);
        m32522a(z2);
    }

    /* JADX INFO: renamed from: t */
    public void m32525t() {
        this.f32270dt.m32515yz();
        this.f32271i.m32555vf(this.f32269a.m35871b().mo30325tc());
    }

    /* JADX INFO: renamed from: dt */
    public boolean m32523dt() {
        C7587a c7587a = this.f32270dt;
        if (c7587a != null) {
            return c7587a.m32474gn();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public boolean m32524i() {
        if (C11134ot.m54451t(this.f32272t)) {
            return this.f32270dt.m32492s();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m32522a(boolean z) {
        this.f32270dt.m32511w(z);
    }

    /* JADX INFO: renamed from: vf */
    public void m32527vf(int i, int i2) {
        this.f32270dt.m32461a(i, i2);
    }

    /* JADX INFO: renamed from: vf */
    public void m32528vf(C7088k c7088k) {
        this.f32272t = c7088k;
    }

    /* JADX INFO: renamed from: w */
    public boolean m32532w() {
        return this.f32273vf;
    }
}
