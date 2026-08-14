package com.byazt.p826zx;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.bhf.C7232y;
import com.byazt.cxp.C7462i;
import com.byazt.ezd.C7726a;
import com.byazt.mgv.InterfaceC8934dt;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7092ls;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7102or;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7118vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8076z;
import com.byazt.p468js.C8567dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p593ps.C9519a;
import com.byazt.p595pw.C9530i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p704uq.C10256g;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10261w;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p814zk.C11079i;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11138qa;
import com.byazt.xft.C10710vf;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.zx.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 895, 16})
public abstract class AbstractC11218vf {

    /* JADX INFO: renamed from: w */
    public C11216i f51443w;

    /* JADX INFO: renamed from: vf */
    public long f51442vf = 0;

    /* JADX INFO: renamed from: a */
    public long f51438a = 0;

    /* JADX INFO: renamed from: t */
    public AtomicBoolean f51441t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f51439dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public AtomicBoolean f51440i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.byazt.zx.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo40319vf();

        /* JADX INFO: renamed from: vf */
        void mo40320vf(C10261w c10261w);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo55053a();

    /* JADX INFO: renamed from: t */
    public abstract void mo55054t();

    /* JADX INFO: renamed from: vf */
    public abstract void mo55055vf(C7092ls c7092ls, C7762a c7762a, boolean z);

    /* JADX INFO: renamed from: vf */
    public abstract void mo55056vf(InterfaceC8934dt<C10256g, C10258mj> interfaceC8934dt, C7088k c7088k, C7762a c7762a, boolean z);

    /* JADX INFO: renamed from: vf */
    public abstract void mo55057vf(C10258mj c10258mj, String str, vf vfVar, C11216i c11216i);

    /* JADX INFO: renamed from: vf */
    public abstract void mo55058vf(String str, C7088k c7088k);

    /* JADX INFO: renamed from: vf */
    public abstract void mo55059vf(String str, String str2, boolean z, boolean z2, Object obj);

    /* JADX INFO: renamed from: vf */
    public static AbstractC11218vf m55073vf() {
        return (C7462i.m31753vf().m31779z() & 16) == 16 ? new C11217t() : new C11215dt();
    }

