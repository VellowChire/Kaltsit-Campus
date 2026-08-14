package com.byazt.p339dz;

import android.widget.FrameLayout;
import com.byazt.fal.AbstractC7748vf;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p289bu.C7279dt;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p399gv.C8070l;
import com.byazt.p399gv.C8076z;
import com.byazt.p427hz.C8196w;
import com.byazt.p465jp.InterfaceC8550a;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p787ye.C10900a;
import com.byazt.p787ye.C10901vf;
import com.byazt.p818zo.C11152cz;
import com.byazt.sto.C10012vf;
import java.io.File;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.dz.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 153, 80})
public class C7592w {

    /* JADX INFO: renamed from: dt */
    public long f32329dt;

    /* JADX INFO: renamed from: fo */
    public TTBaseVideoActivity f32330fo;

    /* JADX INFO: renamed from: h */
    public long f32332h;

    /* JADX INFO: renamed from: i */
    public int f32333i;

    /* JADX INFO: renamed from: ju */
    public String f32334ju;

    /* JADX INFO: renamed from: l */
    public FrameLayout f32335l;

    /* JADX INFO: renamed from: lg */
    public C10012vf f32336lg;

    /* JADX INFO: renamed from: mj */
    public InterfaceC8551t f32337mj;

    /* JADX INFO: renamed from: qa */
    public C8196w f32338qa;

    /* JADX INFO: renamed from: w */
    public boolean f32341w;

    /* JADX INFO: renamed from: y */
    public long f32342y;

    /* JADX INFO: renamed from: z */
    public C7088k f32343z;

    /* JADX INFO: renamed from: g */
    public final int f32331g = 210;

    /* JADX INFO: renamed from: vf */
    public boolean f32340vf = false;

    /* JADX INFO: renamed from: a */
    public boolean f32327a = false;

    /* JADX INFO: renamed from: t */
    public boolean f32339t = false;

    /* JADX INFO: renamed from: cz */
    public boolean f32328cz = false;

    public C7592w(TTBaseVideoActivity tTBaseVideoActivity) {
        this.f32330fo = tTBaseVideoActivity;
    }

