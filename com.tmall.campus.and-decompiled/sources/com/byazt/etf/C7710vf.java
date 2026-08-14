package com.byazt.etf;

import com.byazt.gpz.C8042vf;
import com.byazt.p271az.C7088k;
import com.byazt.p468js.C8567dt;
import com.byazt.p544nj.InterfaceC9148vf;
import com.byazt.p575oy.C9407ot;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.C9747y;
import com.byazt.zjs.C11074a;

/* JADX INFO: renamed from: com.byazt.etf.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 476, 16})
public class C7710vf implements InterfaceC9148vf {

    /* JADX INFO: renamed from: a */
    public boolean f32875a = false;

    /* JADX INFO: renamed from: t */
    public boolean f32876t = false;

    /* JADX INFO: renamed from: vf */
    public C8042vf f32877vf;

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: vf */
    public void mo33585vf(C8042vf c8042vf, C9747y c9747y) {
    }

    /* JADX INFO: renamed from: vf */
    private void m33626vf(C8042vf c8042vf) {
        if (this.f32877vf == null) {
            this.f32877vf = c8042vf;
        }
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: a */
    public void mo33578a(C8042vf c8042vf, C9747y c9747y) {
        m33626vf(c8042vf);
        this.f32876t = true;
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: t */
    public void mo33584t(C8042vf c8042vf, C9747y c9747y) {
        m33626vf(c8042vf);
        this.f32876t = true;
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: dt */
    public void mo33579dt(C8042vf c8042vf, C9747y c9747y) {
        m33626vf(c8042vf);
        this.f32876t = true;
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: i */
    public void mo33582i(C8042vf c8042vf, C9747y c9747y) {
        m33626vf(c8042vf);
        this.f32876t = true;
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: w */
    public void mo33586w(C8042vf c8042vf, C9747y c9747y) {
        m33626vf(c8042vf);
        this.f32876t = true;
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: mj */
    public void mo33583mj(C8042vf c8042vf, C9747y c9747y) {
        C11074a c11074a;
        m33626vf(c8042vf);
        this.f32876t = true;
        C7088k c7088k = c8042vf.f43822g;
        if (c7088k == null || c7088k.m28248in() != 1 || (c11074a = (C11074a) C9407ot.m44698vf(c8042vf.f43822g.mo28330ot(), C11074a.class)) == null) {
            return;
        }
        c11074a.m54026vf(6, null);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: y */
    public void mo33587y(C8042vf c8042vf, C9747y c9747y) {
        m33626vf(c8042vf);
        this.f32876t = true;
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: g */
    public void mo33581g(C8042vf c8042vf, C9747y c9747y) {
        C7088k c7088k;
        m33626vf(c8042vf);
        this.f32876t = true;
        if (!this.f32875a && (c7088k = c8042vf.f43822g) != null && c7088k.m28325oi() && !c8042vf.f43822g.m28381sh() && c8042vf.f43822g.m28540zi() && c8042vf.f43822g.m28248in() == 1) {
            this.f32875a = true;
            c8042vf.f43822g.m28240i(true);
            C11074a c11074a = (C11074a) C9407ot.m44698vf(c8042vf.f43822g.mo28330ot(), C11074a.class);
            if (c11074a != null) {
                C8567dt.m39480vf(c8042vf.f43822g, 1);
                c11074a.m54026vf(5, null);
            }
        }
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: fo */
    public void mo33580fo(C8042vf c8042vf, C9747y c9747y) {
        C7088k c7088k;
        if (this.f32875a || c9747y == null || c9747y.m46981vf("source") == null || !this.f32876t || (c7088k = c8042vf.f43822g) == null || !c7088k.m28325oi() || c8042vf.f43822g.m28381sh() || !c8042vf.f43822g.m28540zi() || !c9747y.m46981vf("source").equals(1)) {
            return;
        }
        this.f32875a = true;
        C11074a c11074a = (C11074a) C9407ot.m44698vf(c8042vf.f43822g.mo28330ot(), C11074a.class);
        if (c11074a != null) {
            c8042vf.f43822g.m28240i(true);
            C8567dt.m39480vf(c8042vf.f43822g, 2);
            c11074a.m54026vf(5, null);
        }
    }
}
