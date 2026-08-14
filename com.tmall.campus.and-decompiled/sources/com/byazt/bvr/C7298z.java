package com.byazt.bvr;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p339dz.C7589i;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p411hi.C8129a;
import com.byazt.p468js.C8571mj;
import com.byazt.p487kp.C8673a;
import com.byazt.p487kp.C8680vf;
import com.byazt.p587pl.C9488fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11134ot;
import com.byazt.sql.C9992vf;
import com.byazt.tpb.AbstractC10133a;
import com.byazt.tpb.AbstractC10135fo;
import com.byazt.tpb.C10144y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bvr.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 188, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7298z extends AbstractC7295vf {

    /* JADX INFO: renamed from: gn */
    public int f30711gn;

    /* JADX INFO: renamed from: n */
    public int f30712n;

    /* JADX INFO: renamed from: r */
    public C8571mj f30713r;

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

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: w */
    public boolean mo30356w() {
        return false;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: xp */
    public boolean mo30327xp() {
        return false;
    }

    public C7298z(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
        this.f30711gn = 0;
        this.f30712n = 0;
        C8571mj c8571mj = new C8571mj(c7088k);
        this.f30713r = c8571mj;
        c8571mj.m39595vf(true);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30543vf(C7088k c7088k) {
        return c7088k.m28399tc() == 1 && C7115tn.m28861vf(c7088k);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: a */
    public void mo30337a(boolean z) {
        super.mo30337a(z);
        this.f30713r.m39594t();
        C8673a c8673a = this.f30661g;
        if (c8673a instanceof C8680vf) {
            ((C8680vf) c8673a).m40229g();
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: t */
    public void mo30460t(boolean z) {
        super.mo30460t(z);
        C8673a c8673a = this.f30661g;
        if (c8673a instanceof C8680vf) {
            if (((C8680vf) c8673a).m40235w()) {
                this.f30713r.m39597vf(((C8680vf) this.f30661g).m40230i().get());
            }
            ((C8680vf) this.f30661g).m40236y();
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: qa */
    public void mo30350qa() {
        super.mo30350qa();
        C8673a c8673a = this.f30661g;
        if ((c8673a instanceof C8680vf) && ((C8680vf) c8673a).m40235w()) {
            this.f30713r.m39593dt();
        }
        this.f30661g.mo40129fo();
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: h */
    public void mo30340h() {
        super.mo30340h();
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: d */
    public void mo30318d() {
        this.f30661g.m40131i(0);
        this.f30665jq.m32555vf(true);
        if (C9488fo.m45366dt(this.f30654a)) {
            this.f30665jq.m32541i(true);
        }
        if (C9488fo.m45368i(this.f30654a) || C9488fo.m45366dt(this.f30654a)) {
            this.f30665jq.m32538a(false);
        } else {
            this.f30665jq.m32538a(this.f30654a.m28492wj());
        }
        if (C9488fo.m45370t(this.f30654a)) {
            this.f30665jq.m32546t(true);
            this.f30665jq.m32541i(true);
            C7589i c7589i = this.f30665jq;
            boolean z = this.f30663h;
            StringBuilder sb = new StringBuilder();
            sb.append(m30435ab());
            sb.append("s");
            sb.append(this.f30663h ? "后可领取奖励" : "");
            c7589i.m32556vf(z, sb.toString(), null, true, true);
            return;
        }
        this.f30665jq.m32541i(false);
        this.f30665jq.m32556vf(false, null, null, true, true);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: i */
    public void mo30342i(boolean z) {
        super.mo30342i(z);
        if (C9488fo.m45366dt(this.f30654a)) {
            ((C8680vf) this.f30661g).m40227a(z);
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: s */
    public boolean mo30379s() {
        if (m30435ab() > 0) {
            return false;
        }
        if (!C9488fo.m45368i(this.f30654a)) {
            return true;
        }
        ((C8680vf) this.f30661g).m40233vf(0);
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: mj */
    public int mo30345mj(boolean z) {
        if ((this.f30655c.m32513xj() && C7115tn.m28861vf(this.f30654a)) || this.f30711gn == 0) {
            return 0;
        }
        if (C9488fo.m45368i(this.f30654a) || C9488fo.m45366dt(this.f30654a)) {
            return Math.max(this.f30711gn - m30470ww(), 0);
        }
        return Math.max(Math.min(this.f30711gn, 27) - m30470ww(), 0);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: mp */
    public int mo30346mp() {
        if ((this.f30655c.m32513xj() && C7115tn.m28861vf(this.f30654a)) || this.f30711gn == 0) {
            return 0;
        }
        if (C9488fo.m45368i(this.f30654a) || C9488fo.m45366dt(this.f30654a)) {
            return Math.max(this.f30711gn - m30470ww(), 0);
        }
        return Math.max(((int) Math.min((this.f30711gn * this.f30654a.m28170dq()) / 100.0f, 27.0f)) - m30470ww(), 0);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: y */
    public void mo30358y() {
        JSONObject jSONObjectM48241t;
        super.mo30358y();
        C8129a.m36552vf().m36560vf(this.f30654a);
        if (C9488fo.m45368i(this.f30654a) || C9488fo.m45366dt(this.f30654a)) {
            C9992vf c9992vfM28290ls = this.f30654a.m28290ls();
            this.f30711gn = 30;
            if (c9992vfM28290ls != null && (jSONObjectM48241t = c9992vfM28290ls.m48241t()) != null) {
                this.f30711gn = jSONObjectM48241t.optInt("reward_time", 30);
            }
        } else {
            this.f30711gn = C11134ot.m54449i(this.f30654a);
        }
        this.f30712n = C11134ot.m54453w(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: g */
    public View mo30339g() {
        FrameLayout frameLayout = new FrameLayout(this.f30678vf);
        frameLayout.setId(2114387959);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // com.byazt.bvr.AbstractC7295vf, com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: t */
    public void mo30324t() {
        this.f30665jq.m32548vf(4);
        this.f30661g.m40137t(true);
        if (C9488fo.m45368i(this.f30654a) || C9488fo.m45366dt(this.f30654a)) {
            ((C8680vf) this.f30661g).m40233vf(Math.max(0, this.f30711gn - m30470ww()));
        }
        this.f30678vf.m35867a(true, true);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public C8673a mo30351vf(boolean z) {
        C8680vf c8680vf = new C8680vf(this.f30678vf, this.f30654a, z, this.f30713r, this.f30665jq);
        this.f30661g = c8680vf;
        return c8680vf;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public AbstractC10133a.vf mo30352vf(final C7088k c7088k, final AbstractC10135fo abstractC10135fo) {
        this.f30678vf.m35884f();
        this.f30678vf.m35911mp();
        C10144y c10144y = new C10144y(this.f30678vf, c7088k);
        c10144y.m49487vf(this.f30655c.m32486ot());
        c10144y.m49486vf(m30442f());
        return c10144y.mo49466a(new AbstractC10135fo() { // from class: com.byazt.bvr.z.1
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: vf */
            public void mo30361vf() {
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30361vf();
                }
                if (C9488fo.m45366dt(c7088k) && ((C8680vf) C7298z.this.f30661g).m40228dt()) {
                    return;
                }
                C7298z.this.f30678vf.m35907m();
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
    /* JADX INFO: renamed from: p */
    public void mo30348p() {
        if (C9488fo.m45366dt(this.f30654a) && ((C8680vf) this.f30661g).m40232t()) {
            ((C8680vf) this.f30661g).m40234vf(false);
        }
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: yf */
    public void mo30329yf() {
        int iM30470ww = m30470ww();
        int iMax = Math.max(0, this.f30711gn - iM30470ww);
        if (!this.f30655c.m32513xj()) {
            int i = this.f30711gn;
            if (iM30470ww >= i) {
                if (C9488fo.m45370t(this.f30654a)) {
                    C7589i c7589i = this.f30665jq;
                    boolean z = this.f30663h;
                    c7589i.m32556vf(z, z ? "领取成功" : "", null, true, true);
                } else {
                    this.f30665jq.m32556vf(false, null, null, true, true);
                }
                this.f30678vf.m35902l();
            } else if (this.f30712n >= i) {
                this.f30665jq.m32556vf(false, String.valueOf(iMax), null, false, false);
            } else if (C9488fo.m45370t(this.f30654a)) {
                C7589i c7589i2 = this.f30665jq;
                boolean z2 = this.f30663h;
                StringBuilder sb = new StringBuilder();
                sb.append(iMax);
                sb.append("s");
                sb.append(this.f30663h ? "后可领取奖励" : "");
                c7589i2.m32556vf(z2, sb.toString(), null, this.f30712n <= iM30470ww, true);
            } else if (C9488fo.m45368i(this.f30654a) || C9488fo.m45366dt(this.f30654a)) {
                if (iM30470ww >= this.f30712n) {
                    this.f30665jq.m32556vf(false, null, null, true, true);
                }
            } else if (iM30470ww >= this.f30712n) {
                this.f30665jq.m32556vf(false, String.valueOf(iMax), "跳过", false, true);
            } else {
                this.f30665jq.m32556vf(false, String.valueOf(iMax), (this.f30712n - iM30470ww) + "s后可跳过", false, false);
            }
        }
        this.f30678vf.mo35925t(0);
        if (C9488fo.m45368i(this.f30654a)) {
            ((C8680vf) this.f30661g).m40233vf(iMax);
        }
        if (iMax == 0) {
            C8673a c8673a = this.f30661g;
            if (c8673a instanceof C8680vf) {
                ((C8680vf) c8673a).m40231mj();
            }
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: n */
    public int mo30347n() {
        return m30542a(this.f30654a);
    }

    /* JADX INFO: renamed from: a */
    public static int m30542a(C7088k c7088k) {
        return C9488fo.m45370t(c7088k) ? 6 : 7;
    }
}
