package com.byazt.bvr;

import com.byazt.ckr.C7389w;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7116u;
import com.byazt.p339dz.C7589i;
import com.byazt.p370fm.C7828i;
import com.byazt.p370fm.C7842w;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.bvr.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 188, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7292l extends AbstractC7295vf {
    /* JADX INFO: renamed from: a */
    public static int m30372a(C7088k c7088k) {
        return 1;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30373vf(C7088k c7088k) {
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dd */
    public boolean mo30319dd() {
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dg */
    public boolean mo30320dg() {
        return true;
    }

    public C7292l(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: au */
    public boolean mo30316au() {
        return mo30319dd();
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: xp */
    public boolean mo30327xp() {
        return !m30452mj() || C7116u.m28892t(this.f30654a, m30452mj());
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: d */
    public void mo30318d() {
        this.f30665jq.m32538a(this.f30654a.m28492wj());
        if (mo30356w()) {
            this.f30661g.m40131i(8);
            this.f30661g.m40142w(8);
            this.f30665jq.m32555vf(false);
        } else {
            this.f30661g.m40131i(0);
            this.f30661g.m40142w(0);
            this.f30665jq.m32541i(true);
        }
        this.f30678vf.mo35914oi();
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: or */
    public void mo30323or() {
        C7842w c7842w = this.f30656cp;
        if (c7842w != null) {
            ((C9957vf) c7842w.m48344vf(C9957vf.class)).m48090vf((Object) this.f30678vf);
        }
        C7828i c7828i = this.f30672p;
        if (c7828i != null) {
            ((C9957vf) c7828i.m48344vf(C9957vf.class)).m48090vf((Object) this.f30678vf);
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: cz */
    public void mo30374cz() {
        super.mo30374cz();
        this.f30678vf.mo35914oi();
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: yf */
    public void mo30329yf() {
        if (C7116u.m28873cz(this.f30654a)) {
            boolean z = !C7116u.m28890t();
            boolean zM28890t = C7116u.m28890t();
            this.f30678vf.mo35925t(0);
            if (m30470ww() > mo30371k() || this.f30668lg) {
                C7389w.f31118vf = 0;
                C7589i c7589i = this.f30665jq;
                boolean z2 = this.f30663h;
                c7589i.m32556vf(z2, z2 ? "领取成功" : "", z ? "跳过" : "", zM28890t, true);
                this.f30678vf.m35957yq();
                return;
            }
            int iM30469w = m30469w(true);
            int iM30469w2 = m30469w(false);
            C7389w.f31118vf = iM30469w;
            boolean z3 = m30470ww() > this.f30669mg.m38204t() || this.f30678vf.m35883em();
            boolean z4 = z && z3;
            boolean z5 = zM28890t && z3;
            C7589i c7589i2 = this.f30665jq;
            boolean z6 = this.f30663h;
            StringBuilder sb = new StringBuilder();
            sb.append(iM30469w2);
            sb.append("s");
            sb.append(this.f30663h ? "后可领取奖励" : "");
            c7589i2.m32556vf(z6, sb.toString(), z4 ? "跳过" : "", z5, z3);
            m30434a(iM30469w);
        }
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: ls */
    public boolean mo30322ls() {
        if (!this.f30663h) {
            return false;
        }
        if (C7084if.m28061vf(this.f30654a) == 2 && C7084if.m28049a(this.f30654a) == 3) {
            return false;
        }
        return (C7084if.m28061vf(this.f30654a) == 2 && C7084if.m28049a(this.f30654a) == 7) ? false : true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: x */
    public boolean mo30326x() {
        return C7116u.m28873cz(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: n */
    public int mo30347n() {
        return m30372a(this.f30654a);
    }
}
