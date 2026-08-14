package com.byazt.bvr;

import android.view.View;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7073em;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7116u;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p399gv.C8070l;
import com.byazt.p411hi.C8129a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p741wh.RewardJointEndCardFrameLayout;
import com.byazt.p817zn.C11134ot;
import com.byazt.tpb.AbstractC10133a;
import com.byazt.tpb.AbstractC10135fo;
import com.byazt.tpb.C10144y;

/* JADX INFO: renamed from: com.byazt.bvr.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 188, 120})
public class C7293mj extends AbstractC7295vf {

    /* JADX INFO: renamed from: gn */
    public int f30623gn;

    /* JADX INFO: renamed from: n */
    public int f30624n;

    /* JADX INFO: renamed from: r */
    public boolean f30625r;

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: au */
    public boolean mo30316au() {
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dd */
    public boolean mo30319dd() {
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: w */
    public boolean mo30356w() {
        return false;
    }

    public C7293mj(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
        this.f30623gn = 0;
        this.f30624n = 0;
        this.f30625r = false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30376vf(C7088k c7088k) {
        return C11134ot.m54451t(c7088k);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: g */
    public View mo30339g() {
        return C8460w.m38732vf(this.f30678vf);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: fo */
    public View mo30377fo() {
        if (C7115tn.m28849dt(this.f30654a)) {
            this.f30683z = new RewardJointEndCardFrameLayout(this.f30678vf, this.f30654a);
        }
        return super.mo30377fo();
    }

    @Override // com.byazt.bvr.AbstractC7295vf, com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: t */
    public void mo30324t() {
        this.f30665jq.m32548vf(4);
        this.f30655c.m32460a();
        this.f30678vf.m35896jq();
        if (C7115tn.m28855ju(this.f30654a)) {
            this.f30665jq.m32538a(true);
        }
        this.f30623gn = C11134ot.m54449i(this.f30654a);
        this.f30624n = C11134ot.m54453w(this.f30654a);
        if (C7115tn.m28849dt(this.f30654a)) {
            this.f30678vf.m35949w();
        }
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: xp */
    public boolean mo30327xp() {
        return C7115tn.m28849dt(this.f30654a) && C7088k.m28108t(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: mj */
    public int mo30345mj(boolean z) {
        int i;
        if (C7115tn.m28855ju(this.f30654a) || (i = this.f30623gn) == 0) {
            return 0;
        }
        return Math.max(0, ((int) Math.min(i, 27.0f)) - m30470ww());
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: mp */
    public int mo30346mp() {
        if (C7115tn.m28855ju(this.f30654a) || this.f30623gn == 0) {
            return 0;
        }
        return Math.max(0, ((int) Math.min((this.f30623gn * this.f30654a.m28170dq()) / 100.0f, 27.0f)) - m30470ww());
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: d */
    public void mo30318d() {
        this.f30665jq.m32555vf(true);
        this.f30661g.m40142w(8);
        if (C7115tn.m28861vf(this.f30654a)) {
            m30378kn();
        } else {
            this.f30665jq.m32541i(true);
            this.f30665jq.m32538a(this.f30654a.m28492wj());
        }
    }

    /* JADX INFO: renamed from: kn */
    public void m30378kn() {
        int iM28326om = this.f30654a.m28326om();
        if (iM28326om == 0) {
            this.f30661g.m40131i(0);
            this.f30665jq.m32541i(true);
            this.f30665jq.m32538a(this.f30654a.m28492wj());
        } else {
            if (iM28326om != 1) {
                if (iM28326om != 3) {
                    return;
                }
                this.f30665jq.m32541i(false);
                this.f30665jq.m32538a(false);
                this.f30665jq.m32556vf(false, null, null, true, true);
                return;
            }
            this.f30661g.m40131i(0);
            this.f30665jq.m32538a(this.f30654a.m28492wj());
            if (C7115tn.m28849dt(this.f30654a)) {
                this.f30665jq.m32541i(C7088k.m28108t(this.f30654a));
            } else {
                this.f30665jq.m32541i(C8070l.m36175vf(this.f30654a));
            }
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: y */
    public void mo30358y() {
        super.mo30358y();
        C8129a.m36552vf().m36560vf(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: a */
    public void mo30337a(boolean z) {
        super.mo30337a(z);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: h */
    public void mo30340h() {
        super.mo30340h();
        this.f30678vf.m35911mp();
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: qa */
    public void mo30350qa() {
        super.mo30350qa();
        C8129a.m36552vf().m36558a(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: s */
    public boolean mo30379s() {
        if (m30435ab() > 0) {
            return false;
        }
        if (!C7115tn.m28849dt(this.f30654a) && C7073em.m27824vf(this.f30654a) == 0) {
            return this.f30655c.m32486ot();
        }
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: yf */
    public void mo30329yf() {
        if (C7115tn.m28855ju(this.f30654a)) {
            return;
        }
        int iM30470ww = m30470ww();
        int i = this.f30623gn;
        int i2 = i - iM30470ww;
        if (iM30470ww >= i) {
            this.f30665jq.m32556vf(false, null, null, true, true);
            if (!C7115tn.m28855ju(this.f30654a)) {
                this.f30678vf.m35902l();
            }
        } else {
            int i3 = this.f30624n;
            if (i3 >= i) {
                this.f30665jq.m32556vf(false, String.valueOf(i2), null, false, false);
            } else if (iM30470ww >= i3) {
                this.f30665jq.m32556vf(false, String.valueOf(i2), "跳过", false, true);
            } else {
                this.f30665jq.m32556vf(false, String.valueOf(i2), (this.f30624n - iM30470ww) + "s后可跳过", false, false);
            }
        }
        this.f30678vf.mo35925t(0);
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: ls */
    public boolean mo30322ls() {
        return C7115tn.m28849dt(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: x */
    public boolean mo30326x() {
        return C7116u.m28873cz(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public AbstractC10133a.vf mo30352vf(C7088k c7088k, final AbstractC10135fo abstractC10135fo) {
        if (this.f30671ot.m32524i()) {
            return new AbstractC10133a.vf(false, 0, "");
        }
        this.f30678vf.m35884f();
        this.f30678vf.m35911mp();
        C10144y c10144y = new C10144y(this.f30678vf, c7088k);
        c10144y.m49487vf(this.f30655c.m32486ot());
        c10144y.m49486vf(m30442f());
        return c10144y.mo49466a(new AbstractC10135fo() { // from class: com.byazt.bvr.mj.1
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: vf */
            public void mo30361vf() {
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30361vf();
                }
                C7293mj.this.f30678vf.m35907m();
            }

            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: a */
            public void mo30359a() {
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30359a();
                }
            }
        });
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: n */
    public int mo30347n() {
        return m30375a(this.f30654a);
    }

    /* JADX INFO: renamed from: a */
    public static int m30375a(C7088k c7088k) {
        return C7115tn.m28861vf(c7088k) ? 6 : 0;
    }
}
