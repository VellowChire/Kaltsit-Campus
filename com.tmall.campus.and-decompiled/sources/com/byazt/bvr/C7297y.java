package com.byazt.bvr;

import com.byazt.ckr.C7389w;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.p271az.C7060au;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7116u;
import com.byazt.p282bj.C7244vf;
import com.byazt.p370fm.C7828i;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p419hr.C8154vf;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.sto.AbstractC10010i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.byazt.bvr.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 188, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7297y extends AbstractC7295vf {

    /* JADX INFO: renamed from: ab */
    public C7244vf f30701ab;

    /* JADX INFO: renamed from: fj */
    public final AtomicBoolean f30702fj;

    /* JADX INFO: renamed from: gn */
    public final AtomicLong f30703gn;

    /* JADX INFO: renamed from: mp */
    public final InterfaceC7747a f30704mp;

    /* JADX INFO: renamed from: n */
    public final int f30705n;

    /* JADX INFO: renamed from: po */
    public final AtomicBoolean f30706po;

    /* JADX INFO: renamed from: r */
    public long f30707r;

    /* JADX INFO: renamed from: s */
    public final AtomicBoolean f30708s;

    /* JADX INFO: renamed from: xj */
    public final AtomicBoolean f30709xj;

    /* JADX INFO: renamed from: a */
    public static int m30517a(C7088k c7088k) {
        return 10;
    }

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

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: ls */
    public boolean mo30322ls() {
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: tc */
    public boolean mo30325tc() {
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: xp */
    public boolean mo30327xp() {
        return true;
    }

    public C7297y(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
        this.f30705n = 4;
        this.f30707r = 4L;
        this.f30708s = new AtomicBoolean(false);
        this.f30709xj = new AtomicBoolean(false);
        this.f30702fj = new AtomicBoolean(false);
        this.f30706po = new AtomicBoolean(false);
        this.f30703gn = new AtomicLong();
        this.f30704mp = new InterfaceC7747a() { // from class: com.byazt.bvr.y.1
            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: vf */
            public boolean mo30538vf() {
                if (!C7297y.this.f30702fj.get() && !C7060au.m27589a(C7297y.this.f30654a)) {
                    return false;
                }
                C7297y.this.m30522hz();
                return true;
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: a */
            public void mo30530a() {
                C7297y.this.f30702fj.set(false);
                C7297y.this.f30661g.m40131i(8);
                if (!C7297y.this.m30452mj()) {
                    C7297y.this.f30678vf.m35907m();
                }
                C7297y.this.f30678vf.m35916p();
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: vf */
            public void mo30537vf(long j, long j2) {
                C7297y.this.f30677tn.m32617a(j);
                C7297y.this.mo30455ot();
                C7297y.this.f30703gn.set(j);
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: t */
            public void mo30536t() {
                C7297y.this.mo30357xj();
                C7297y.this.f30706po.set(true);
                C7297y.this.f30678vf.m35902l();
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: dt */
            public boolean mo30531dt() {
                return C7297y.this.f30706po.get();
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: i */
            public long mo30534i() {
                return C7297y.this.f30703gn.get();
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: w */
            public boolean mo30539w() {
                return C7297y.this.f30671ot.m32532w();
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: mj */
            public Map<String, Object> mo30535mj() {
                HashMap map = new HashMap();
                map.put("refer", "in_video");
                return map;
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: y */
            public void mo30540y() {
                C7297y.this.m30521gt();
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: g */
            public void mo30533g() {
                C7297y.this.f30678vf.m35907m();
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: fo */
            public void mo30532fo() {
                TTBaseVideoActivity tTBaseVideoActivity2 = C7297y.this.f30678vf;
                if (tTBaseVideoActivity2 != null) {
                    tTBaseVideoActivity2.m35959z();
                }
            }

            @Override // com.byazt.fal.InterfaceC7747a
            /* JADX INFO: renamed from: z */
            public int mo30541z() {
                return C7297y.this.f30702fj.get() ? 1 : 2;
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30528vf(C7088k c7088k) {
        return C7060au.m27593vf(c7088k);
    }

    /* JADX INFO: renamed from: kn */
    public void m30529kn() {
        if (this.f30709xj.get()) {
            return;
        }
        int iM32637mg = (int) this.f30677tn.m32637mg();
        int iM32622c = (int) this.f30677tn.m32622c();
        int iM27592t = C7060au.m27592t(this.f30654a);
        if (iM27592t == 1) {
            m30527vf(C7060au.m27590dt(this.f30654a), iM32622c, 1000 * ((long) this.f30669mg.m38202i()), false);
        } else if (iM27592t == 2) {
            m30527vf((int) (iM32622c * 0.001f * 0.01f * C7060au.m27590dt(this.f30654a)), iM32622c, iM32637mg, false);
        } else {
            if (iM27592t != 3) {
                return;
            }
            m30527vf(m30435ab(), iM32622c, iM32637mg, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hz */
    public void m30522hz() {
        this.f30661g.m40131i(0);
        this.f30678vf.m35884f();
        this.f30701ab.m29924t();
        this.f30678vf.m35874cp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gt */
    public void m30521gt() {
        this.f30708s.set(false);
    }

    /* JADX INFO: renamed from: vf */
    private void m30527vf(int i, long j, long j2, boolean z) {
        if (z) {
            if (i <= 3) {
                m30520gq();
            }
        } else if (i > 0) {
            long j3 = ((long) i) * 1000;
            if (j3 > j) {
                return;
            }
            long j4 = j3 - j2;
            if (j4 <= 0 || Math.abs(j4) > 3200) {
                return;
            }
            m30520gq();
        }
    }

    /* JADX INFO: renamed from: gq */
    private void m30520gq() {
        this.f30709xj.set(true);
        this.f30701ab.m29925vf();
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: d */
    public void mo30318d() {
        this.f30661g.m40131i(8);
        this.f30661g.m40142w(0);
        this.f30665jq.m32541i(true);
        this.f30665jq.m32546t(true);
        this.f30665jq.m32538a(true);
        this.f30665jq.m32555vf(true);
        this.f30678vf.mo35914oi();
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: or */
    public void mo30323or() {
        C7828i c7828i = this.f30672p;
        if (c7828i != null) {
            ((C9957vf) c7828i.m48344vf(C9957vf.class)).m48086vf(this.f30704mp);
            ((C8154vf) this.f30672p.m48344vf(C8154vf.class)).m36851vf(this.f30704mp);
        }
        AbstractC10010i abstractC10010i = this.f30681y;
        if (abstractC10010i != null) {
            ((C9957vf) abstractC10010i.m48344vf(C9957vf.class)).m48086vf(this.f30704mp);
            ((C8154vf) this.f30681y.m48344vf(C8154vf.class)).m36851vf(this.f30704mp);
        }
        C7244vf c7244vf = new C7244vf(this.f30678vf, this.f30654a, this.f30704mp);
        this.f30701ab = c7244vf;
        c7244vf.m29928vf(this.f30678vf.m35922s().getSceneFrameContainer(), this.f30678vf.m35922s().getSceneFrame());
        this.f30708s.set(C7060au.m27592t(this.f30654a) != 0);
        if (this.f30708s.get()) {
            this.f30674qa = true;
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: n */
    public int mo30347n() {
        return m30517a(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: yf */
    public void mo30329yf() {
        m30524my();
        if (C7116u.m28873cz(this.f30654a)) {
            this.f30678vf.mo35925t(0);
            if (m30470ww() > mo30371k() || this.f30668lg) {
                C7389w.f31118vf = 0;
            }
            m30434a(m30469w(true));
            C7389w.f31118vf = m30442f();
        }
    }

    /* JADX INFO: renamed from: my */
    private void m30524my() {
        if (this.f30708s.get()) {
            m30529kn();
            m30523mq();
        }
    }

    /* JADX INFO: renamed from: mq */
    private void m30523mq() {
        if (this.f30709xj.get()) {
            long j = this.f30707r - 1;
            this.f30707r = j;
            if (j != 0) {
                if (j > 0) {
                    this.f30701ab.m29927vf(j);
                }
            } else {
                this.f30701ab.m29927vf(j);
                this.f30702fj.set(true);
                if (m30452mj()) {
                    this.f30701ab.m29929vf(this.f30672p);
                } else {
                    this.f30701ab.m29929vf(this.f30681y);
                }
            }
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: ot */
    public void mo30455ot() {
        super.mo30455ot();
        this.f30674qa = false;
        boolean z = ((int) (this.f30677tn.m32637mg() / 1000)) >= this.f30669mg.m38204t() || this.f30678vf.m35883em();
        if (this.f30677tn.m32640n()) {
            this.f30665jq.m32556vf(false, null, "跳过", false, true);
            return;
        }
        int iM32671yz = this.f30677tn.m32671yz();
        if (this.f30677tn.m32665vf()) {
            return;
        }
        this.f30665jq.m32556vf(false, iM32671yz + "s", z ? "跳过" : "", false, z);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: xj */
    public void mo30357xj() {
        super.mo30357xj();
        this.f30665jq.m32556vf(false, "奖励已领取", "跳过", false, true);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: pw */
    public void mo30349pw() {
        super.mo30349pw();
        this.f30665jq.m32556vf(false, "奖励已领取", "跳过", false, true);
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: x */
    public boolean mo30326x() {
        return C7116u.m28873cz(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: fj */
    public InterfaceC7747a mo30443fj() {
        return this.f30704mp;
    }
}