    /* JADX INFO: renamed from: vf */
    public void m32657vf(C7088k c7088k) {
        this.f32343z = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public void m32656vf(FrameLayout frameLayout, String str, boolean z) {
        if (this.f32328cz) {
            return;
        }
        this.f32328cz = true;
        this.f32335l = frameLayout;
        this.f32334ju = str;
        this.f32341w = z;
        if (z) {
            this.f32337mj = new C10900a(this.f32330fo, frameLayout, this.f32343z, this.f32336lg);
        } else {
            this.f32337mj = new C10901vf(this.f32330fo, frameLayout, this.f32343z, this.f32336lg);
        }
        this.f32333i = (int) m32650td();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m32665vf() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        return (interfaceC8551t == null || interfaceC8551t.mo33183cz() == null || !this.f32337mj.mo33183cz().isCompleted()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32620a() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        return (interfaceC8551t == null || interfaceC8551t.mo33183cz() == null || !this.f32337mj.mo33183cz().isPlaying()) ? false : true;
    }

    /* JADX INFO: renamed from: t */
    public boolean m32649t() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        return (interfaceC8551t == null || interfaceC8551t.mo33183cz() == null || !this.f32337mj.mo33183cz().isPaused()) ? false : true;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m32625dt() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        return interfaceC8551t != null && interfaceC8551t.mo34005cp();
    }

    /* JADX INFO: renamed from: i */
    public boolean m32632i() {
        return this.f32327a;
    }

    /* JADX INFO: renamed from: vf */
    public void m32663vf(boolean z) {
        this.f32327a = z;
    }

    /* JADX INFO: renamed from: w */
    public long m32667w() {
        return this.f32342y;
    }

    /* JADX INFO: renamed from: vf */
    public void m32654vf(long j) {
        this.f32342y = j;
    }

    /* JADX INFO: renamed from: a */
    public void m32619a(boolean z) {
        int i;
        if (this.f32337mj == null) {
            return;
        }
        if (z) {
            i = m32647s() ? 2 : 4;
        } else {
            i = m32647s() ? 0 : 1;
        }
        C11152cz.vf vfVar = new C11152cz.vf();
        vfVar.m54737a(m32624cz());
        vfVar.m54752t(1 ^ (m32647s() ? 1 : 0));
        vfVar.m54740dt(i);
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (!(interfaceC8551t instanceof AbstractC7748vf) || ((AbstractC7748vf) interfaceC8551t).f32610ot.m30263vf(128)) {
            return;
        }
        ((AbstractC7748vf) this.f32337mj).f32610ot.m30261t(128);
        C7279dt.m30238t(this.f32337mj.mo33192jq(), vfVar);
    }

    /* JADX INFO: renamed from: f */
    private void m32616f() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t == null || interfaceC8551t.mo33183cz() == null) {
            return;
        }
        this.f32342y = this.f32337mj.mo33219z();
        if (this.f32337mj.mo33183cz().isStarted() || !this.f32337mj.mo33183cz().isCompleted()) {
            this.f32337mj.mo34045w();
            this.f32337mj.mo34012g();
            this.f32327a = true;
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m32638mj() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t == null) {
            return;
        }
        interfaceC8551t.mo34012g();
        this.f32337mj = null;
    }

    /* JADX INFO: renamed from: y */
    public void m32670y() {
        if (this.f32337mj != null && m32620a()) {
            this.f32337mj.mo33180a(true);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m32629g() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo34011fo();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32655vf(long j, boolean z) {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t == null || this.f32339t) {
            return;
        }
        if (j != 0) {
            interfaceC8551t.mo34031vf(j);
            this.f32337mj.mo33180a(z);
        } else {
            interfaceC8551t.mo34047y();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32662vf(Map<String, Object> map) {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t == null || this.f32339t) {
            return;
        }
        interfaceC8551t.mo34042vf(map);
    }

    /* JADX INFO: renamed from: fo */
    public void m32628fo() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo33998a();
        }
    }

    /* JADX INFO: renamed from: z */
    public boolean m32672z() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            return interfaceC8551t.mo33185dt();
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean m32635l() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            return interfaceC8551t.mo33191i();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m32618a(Map<String, Object> map) {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo34003a(map);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32659vf(AbstractC7748vf.vf vfVar) {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t instanceof AbstractC7748vf) {
            ((AbstractC7748vf) interfaceC8551t).m34033vf(vfVar);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m32648t(boolean z) {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo33180a(z);
        }
    }

    /* JADX INFO: renamed from: ju */
    public boolean m32634ju() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            return interfaceC8551t.mo33206tn();
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public long m32631h() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            return interfaceC8551t.mo33190h();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: lg */
    public int m32636lg() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            return interfaceC8551t.mo34018lg();
        }
        return 0;
    }

    /* JADX INFO: renamed from: qa */
    public long m32645qa() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            return interfaceC8551t.mo33219z();
        }
        return this.f32342y;
    }

    /* JADX INFO: renamed from: cz */
    public long m32624cz() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            return interfaceC8551t.mo33193l();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: jq */
    public int m32633jq() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            return interfaceC8551t.mo34016ju();
        }
        return 0;
    }

    /* JADX INFO: renamed from: tn */
    public void m32651tn() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t == null || interfaceC8551t.mo33183cz() == null) {
            return;
        }
        this.f32337mj.mo33183cz().stop();
    }

    /* JADX INFO: renamed from: c */
    public long m32622c() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            return interfaceC8551t.mo33190h();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ot */
    public boolean m32641ot() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            if (interfaceC8551t.mo33183cz() != null) {
                InterfaceC9641mj interfaceC9641mjMo33183cz = this.f32337mj.mo33183cz();
                if (interfaceC9641mjMo33183cz.isPaused() || interfaceC9641mjMo33183cz.isReleased()) {
                    ((AbstractC7748vf) this.f32337mj).m34017k();
                    return true;
                }
            } else if (m32632i()) {
                m32663vf(false);
                ((AbstractC7748vf) this.f32337mj).m34017k();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: cp */
    public boolean m32623cp() {
        return this.f32337mj != null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m32642p() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        return interfaceC8551t != null && interfaceC8551t.mo33183cz() == null;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m32666vf(long j, boolean z, int i) {
        if (this.f32337mj == null || C7104ox.m28719lg(this.f32343z) == null) {
            return false;
        }
        C8196w c8196wM28724vf = this.f32338qa;
        if (c8196wM28724vf == null) {
            File file = new File(C8076z.m36216vf(this.f32343z.m28133ay()).getRewardFullCacheDir(), C7104ox.m28727y(this.f32343z));
            if (file.exists() && file.length() > 0) {
                this.f32340vf = true;
            }
            c8196wM28724vf = C7104ox.m28724vf(1, this.f32343z);
            c8196wM28724vf.setCid(this.f32343z.mo28171dt());
            FrameLayout frameLayout = this.f32335l;
            c8196wM28724vf.setWidth(frameLayout == null ? 100 : frameLayout.getWidth());
            FrameLayout frameLayout2 = this.f32335l;
            c8196wM28724vf.setHeight(frameLayout2 != null ? frameLayout2.getHeight() : 100);
            c8196wM28724vf.setLogExtra(this.f32343z.mo28488w_());
            c8196wM28724vf.setCurrent(j);
            c8196wM28724vf.setQuiet(z);
            if (C8070l.m36175vf(this.f32343z)) {
                c8196wM28724vf.setAudio(true);
            }
        }
        return this.f32337mj.mo34044vf(c8196wM28724vf);
    }

    /* JADX INFO: renamed from: e */
    public void m32626e() {
        m32638mj();
    }

    /* JADX INFO: renamed from: pw */
    public void m32644pw() {
        try {
            this.f32330fo.m35892h(1);
        } catch (Throwable th) {
            C8826qa.m41125dt("TTBaseVideoActivity", "onPause throw Exception :" + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: ww */
    public void m32668ww() {
        try {
            this.f32330fo.m35905lg(1);
        } catch (Throwable th) {
            C8826qa.m41125dt("TTBaseVideoActivity", "onContinue throw Exception :" + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32664vf(boolean z, TTBaseVideoActivity tTBaseVideoActivity) {
        boolean zMo30531dt;
        long jMo30534i;
        boolean zMo30539w;
        if (z || this.f32330fo.m35931u()) {
            return;
        }
        if (m32649t()) {
            InterfaceC7747a interfaceC7747aMo30443fj = this.f32330fo.m35871b().mo30443fj();
            if (interfaceC7747aMo30443fj != null) {
                zMo30531dt = interfaceC7747aMo30443fj.mo30531dt();
                jMo30534i = interfaceC7747aMo30443fj.mo30534i();
                zMo30539w = interfaceC7747aMo30443fj.mo30539w();
            } else {
                zMo30531dt = false;
                jMo30534i = 0;
                zMo30539w = false;
            }
            if (zMo30531dt) {
                m32616f();
                m32660vf(tTBaseVideoActivity);
            } else {
                m32655vf(jMo30534i, zMo30539w);
            }
            C8826qa.m41136vf("TTBaseVideoActivity", "resumeOrRestartVideo: continue play");
            return;
        }
        m32616f();
        m32660vf(tTBaseVideoActivity);
        C8826qa.m41136vf("TTBaseVideoActivity", "resumeOrRestartVideo: recreate video player & exec play");
    }

    /* JADX INFO: renamed from: vf */
    public void m32660vf(TTBaseVideoActivity tTBaseVideoActivity) {
        if (!m32641ot() || tTBaseVideoActivity == null) {
            return;
        }
        tTBaseVideoActivity.m35868a(m32667w(), true);
    }

    /* JADX INFO: renamed from: td */
    public double m32650td() {
        double dM28720mj = C7104ox.m28720mj(this.f32343z);
        return (C7104ox.m28719lg(this.f32343z) == null || this.f32343z.m28371rl() <= 0 || dM28720mj <= ((double) this.f32343z.m28371rl())) ? dM28720mj : this.f32343z.m28371rl();
    }

    /* JADX INFO: renamed from: yz */
    public int m32671yz() {
        return this.f32333i;
    }

    /* JADX INFO: renamed from: mg */
    public long m32637mg() {
        if (m32672z()) {
            double dM37230w = C7104ox.m28710cz(this.f32343z).m37230w() * 1000.0d * ((double) m32630gn().m34010f());
            long j = this.f32329dt;
            if (dM37230w - j > 210.0d) {
                long j2 = (long) (j + dM37230w);
                this.f32332h = j2;
                return j2;
            }
        }
        return Math.max(this.f32329dt, this.f32332h);
    }

    /* JADX INFO: renamed from: a */
    public void m32617a(long j) {
        this.f32329dt = j;
        if (!m32635l() && m32672z()) {
            this.f32333i = (int) Math.max(0L, Math.round(m32650td() - ((this.f32329dt + (C7104ox.m28710cz(this.f32343z).m37230w() * 1000.0d)) / 1000.0d)));
        } else {
            this.f32333i = Math.max(0, (int) (m32650td() - (this.f32329dt / 1000)));
        }
    }

    /* JADX INFO: renamed from: gn */
    public AbstractC7748vf m32630gn() {
        return (AbstractC7748vf) m32669xj();
    }

    /* JADX INFO: renamed from: n */
    public boolean m32640n() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t == null) {
            return false;
        }
        return interfaceC8551t.mo34028t();
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC8550a m32646r() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            return interfaceC8551t.mo33192jq();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public boolean m32647s() {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t == null || interfaceC8551t.mo33183cz() == null) {
            return false;
        }
        return this.f32337mj.mo33183cz().isFirstFrameSuccess();
    }

    /* JADX INFO: renamed from: vf */
    public void m32653vf(int i) {
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo34030vf(i);
        }
    }

    /* JADX INFO: renamed from: xj */
    public InterfaceC8551t m32669xj() {
        return this.f32337mj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: fj */
    public void m32627fj() {
        boolean zM30263vf;
        C11152cz.vf vfVar = new C11152cz.vf();
        vfVar.m54737a(m32624cz());
        vfVar.m54745i(3);
        vfVar.m54762w(m32633jq());
        InterfaceC8551t interfaceC8551t = this.f32337mj;
        if (interfaceC8551t instanceof AbstractC7748vf) {
            ((AbstractC7748vf) interfaceC8551t).f32610ot.m30261t(32);
            zM30263vf = ((AbstractC7748vf) this.f32337mj).f32610ot.m30263vf(2);
        } else {
            zM30263vf = 0;
        }
        C7279dt.m30249vf(m32646r(), vfVar, this.f32330fo.m35955y(), !zM30263vf);
    }

    /* JADX INFO: renamed from: po */
    public boolean m32643po() {
        return this.f32339t;
    }

    /* JADX INFO: renamed from: ab */
    public void m32621ab() {
        this.f32339t = true;
    }

    /* JADX INFO: renamed from: mp */
    public void m32639mp() {
        try {
            InterfaceC8551t interfaceC8551t = this.f32337mj;
            if (interfaceC8551t instanceof AbstractC7748vf) {
                ((AbstractC7748vf) interfaceC8551t).m34009em();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32658vf(C7088k c7088k, InterfaceC8551t interfaceC8551t, C8196w c8196w) {
        this.f32343z = c7088k;
        this.f32337mj = interfaceC8551t;
        this.f32338qa = c8196w;
    }

    /* JADX INFO: renamed from: vf */
    public void m32661vf(C10012vf c10012vf) {
        this.f32336lg = c10012vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m32652vf(float f) {
        if (this.f32337mj.mo33183cz() != null) {
            this.f32337mj.mo33183cz().setPlaySpeedRatio(f);
        }
    }
}
