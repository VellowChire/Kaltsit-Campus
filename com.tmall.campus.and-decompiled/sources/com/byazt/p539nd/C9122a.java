package com.byazt.p539nd;

import com.byazt.dvn.C7573a;
import com.byazt.kql.C8689vf;
import com.byazt.kql.C8690w;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7125y;
import com.byazt.p417hp.C8143dt;
import com.byazt.p509ls.C8864a;
import com.byazt.p565ok.C9310a;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p722vm.AbstractC10343vf;
import com.byazt.qvi.C9675a;
import com.byazt.qvi.C9676dt;
import com.byazt.qvi.C9678t;
import com.byazt.qvi.C9679vf;
import com.byazt.qvi.InterfaceC9677i;
import com.byazt.tby.C10098a;

/* JADX INFO: renamed from: com.byazt.nd.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 24, 63})
public class C9122a {

    /* JADX INFO: renamed from: a */
    public InterfaceC9677i f40447a;

    /* JADX INFO: renamed from: dt */
    public AbstractC10343vf f40448dt;

    /* JADX INFO: renamed from: i */
    public AbstractC10343vf f40449i;

    /* JADX INFO: renamed from: t */
    public int f40450t = -2;

    /* JADX INFO: renamed from: vf */
    public int f40451vf;

    public C9122a(int i) {
        this.f40451vf = i;
        m42850dt();
    }

    /* JADX INFO: renamed from: t */
    private int m42851t() {
        C7125y.t tVarM42853vf = m42853vf();
        if (tVarM42853vf == null) {
            return -2;
        }
        if (tVarM42853vf.m29088mj() && C9390c.m44357a().m52267fx()) {
            return tVarM42853vf.m29080dt();
        }
        return -1;
    }

    /* JADX INFO: renamed from: dt */
    private void m42850dt() {
        int i = this.f40451vf;
        if (i == 1) {
            this.f40449i = new C8143dt(this, i);
            this.f40448dt = new C8864a(this);
            return;
        }
        switch (i) {
            case 5:
                this.f40449i = new C8143dt(this, i);
                this.f40448dt = new C7573a(this);
                break;
            case 6:
                this.f40448dt = new C9310a(this);
                break;
            case 7:
                this.f40448dt = new C8690w(this);
                break;
            case 8:
                this.f40448dt = new C8689vf(this);
                break;
            case 9:
                this.f40449i = new C8143dt(this, i);
                this.f40448dt = new C10098a(this);
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42855vf(C7088k c7088k) {
        return C9285a.m43852vf().m43862t(c7088k) != 3;
    }

    /* JADX INFO: renamed from: vf */
    public C7125y.t m42853vf() {
        return C7125y.m29028vf(this.f40451vf);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC9677i m42852a() {
        int iM42851t = m42851t();
        InterfaceC9677i interfaceC9677i = this.f40447a;
        if (interfaceC9677i != null && iM42851t == this.f40450t) {
            return interfaceC9677i;
        }
        if (iM42851t == -1) {
            this.f40447a = new C9675a(this.f40451vf);
        } else if (iM42851t == 0) {
            this.f40447a = new C9679vf(this.f40451vf);
        } else if (iM42851t == 1) {
            this.f40447a = new C9676dt(this.f40451vf);
        } else if (iM42851t == 3) {
            this.f40447a = new C9678t(this.f40451vf);
        } else {
            this.f40447a = C9127vf.m42884a(this.f40451vf);
        }
        this.f40450t = iM42851t;
        return this.f40447a;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC10343vf m42854vf(boolean z) {
        AbstractC10343vf abstractC10343vf;
        return (!z || (abstractC10343vf = this.f40449i) == null) ? this.f40448dt : abstractC10343vf;
    }
}