    /* JADX INFO: renamed from: vf */
    public void m55078vf(C10261w c10261w, C7762a c7762a, boolean z, int i) {
        if (m55074vf(i) && C11079i.m54044vf(c10261w.mo50210a()) && !this.f51441t.get()) {
            this.f51441t.set(true);
            C10710vf.m52546vf("Splash_FullLink", "cacheRealTimeAdWhenTimeout start");
            mo55055vf(new C7092ls(c10261w.m50215dt(), c10261w.mo50210a(), null), c7762a, false);
            if (z) {
                m55076vf(c10261w.m50215dt(), c10261w.mo50210a(), c7762a);
            }
            C10710vf.m52546vf("Splash_FullLink", "cacheRealTimeAdWhenTimeout end");
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m55074vf(int i) {
        int iM31779z = C7462i.m31753vf().m31779z();
        return i == 2 ? (iM31779z & 2) == 2 : (i == 3 || i == 1) && (iM31779z & 32) == 32;
    }

    /* JADX INFO: renamed from: vf */
    public void m55077vf(final C7762a c7762a, C7101oi c7101oi) {
        if (this.f51441t.get()) {
            C10710vf.m52546vf("lqmt", "已经存储了一个实时广告");
            return;
        }
        if (this.f51439dt.getAndSet(true)) {
            C10710vf.m52546vf("lqmt", "已在预加载开屏广告....不再发出");
            return;
        }
        if (C9390c.m44357a().m52265fo(c7762a.mo28810dt()) && c7101oi != null) {
            c7101oi.f29439mj = 2;
        }
        C9390c.m44358vf().mo44458vf(c7762a, c7101oi, 4, new InterfaceC9408p.a() { // from class: com.byazt.zx.vf.1
            @Override // com.byazt.p575oy.InterfaceC9408p.a
            /* JADX INFO: renamed from: vf */
            public void mo38803vf(int i, String str, C7058a c7058a) {
                AbstractC11218vf.this.f51439dt.set(false);
                c7058a.m27567vf(i);
                C7058a.m27551vf(c7058a);
            }

            @Override // com.byazt.p575oy.InterfaceC9408p.a
            /* JADX INFO: renamed from: vf */
            public void mo38804vf(C7118vf c7118vf, C7058a c7058a) {
                if (C7232y.m29831a(c7118vf)) {
                    C7088k c7088k = c7118vf.m28914a().get(0);
                    if (c7088k.m28231hb()) {
                        AtomicBoolean atomicBoolean = AbstractC11218vf.this.f51441t;
                        if ((atomicBoolean == null || !atomicBoolean.get()) && C11079i.m54044vf(c7088k)) {
                            AbstractC11218vf.this.mo55055vf(new C7092ls(c7118vf, c7088k, null), c7762a, false);
                            AbstractC11218vf.this.m55076vf(c7118vf, c7088k, c7762a);
                            return;
                        }
                        return;
                    }
                    c7058a.m27567vf(-4);
                    C7058a.m27551vf(c7058a);
                    return;
                }
                AbstractC11218vf.this.f51439dt.set(false);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m55076vf(final C7118vf c7118vf, final C7088k c7088k, C7762a c7762a) {
        if (c7088k.m28346pv() == null || c7088k.m28346pv().size() <= 0) {
            return;
        }
        C7109r c7109r = c7088k.m28346pv().get(0);
        String strM28759vf = c7109r.m28759vf();
        int iM28752a = c7109r.m28752a();
        int iM28758t = c7109r.m28758t();
        this.f51442vf = System.currentTimeMillis();
        this.f51438a = SystemClock.elapsedRealtime();
        C7102or c7102orM47318t = C9530i.m45672vf().m45674t().m47318t();
        if (c7102orM47318t != null) {
            c7102orM47318t.m28693vf(false);
        }
        final boolean z = C7104ox.m28719lg(c7088k) != null;
        C11138qa.m54613vf(new C9519a(strM28759vf, c7109r.m28757mj()), iM28752a, iM28758t, new C11138qa.vf() { // from class: com.byazt.zx.vf.2
            @Override // com.byazt.p817zn.C11138qa.vf
            /* JADX INFO: renamed from: vf */
            public void mo40304vf(C7726a c7726a, InterfaceC10800qa interfaceC10800qa) {
                C7232y.m29836vf(c7118vf);
                if (!z) {
                    C8567dt.m39486vf(c7088k, "splash_ad", System.currentTimeMillis() - AbstractC11218vf.this.f51442vf);
                }
                AbstractC11218vf abstractC11218vf = AbstractC11218vf.this;
                abstractC11218vf.f51442vf = 0L;
                if (z) {
                    C7232y.m29835vf(abstractC11218vf.f51438a, false, true, c7088k, 0L, "preLoadImageSuccess");
                }
                AbstractC11218vf.this.f51439dt.set(false);
            }

            @Override // com.byazt.p817zn.C11138qa.vf
            /* JADX INFO: renamed from: vf */
            public void mo40303vf() {
                C7232y.m29836vf(c7118vf);
                if (z) {
                    C7232y.m29835vf(AbstractC11218vf.this.f51438a, false, false, c7088k, -7L, "preLoadImageFailed");
                }
                AbstractC11218vf.this.f51439dt.set(false);
            }
        }, C8076z.m36213i(), 4, null, false);
    }

    /* JADX INFO: renamed from: a */
    public void m55075a(C7762a c7762a, C7101oi c7101oi) {
        if (C9390c.m44357a().m52215a(C11136po.m54466a(c7762a)) && c7762a != null && TextUtils.isEmpty(c7762a.mo28821ot())) {
            C10710vf.m52546vf("lqmt", "preLoadSplashAd... ");
            C7101oi c7101oi2 = c7101oi == null ? new C7101oi() : c7101oi.m28629vf();
            c7101oi2.f29446y = System.currentTimeMillis();
            c7101oi2.f29439mj = 2;
            c7101oi2.f29433h = C9420y.m44864qa().m44939u();
            c7101oi2.f29426a = 2;
            m55077vf(c7762a, c7101oi2);
        }
    }
}
