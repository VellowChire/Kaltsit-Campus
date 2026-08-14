package com.byazt.bvr;

import android.view.View;
import com.byazt.ckr.C7389w;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7116u;
import com.byazt.p339dz.C7589i;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p399gv.C8070l;
import com.byazt.p487kp.C8673a;
import com.byazt.p487kp.C8678mj;
import com.byazt.p487kp.C8681w;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bvr.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 188, 73})
public class C7291i extends AbstractC7295vf {
    /* JADX INFO: renamed from: a */
    public static int m30369a(C7088k c7088k) {
        return 3;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: au */
    public boolean mo30316au() {
        return false;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dd */
    public boolean mo30319dd() {
        return false;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dg */
    public boolean mo30320dg() {
        return true;
    }

    public C7291i(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: g */
    public View mo30339g() {
        if (this.f30658dt != 100.0f) {
            return m30463u();
        }
        if (this.f30675t == 2) {
            int iM28539zc = this.f30654a.m28539zc();
            if (iM28539zc == 3) {
                return C8460w.m38691cz(this.f30678vf);
            }
            if (iM28539zc == 33) {
                return C8460w.m38705jq(this.f30678vf);
            }
            return C8460w.m38729tn(this.f30678vf);
        }
        int iM28539zc2 = this.f30654a.m28539zc();
        if (iM28539zc2 == 3) {
            return C8460w.m38689c(this.f30678vf);
        }
        if (iM28539zc2 == 33) {
            return C8460w.m38718ot(this.f30678vf);
        }
        return C8460w.m38690cp(this.f30678vf);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public C8673a mo30351vf(boolean z) {
        if (this.f30658dt != 100.0f) {
            this.f30661g = new C8678mj(this.f30678vf, this.f30654a, z);
        } else {
            this.f30661g = new C8681w(this.f30678vf, this.f30654a, z);
        }
        return this.f30661g;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30370vf(C7088k c7088k) {
        return (c7088k == null || C7088k.m28108t(c7088k)) ? false : true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: xp */
    public boolean mo30327xp() {
        if (!C9390c.m44357a().m52280gx()) {
            return C7116u.m28892t(this.f30654a, m30452mj()) && C7104ox.m28718l(this.f30654a);
        }
        if (this.f30654a.m28183ej() != 100.0f) {
            return C7088k.m28108t(this.f30654a) || C8070l.m36175vf(this.f30654a);
        }
        if (this.f30660fo.m40194w()) {
            return this.f30660fo.m40196z();
        }
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: d */
    public void mo30318d() {
        this.f30661g.m40131i(8);
        this.f30661g.m40142w(8);
        this.f30665jq.m32541i(mo30327xp());
        this.f30665jq.m32538a(this.f30654a.m28492wj());
        this.f30678vf.mo35914oi();
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: ls */
    public boolean mo30322ls() {
        return this.f30663h;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: x */
    public boolean mo30326x() {
        if (!C7116u.m28892t(this.f30654a, m30452mj())) {
            return false;
        }
        if (C7116u.m28873cz(this.f30654a)) {
            return true;
        }
        return (C9390c.m44357a().m52280gx() || mo30327xp()) ? false : true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: y */
    public boolean mo30328y(boolean z) {
        if (C9390c.m44357a().m52280gx()) {
            return false;
        }
        return (z || !C7116u.m28873cz(this.f30654a)) && !mo30327xp() && mo30326x();
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: k */
    public int mo30371k() {
        if (mo30328y(false)) {
            return (int) Math.min(C7116u.m28896vf() / 1000, (int) C7104ox.m28720mj(this.f30654a));
        }
        if (C7116u.m28873cz(this.f30654a)) {
            return super.mo30371k();
        }
        return (int) C7104ox.m28720mj(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: yf */
    public void mo30329yf() {
        super.mo30329yf();
        if (mo30326x()) {
            int iM30461td = m30461td();
            int iM30470ww = m30470ww();
            if (!C9390c.m44357a().m52280gx() && !mo30327xp() && C7116u.m28892t(this.f30654a, m30452mj()) && iM30461td > C7104ox.m28720mj(this.f30654a)) {
                this.f30678vf.m35954xp();
            }
            this.f30678vf.mo35925t(0);
            if (mo30328y(false)) {
                if (this.f30655c.m32513xj()) {
                    return;
                }
                if (iM30470ww > mo30371k() || this.f30668lg) {
                    C7389w.f31118vf = 0;
                    this.f30678vf.mo35914oi();
                    if (this.f30660fo == null || m30440e() != 7) {
                        return;
                    }
                    this.f30660fo.m40191vf("0", iM30470ww, 0, false);
                    return;
                }
                int iM30469w = m30469w(true);
                int iM30469w2 = m30469w(false);
                C7389w.f31118vf = iM30469w;
                this.f30678vf.mo35914oi();
                m30434a(iM30469w);
                if (this.f30660fo == null || m30440e() != 7) {
                    return;
                }
                this.f30660fo.m40191vf(String.valueOf(iM30469w2), iM30470ww, 0, false);
                return;
            }
            if (iM30470ww > mo30371k() || this.f30668lg) {
                this.f30678vf.m35957yq();
                C7389w.f31118vf = 0;
                C7589i c7589i = this.f30665jq;
                boolean z = this.f30663h;
                c7589i.m32556vf(z, z ? "领取成功" : "", null, true, true);
                if (this.f30660fo == null || m30440e() != 7) {
                    return;
                }
                this.f30660fo.m40191vf("0", iM30470ww, 0, false);
                return;
            }
            int iM30469w3 = m30469w(true);
            int iM30469w4 = m30469w(false);
            C7389w.f31118vf = iM30469w3;
            boolean z2 = iM30470ww > this.f30669mg.m38204t() || this.f30678vf.m35883em();
            C7589i c7589i2 = this.f30665jq;
            boolean z3 = this.f30663h;
            StringBuilder sb = new StringBuilder();
            sb.append(iM30469w4);
            sb.append("s");
            sb.append(this.f30663h ? "后可领取奖励" : "");
            c7589i2.m32556vf(z3, sb.toString(), null, z2, z2);
            m30434a(iM30469w3);
            if (this.f30660fo == null || m30440e() != 7) {
                return;
            }
            this.f30660fo.m40191vf(String.valueOf(iM30469w4), iM30470ww, 0, false);
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: n */
    public int mo30347n() {
        return m30369a(this.f30654a);
    }
}
