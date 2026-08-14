package com.byazt.bhf;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.cxp.C7462i;
import com.byazt.etf.C7709t;
import com.byazt.gpz.AbstractC8040mj;
import com.byazt.gpz.C8037a;
import com.byazt.mgv.C8935i;
import com.byazt.mgv.C8937vf;
import com.byazt.mgv.C8938w;
import com.byazt.mgv.InterfaceC8933a;
import com.byazt.mgv.InterfaceC8934dt;
import com.byazt.mgv.InterfaceC8936t;
import com.byazt.nqo.C9198a;
import com.byazt.nrl.C9210a;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7092ls;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7102or;
import com.byazt.p364fe.C7762a;
import com.byazt.p383ga.C7952vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p445ir.C8398t;
import com.byazt.p445ir.C8400w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p575oy.AdSdkInitializerHolder;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9404mg;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.C10182i;
import com.byazt.p704uq.C10254a;
import com.byazt.p704uq.C10255dt;
import com.byazt.p704uq.C10256g;
import com.byazt.p704uq.C10257i;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10259t;
import com.byazt.p704uq.C10261w;
import com.byazt.p704uq.C10262y;
import com.byazt.p744wk.InterfaceC10459a;
import com.byazt.p763xd.C10666g;
import com.byazt.p814zk.C11079i;
import com.byazt.p817zn.C11136po;
import com.byazt.p826zx.AbstractC11218vf;
import com.byazt.p826zx.C11216i;
import com.byazt.qrv.C9660vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.ski.C9945vf;
import com.byazt.xft.C10710vf;
import com.byazt.zsh.C11190t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.bhf.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 80})
public class C7231w extends AbstractC8040mj implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: t */
    public static boolean f30205t = true;

    /* JADX INFO: renamed from: c */
    public C10261w f30208c;

    /* JADX INFO: renamed from: cp */
    public C10262y f30209cp;

    /* JADX INFO: renamed from: cz */
    public long f30210cz;

    /* JADX INFO: renamed from: e */
    public C10256g f30212e;

    /* JADX INFO: renamed from: fo */
    public final HandlerC8813gn f30215fo;

    /* JADX INFO: renamed from: g */
    public Context f30216g;

    /* JADX INFO: renamed from: h */
    public vf f30218h;

    /* JADX INFO: renamed from: i */
    public C7762a f30219i;

    /* JADX INFO: renamed from: jq */
    public long f30220jq;

    /* JADX INFO: renamed from: ju */
    public AbstractC11218vf f30221ju;

    /* JADX INFO: renamed from: l */
    public int f30223l;

    /* JADX INFO: renamed from: lg */
    public long f30224lg;

    /* JADX INFO: renamed from: mg */
    public C10255dt f30226mg;

    /* JADX INFO: renamed from: mj */
    public String f30227mj;

    /* JADX INFO: renamed from: oi */
    public C8935i f30230oi;

    /* JADX INFO: renamed from: ot */
    public C10261w f30231ot;

    /* JADX INFO: renamed from: p */
    public AbstractC9895a f30232p;

    /* JADX INFO: renamed from: pw */
    public C10256g f30234pw;

    /* JADX INFO: renamed from: qa */
    public long f30235qa;

    /* JADX INFO: renamed from: sh */
    public C10258mj f30238sh;

    /* JADX INFO: renamed from: td */
    public C7102or f30239td;

    /* JADX INFO: renamed from: tn */
    public long f30240tn;

    /* JADX INFO: renamed from: w */
    public C7101oi f30241w;

    /* JADX INFO: renamed from: ww */
    public C7102or f30242ww;

    /* JADX INFO: renamed from: yz */
    public C10255dt f30246yz;

    /* JADX INFO: renamed from: z */
    public int f30247z;

    /* JADX INFO: renamed from: dt */
    public int f30211dt = 2;

    /* JADX INFO: renamed from: y */
    public C9660vf f30244y = null;

    /* JADX INFO: renamed from: gn */
    public final AtomicBoolean f30217gn = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n */
    public final AtomicBoolean f30229n = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r */
    public final AtomicBoolean f30236r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s */
    public final AtomicBoolean f30237s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: xj */
    public final AtomicBoolean f30243xj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: fj */
    public final AtomicBoolean f30214fj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: po */
    public final AtomicInteger f30233po = new AtomicInteger(0);

    /* JADX INFO: renamed from: ab */
    public final AtomicBoolean f30206ab = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mp */
    public final AtomicBoolean f30228mp = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f30213f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m */
    public final AtomicBoolean f30225m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f30222k = new AtomicInteger(0);

    /* JADX INFO: renamed from: bp */
    public boolean f30207bp = false;

    /* JADX INFO: renamed from: yq */
    public final C7223a f30245yq = new C7223a();

    private C7231w(Context context) {
        if (context != null) {
            this.f30216g = context.getApplicationContext();
        } else {
            this.f30216g = C9390c.getContext();
        }
        this.f30215fo = new HandlerC8813gn(Looper.getMainLooper(), this);
        this.f30218h = new vf();
        C9420y.m44864qa().m44894fo(false);
        m29717ju();
    }

    /* JADX INFO: renamed from: vf */
    public static C7231w m29746vf(Context context) {
        return new C7231w(context);
    }

    /* JADX INFO: renamed from: a */
    private void m29684a(C7762a c7762a) {
        this.f34750a = UUID.randomUUID().toString();
        C9210a c9210a = (C9210a) C9742i.m46974vf(0);
        this.f34751vf = c9210a;
        c9210a.m43440a(this.f34750a, c7762a.m34116s());
        this.f34751vf.m46972vf(this.f34750a, new C7709t());
        if (C8400w.m38465vf().m38473vf(3)) {
            this.f34751vf.m46972vf(this.f34750a, new C8398t());
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29803vf(final C7762a c7762a, final C9660vf c9660vf, final int i) {
        if (c7762a != null && !TextUtils.isEmpty(c7762a.mo28821ot())) {
            this.f34751vf = (C9210a) C9742i.m46974vf(0);
        } else {
            m29684a(c7762a);
        }
        String string = UUID.randomUUID().toString();
        this.f30227mj = string;
        C9198a.m43286vf(c7762a, true, string);
        this.f34751vf.m46970vf(this.f34750a, new AbstractC9741dt.vf() { // from class: com.byazt.bhf.w.1
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                C7762a c7762a2;
                if (!(interfaceC9740a instanceof C8037a) || (c7762a2 = c7762a) == null) {
                    return;
                }
                C8037a c8037a = (C8037a) interfaceC9740a;
                c8037a.f34744vf = c7762a2;
                c8037a.f43825y = c7762a2.mo28810dt();
                c8037a.f43823mj = 3;
            }
        });
        m35984vf();
        if (!C10666g.m52113vf()) {
            C11190t c11190t = new C11190t(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            m35985vf((String) null, false, c11190t);
            c9660vf.mo39210vf(c11190t);
            return;
        }
        int iM52426y = C9390c.m44357a().m52426y(C11136po.m54466a(c7762a));
        AbstractRunnableC10183mj abstractRunnableC10183mj = new AbstractRunnableC10183mj("loadSplashAd b") { // from class: com.byazt.bhf.w.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C9420y.m44864qa().m44916mj(1);
                    C7231w.this.f30244y = c9660vf;
                    C7231w.this.m29766vf(c7762a, i);
                } catch (Throwable th) {
                    C11190t c11190t2 = new C11190t(4000, " msg = " + th.getMessage());
                    C7231w.this.m35985vf((String) null, false, c11190t2);
                    c9660vf.mo39210vf(c11190t2);
                    C8826qa.m41128t("SplashLoadManager", "splash component maybe not exist, pls check1", th);
                }
            }
        };
        if (!C9400jq.f41844vf) {
            C8826qa.m41125dt("SplashLoadManager", C9404mg.NOT_INIT_TIPS_MSG);
            C11190t c11190t2 = new C11190t(10000, C9404mg.NOT_INIT_TIPS_MSG);
            m35985vf((String) null, false, c11190t2);
            c9660vf.mo39210vf(c11190t2);
            return;
        }
        if (AdSdkInitializerHolder.isSdkInitSuccess() && (iM52426y == 4 || m29790vf(c7762a))) {
            abstractRunnableC10183mj.run();
        } else if (C9404mg.canMultiThreadLoad()) {
            C10182i.m49722dt(abstractRunnableC10183mj);
        } else {
            C10181g.f45999a.m49697l().execute(abstractRunnableC10183mj);
        }
        C9945vf.m48007vf().m48015vf(3, c7762a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29766vf(C7762a c7762a, int i) {
        if (c7762a == null) {
            return;
        }
        C10710vf.m52546vf("Splash_FullLink", "加载开屏广告--begin ");
        this.f30224lg = System.currentTimeMillis();
        C7101oi c7101oiM29735t = m29735t(c7762a);
        this.f30241w = c7101oiM29735t;
        c7101oiM29735t.f29443tn = this.f30227mj;
        this.f30219i = c7762a;
        this.f30247z = C11136po.m54466a(c7762a);
        this.f30221ju = AbstractC11218vf.m55073vf();
        int iM29589vf = this.f30245yq.m29589vf(this.f30219i, this.f30247z);
        this.f30211dt = iM29589vf;
        C10710vf.m52546vf("Splash_FullLink", "当前rit位 " + this.f30247z);
        int iM52412w = C9390c.m44357a().m52412w(c7762a.mo28810dt());
        m29781vf(c7762a.mo28810dt(), iM52412w, i);
        C7101oi c7101oi = this.f30241w;
        long j = i;
        c7101oi.f29431fo = j;
        c7101oi.f29447z = iM52412w;
        c7101oi.f29437l = this.f30223l;
        C7228mj.m29668vf(c7762a, j);
        m29696dt();
        m35983a();
        m29767vf(c7762a, this.f30241w, iM29589vf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29767vf(C7762a c7762a, C7101oi c7101oi, int i) {
        C7228mj.m29660vf(this.f30242ww, this.f30239td, c7101oi, this.f30211dt, i);
        m29768vf(c7762a, c7101oi, this.f30218h);
    }

    /* JADX INFO: renamed from: vf */
    private void m29768vf(final C7762a c7762a, C7101oi c7101oi, final vf vfVar) {
        if (vfVar == null) {
            return;
        }
        C11216i c11216i = new C11216i();
        c11216i.f51420vf = this.f30245yq.f30139a;
        C8935i c8935i = new C8935i(new C10257i(c7762a, c7101oi, c11216i), new InterfaceC8933a<C10261w, C10258mj>() { // from class: com.byazt.bhf.w.10
            @Override // com.byazt.mgv.InterfaceC8933a
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public void mo29804a(C10261w c10261w) {
                C7762a c7762a2;
                if (TextUtils.isEmpty(C7231w.this.f34750a) && (c7762a2 = c7762a) != null && !TextUtils.isEmpty(c7762a2.mo28821ot()) && c10261w != null && c10261w.mo50210a() != null && C7231w.this.f34751vf != null) {
                    C7231w c7231w = C7231w.this;
                    c7231w.f34750a = c7231w.f34751vf.m46968a(c10261w.mo50210a().mo28151cp());
                }
                if (c10261w == null || c10261w.mo50210a() == null) {
                    vfVar.m29828vf(new C10258mj(1, "no ad model", false));
                    return;
                }
                C7088k c7088kMo50210a = c10261w.mo50210a();
                if (c10261w.m50219i()) {
                    C7231w.this.f30222k.set(1);
                    C7231w.this.f30231ot = c10261w;
                    if (!C7231w.this.m29709h()) {
                        C7231w.this.f30207bp = true;
                    }
                } else {
                    C7231w.this.f30208c = c10261w;
                    C7231w.this.f30207bp = false;
                }
                if (C7231w.this.f30217gn.get() || C7231w.this.f30218h.m29825t() || C7231w.this.f30233po.get() > 0) {
                    C7231w.this.m29775vf(c10261w, c10261w.m50219i(), true);
                    return;
                }
                C7231w.this.m29771vf(c10261w);
                if (C7231w.this.m29689a(c7088kMo50210a, c10261w.m50219i())) {
                    C10710vf.m52546vf("Splash_FullLink", "开始并发加载素材 ");
                    C7231w.this.m29686a(c10261w, vfVar);
                } else {
                    C10710vf.m52546vf("Splash_FullLink", "开始串行加载素材 getReqId " + c10261w.mo50210a().mo28151cp());
                    C7231w.this.m29772vf(c10261w, vfVar);
                }
            }

            @Override // com.byazt.mgv.InterfaceC8933a
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo29806vf(C10258mj c10258mj) {
                if (C7231w.this.f30211dt == 1 && C7231w.this.f30245yq.f30142t == 2) {
                    C7231w.this.f30211dt = 2;
                    C7231w c7231w = C7231w.this;
                    c7231w.m29767vf(c7762a, c7231w.f30241w, C7231w.this.f30211dt);
                    return;
                }
                boolean zM50202y = c10258mj.m50202y();
                if (zM50202y) {
                    C7231w.this.f30222k.set(-1);
                }
                if (!C7231w.this.m29699dt(zM50202y)) {
                    C7231w.this.f30238sh = c10258mj;
                    if (C7231w.this.m29709h()) {
                        if (C7231w.this.f30222k.get() != -1) {
                            if (C7231w.this.f30222k.get() == 1) {
                                C7231w.this.m29724mj();
                            }
                        } else {
                            vfVar.m29828vf(c10258mj);
                        }
                        C7231w.this.f30225m.set(true);
                        return;
                    }
                    vfVar.m29828vf(c10258mj);
                    return;
                }
                if (C7231w.this.f30225m.get()) {
                    vfVar.m29828vf(C7231w.this.f30238sh);
                }
            }
        }, this.f30221ju, this.f30245yq);
        this.f30230oi = c8935i;
        c8935i.m41770vf(this.f30211dt);
    }

    /* JADX INFO: renamed from: dt */
    private void m29696dt() {
        this.f30217gn.set(false);
        this.f30229n.set(false);
        this.f30236r.set(false);
        this.f30237s.set(false);
        this.f30206ab.set(false);
        this.f30228mp.set(false);
        this.f30243xj.set(false);
        this.f30214fj.set(false);
        this.f30213f.set(false);
        this.f30225m.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m29710i() {
        int i;
        if (AbstractC11218vf.m55074vf(this.f30211dt) && ((i = this.f30211dt) == 1 || i == 3)) {
            return;
        }
        m29792w();
    }

    /* JADX INFO: renamed from: w */
    private void m29792w() {
        AbstractC11218vf abstractC11218vf = this.f30221ju;
        if (abstractC11218vf != null) {
            abstractC11218vf.m55075a(this.f30219i, this.f30241w);
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what == 2) {
            vf vfVar = this.f30218h;
            if (vfVar != null) {
                vfVar.m29826vf();
            }
            HandlerC8813gn handlerC8813gn = this.f30215fo;
            if (handlerC8813gn != null) {
                handlerC8813gn.removeMessages(2);
            }
        }
        if (message.what == 4) {
            m29798y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public void m29724mj() {
        int iOptInt;
        C10261w c10261w = this.f30231ot;
        if (c10261w != null && c10261w.mo50210a() != null && this.f30231ot.mo50210a().m28164df() != null && (iOptInt = this.f30231ot.mo50210a().m28164df().optInt("real_drop_cache_type", 0)) == 1) {
            C10710vf.m52546vf("SplashLoadManager", "loadCacheWhenRealAdDrop - 缓存兜底返回配置 realDropCacheType： " + iOptInt);
            m29798y();
            return;
        }
        if (this.f30245yq.m29590vf()) {
            C10710vf.m52546vf("SplashLoadManager", "loadCacheWhenRealAdDrop - 计分模式下允许兜底缓存： ");
            m29798y();
        } else {
            vf vfVar = this.f30218h;
            if (vfVar != null) {
                vfVar.m29828vf(this.f30238sh);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private void m29798y() {
        HandlerC8813gn handlerC8813gn = this.f30215fo;
        if (handlerC8813gn != null) {
            handlerC8813gn.removeMessages(4);
        }
        vf vfVar = this.f30218h;
        if (vfVar != null) {
            vfVar.m29822a();
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m29786vf(C7088k c7088k, boolean z) {
        return (c7088k == null || z || c7088k.m28272kd() != 3) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m29785vf(C7088k c7088k) {
        return c7088k != null && c7088k.m28272kd() == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C7088k m29677a(boolean z) {
        if (z) {
            C10261w c10261w = this.f30231ot;
            if (c10261w == null) {
                return null;
            }
            return c10261w.mo50210a();
        }
        C10261w c10261w2 = this.f30208c;
        if (c10261w2 == null) {
            return null;
        }
        return c10261w2.mo50210a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m29705g() {
        C10710vf.m52546vf("Splash_FullLink", "startCallBackWhenBufferTimeout ");
        this.f30218h.m29829vf(this.f30209cp);
        this.f30228mp.set(true);
        if (!this.f30237s.get() || this.f30206ab.get()) {
            return;
        }
        this.f30206ab.set(true);
        C10710vf.m52546vf("Splash_FullLink", "素材加载和渲染并发 buffer_time超时 缓存素材加载成功，渲染成功开始给 onRenderSplashSuccess回调");
        this.f30218h.m29827vf(this.f30234pw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fo */
    public void m29703fo() {
        if (this.f30218h == null) {
            return;
        }
        if (m29689a(m29677a(true), true)) {
            AtomicBoolean atomicBoolean = this.f30229n;
            if (atomicBoolean == null || !atomicBoolean.get()) {
                return;
            }
            m29802z();
            C10710vf.m52546vf("Splash_FullLink", "buffer_time超时-并发 缓存素材加载成功，开始给加载成功回调");
            C10262y c10262y = this.f30209cp;
            if (c10262y != null) {
                c10262y.m50242vf(this.f30232p);
            }
            C7227i.m29643a(new Runnable() { // from class: com.byazt.bhf.w.11
                @Override // java.lang.Runnable
                public void run() {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.bhf.w.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C7228mj.m29648dt(C7231w.this.f30239td, jCurrentTimeMillis);
                            C7231w.this.m29705g();
                        }
                    });
                }
            });
            return;
        }
        AtomicBoolean atomicBoolean2 = this.f30229n;
        if (atomicBoolean2 == null || !atomicBoolean2.get()) {
            return;
        }
        C10710vf.m52546vf("Splash_FullLink", "buffer_time超时-串行 缓存素材加载成功，开始给加载成功回调以及开始渲染");
        m29802z();
        C8937vf c8937vfM29678a = m29678a(this.f30231ot, this.f30209cp, this.f30218h);
        C10262y c10262y2 = this.f30209cp;
        if (c10262y2 != null) {
            c10262y2.m50242vf(c8937vfM29678a.m41779vf());
        }
        C7227i.m29643a(new Runnable() { // from class: com.byazt.bhf.w.12
            @Override // java.lang.Runnable
            public void run() {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.bhf.w.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C7228mj.m29648dt(C7231w.this.f30239td, jCurrentTimeMillis);
                        C7231w.this.f30218h.m29829vf(C7231w.this.f30209cp);
                    }
                });
            }
        });
        m29773vf(this.f30231ot, c8937vfM29678a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m29802z() {
        HandlerC8813gn handlerC8813gn = this.f30215fo;
        if (handlerC8813gn != null) {
            handlerC8813gn.removeMessages(4);
        }
        HandlerC8813gn handlerC8813gn2 = this.f30215fo;
        if (handlerC8813gn2 != null) {
            handlerC8813gn2.removeMessages(2);
        }
    }

    /* JADX INFO: renamed from: com.byazt.bhf.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 480})
    public class vf {

        /* JADX INFO: renamed from: a */
        public final AtomicBoolean f30312a = new AtomicBoolean(false);

        public vf() {
        }

        /* JADX INFO: renamed from: dt */
        private void m29817dt(final C10258mj c10258mj) {
            if (c10258mj == null) {
                return;
            }
            C8075y.m36205vf(new Runnable() { // from class: com.byazt.bhf.w.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C7231w.this.f30244y != null) {
                        C7231w.this.f30244y.mo39209vf(c10258mj.m50192g(), new C11190t(c10258mj.m50190dt(), c10258mj.m50193i()));
                        C10710vf.m52546vf("Splash_FullLink", "onSplashRenderFail回调 true " + c10258mj.m50190dt());
                    }
                }
            });
            C7231w.this.m29710i();
        }

        /* JADX INFO: renamed from: vf */
        public void m29828vf(final C10258mj c10258mj) {
            if (c10258mj == null) {
                return;
            }
            C7231w.this.m29802z();
            if (!this.f30312a.get() && C7231w.this.f30233po.get() <= 0) {
                this.f30312a.set(true);
                C7231w.this.m35986vf(false);
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.bhf.w.vf.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C7231w.this.f30244y != null) {
                            if (c10258mj.m50190dt() == 22) {
                                c10258mj.m50188a(1);
                            }
                            C11190t c11190t = new C11190t(c10258mj.m50190dt(), c10258mj.m50193i());
                            C7231w.this.m35985vf((String) null, false, c11190t);
                            C7231w.this.f30244y.mo39210vf(c11190t);
                            C10710vf.m52546vf("Splash_FullLink", "onSplashLoadFail 回调");
                        }
                    }
                });
                m29821vf(false, true, (Object) null);
                C7231w.this.m29710i();
                C10710vf.m52546vf("Splash_FullLink", "onLoadSplashAdFail回调 广告获取失败");
                C7228mj.m29670vf(c10258mj.m50202y(), C7231w.this.m29677a(c10258mj.m50202y()), C7231w.this.f30219i, c10258mj);
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m29829vf(C10262y c10262y) {
            if (this.f30312a.get()) {
                return;
            }
            if (C7231w.this.f30233po.get() == 0) {
                C7231w.this.m35986vf(true);
            }
            if (c10262y != null) {
                C7102or c7102or = c10262y.m50249z() ? C7231w.this.f30239td : C7231w.this.f30242ww;
                if (c7102or != null) {
                    c7102or.m28695w(c10262y.mo50211vf());
                    c7102or.m28660jq(c10262y.m50232h());
                    c7102or.m28673ot(System.currentTimeMillis() - c7102or.m28648e());
                }
                m29819vf(C7231w.this.f30244y, c7102or, c10262y.mo50210a(), c10262y.m50237l(), c10262y.m50249z(), c10262y.m50238lg());
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m29819vf(C9660vf c9660vf, C7102or c7102or, C7088k c7088k, AbstractC9895a abstractC9895a, boolean z, boolean z2) {
            if (c9660vf == null || c7102or == null || C7231w.this.f30233po.get() > 0) {
                return;
            }
            if (C7231w.this.m29785vf(c7088k)) {
                C7231w c7231w = C7231w.this;
                C7228mj.m29657vf(z ? c7231w.f30239td : c7231w.f30242ww, 2);
                C7231w.this.m29802z();
            }
            C7231w.this.f30213f.set(z);
            C7231w.this.f30233po.set(1);
            long jCurrentTimeMillis = System.currentTimeMillis();
            m29820vf(abstractC9895a, 1);
            C7231w.this.m35985vf(abstractC9895a.getLifecycleId(), true, (C11190t) null);
            c9660vf.mo39208vf(abstractC9895a);
            if (!TextUtils.isEmpty(C7231w.this.f30227mj) && c7088k != null) {
                c7088k.m28475vf(C7231w.this.f30227mj);
                C9198a.m43283vf(c7088k, "splash_ad");
            }
            C7231w.this.f30233po.set(2);
            C10710vf.m52546vf("Splash_FullLink", "onSplashLoadSuccess() 媒体处理完成");
            m29821vf(z, false, (Object) abstractC9895a);
            c7102or.m28644cz(System.currentTimeMillis() - jCurrentTimeMillis);
            if (z2) {
                C7228mj.m29652vf(C7231w.this.f30216g, c7102or, c7088k, z, jCurrentTimeMillis);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m29823a(final C10258mj c10258mj) {
            if (c10258mj == null) {
                return;
            }
            C7231w.this.m29802z();
            if (this.f30312a.get()) {
                return;
            }
            this.f30312a.set(true);
            C7231w.this.m35986vf(false);
            C8075y.m36205vf(new Runnable() { // from class: com.byazt.bhf.w.vf.3
                @Override // java.lang.Runnable
                public void run() {
                    if (C7231w.this.f30244y != null) {
                        if (C7231w.this.f30233po.get() > 0) {
                            C7231w.this.f30244y.mo39209vf(null, new C11190t(1, "load splash material fail"));
                            return;
                        }
                        C11190t c11190t = new C11190t(c10258mj.m50190dt(), c10258mj.m50193i());
                        C7231w.this.m35985vf((String) null, false, c11190t);
                        C7231w.this.f30244y.mo39210vf(c11190t);
                    }
                }
            });
            C7231w.this.m29710i();
            C10710vf.m52541dt("Splash_FullLink", "onSplashLoadFail 素材加载加载失败 code: " + c10258mj.m50190dt());
            C7228mj.m29670vf(c10258mj.m50202y(), C7231w.this.m29677a(c10258mj.m50202y()), C7231w.this.f30219i, c10258mj);
        }

        /* JADX INFO: renamed from: vf */
        public void m29827vf(final C10256g c10256g) {
            C7231w.this.m29802z();
            if (this.f30312a.get()) {
                return;
            }
            this.f30312a.set(true);
            boolean z = c10256g != null && c10256g.m50181t();
            C7231w.this.m29770vf(c10256g);
            C7231w c7231w = C7231w.this;
            c7231w.m29783vf(z, z ? c7231w.f30239td : c7231w.f30242ww);
            C8075y.m36205vf(new Runnable() { // from class: com.byazt.bhf.w.vf.4
                @Override // java.lang.Runnable
                public void run() {
                    C10256g c10256g2;
                    if (C7231w.this.f30244y == null || (c10256g2 = c10256g) == null) {
                        return;
                    }
                    vf.this.m29820vf(c10256g2.m50182vf(), 2);
                    C7231w.this.f30244y.mo39207a(c10256g.m50182vf());
                }
            });
        }

        /* JADX INFO: renamed from: t */
        public void m29824t(C10258mj c10258mj) {
            C7231w.this.m29802z();
            if (this.f30312a.get()) {
                return;
            }
            this.f30312a.set(true);
            C7228mj.m29670vf(c10258mj.m50202y(), C7231w.this.m29677a(c10258mj.m50202y()), C7231w.this.f30219i, c10258mj);
            m29817dt(c10258mj);
            C8826qa.m41125dt("SplashLoadManager", "渲染失败 code " + c10258mj.m50190dt() + " msg " + c10258mj.m50193i());
        }

        /* JADX INFO: renamed from: vf */
        public void m29826vf() {
            C10710vf.m52546vf("Splash_FullLink", "onTimeOut start");
            C7231w.this.f30217gn.set(true);
            if (this.f30312a.get()) {
                return;
            }
            this.f30312a.set(true);
            if (C7231w.this.f30233po.get() == 0) {
                C7231w.this.m35986vf(false);
            }
            if (C7231w.this.f30230oi != null) {
                C7231w.this.f30230oi.m41769vf();
            }
            C10710vf.m52546vf("Splash_FullLink", "开屏超时");
            if (C7231w.this.f30244y != null) {
                if (C7231w.this.f30233po.get() > 0) {
                    C7231w.this.f30244y.mo39209vf(null, new C11190t(3, "load success but render fail"));
                } else {
                    C11190t c11190t = new C11190t(23, "load splash time out");
                    C7231w.this.m35985vf((String) null, false, c11190t);
                    C7231w.this.f30244y.mo39210vf(c11190t);
                }
                C7231w.this.m29710i();
            }
            boolean z = C7231w.this.f30207bp;
            C7231w c7231w = C7231w.this;
            C7228mj.m29670vf(z, c7231w.m29677a(c7231w.f30207bp), C7231w.this.f30219i, new C10258mj(23, "load splash time out", C7231w.this.f30207bp));
            boolean z2 = C7231w.this.f30207bp;
            C7231w c7231w2 = C7231w.this;
            C7228mj.m29669vf(z2, c7231w2.m29677a(c7231w2.f30207bp), C7231w.this.f30219i);
        }

        /* JADX INFO: renamed from: a */
        public void m29822a() {
            if (this.f30312a.get()) {
                return;
            }
            C10710vf.m52546vf("Splash_FullLink", "触发 buffer_time超时 开始给加载成功回调以及开始渲染");
            C7231w.this.m29703fo();
        }

        /* JADX INFO: renamed from: t */
        public boolean m29825t() {
            return this.f30312a.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m29820vf(AbstractC9895a abstractC9895a, int i) {
            if (abstractC9895a instanceof C7952vf) {
                ((C7952vf) abstractC9895a).syncCallbackStatus(i);
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m29821vf(boolean z, boolean z2, Object obj) {
            C7088k c7088kM29677a = C7231w.this.m29677a(true);
            if (C7231w.this.f30221ju == null || c7088kM29677a == null) {
                return;
            }
            String strMo28151cp = c7088kM29677a.mo28151cp();
            C7231w.this.f30221ju.mo55059vf(C7231w.this.f30219i.mo28810dt(), strMo28151cp, z, z2, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29783vf(final boolean z, final C7102or c7102or) {
        C8075y.m36204vf(new AbstractRunnableC10183mj("preloadSplash") { // from class: com.byazt.bhf.w.13
            @Override // java.lang.Runnable
            public void run() {
                if (C7231w.this.m29742t(z)) {
                    C7231w.this.m29718l();
                } else {
                    C7231w.this.m29710i();
                }
                C7102or c7102or2 = c7102or;
                boolean z2 = false;
                boolean z3 = c7102or2 != null && c7102or2.m28698xj();
                C7102or c7102or3 = c7102or;
                if (c7102or3 != null && c7102or3.m28678r()) {
                    z2 = true;
                }
                boolean z4 = z;
                C7228mj.m29671vf(z4, C7231w.this.m29677a(z4), C7231w.this.f30219i, z3, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m29718l() {
        if (C8935i.m41767vf(this.f30219i, this.f30241w)) {
            return;
        }
        this.f30221ju.mo55055vf(new C7092ls(this.f30208c.m50215dt(), this.f30208c.mo50210a(), null), this.f30219i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public boolean m29742t(boolean z) {
        C10261w c10261w;
        return (z || this.f30221ju == null || (c10261w = this.f30208c) == null || c10261w.m50215dt() == null || this.f30208c.mo50210a() == null || !C11079i.m54044vf(this.f30208c.mo50210a())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29771vf(C10261w c10261w) {
        boolean zM50219i = c10261w.m50219i();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.f30224lg;
        if (zM50219i) {
            C7228mj.m29656vf(this.f30239td);
            this.f30226mg.m50175vf(C7084if.m28061vf(m29677a(zM50219i)));
            this.f30226mg.m50161a(C7084if.m28049a(m29677a(zM50219i)));
            this.f30226mg.m50176vf(j);
            this.f30210cz = jCurrentTimeMillis;
            C10710vf.m52546vf("Splash_FullLink", "缓存加载物料--end 耗时S1： " + j);
            return;
        }
        C7228mj.m29656vf(this.f30242ww);
        this.f30246yz.m50175vf(C7084if.m28061vf(m29677a(zM50219i)));
        this.f30246yz.m50161a(C7084if.m28049a(m29677a(zM50219i)));
        this.f30246yz.m50176vf(j);
        this.f30235qa = jCurrentTimeMillis;
        C7228mj.m29662vf(this.f30242ww, c10261w);
        C9530i.m45672vf().m45674t().m47319vf(this.f30242ww);
        C10710vf.m52546vf("Splash_FullLink", "实时加载物料--end 耗时S1： " + j);
    }

    /* JADX INFO: renamed from: vf */
    private void m29777vf(final C10262y c10262y, C10261w c10261w, final vf vfVar) {
        if (c10262y != null && this.f30233po.get() <= 0) {
            final boolean zM50249z = c10262y.m50249z();
            C8937vf c8937vfM29678a = m29678a(c10261w, c10262y, vfVar);
            c10262y.m50242vf(c8937vfM29678a.m41779vf());
            if (!m29699dt(c10262y.m50249z())) {
                C10710vf.m52546vf("Splash_FullLink", "不需要等待实时广告 isCacheAd " + zM50249z);
                if (m29741t()) {
                    C7227i.m29643a(new Runnable() { // from class: com.byazt.bhf.w.14
                        @Override // java.lang.Runnable
                        public void run() {
                            vf vfVar2 = vfVar;
                            if (vfVar2 != null) {
                                vfVar2.m29829vf(c10262y);
                            }
                        }
                    });
                    m29773vf(c10261w, c8937vfM29678a);
                    return;
                } else {
                    C7227i.m29643a(new Runnable() { // from class: com.byazt.bhf.w.15
                        @Override // java.lang.Runnable
                        public void run() {
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            C8075y.m36205vf(new Runnable() { // from class: com.byazt.bhf.w.15.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                                    boolean z = zM50249z;
                                    C7231w c7231w = C7231w.this;
                                    C7228mj.m29648dt(z ? c7231w.f30239td : c7231w.f30242ww, jCurrentTimeMillis);
                                    AnonymousClass15 anonymousClass152 = AnonymousClass15.this;
                                    vfVar.m29829vf(c10262y);
                                }
                            });
                        }
                    });
                    m29773vf(c10261w, c8937vfM29678a);
                    return;
                }
            }
            C10710vf.m52546vf("Splash_FullLink", "缓存素材加载成功，等待实时广告 isCacheAd " + zM50249z);
            this.f30209cp = c10262y;
            this.f30232p = c8937vfM29678a.m41779vf();
            this.f30229n.set(true);
            if (this.f30225m.get()) {
                m29724mj();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29772vf(final C10261w c10261w, final vf vfVar) {
        if (c10261w == null || vfVar == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        C7228mj.m29649t(c10261w.m50219i() ? this.f30239td : this.f30242ww, System.currentTimeMillis());
        C10254a c10254a = new C10254a(c10261w.mo50210a(), c10261w.m50219i());
        c10254a.m50155vf(c10261w.m50215dt());
        c10254a.m50156vf(c10261w.m50219i());
        c10254a.mo50212vf(c10261w.mo50211vf());
        c10254a.mo50197vf(c10261w.mo50195t());
        new C8938w(c10254a, new InterfaceC8936t<C10262y, C10258mj>() { // from class: com.byazt.bhf.w.16

            /* JADX INFO: renamed from: i */
            public C10262y f30273i;

            @Override // com.byazt.mgv.InterfaceC8936t
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public void mo29808t(C10262y c10262y) {
                this.f30273i = c10262y;
                C7231w.this.m29780vf(c10262y, c10261w, vfVar, (AbstractC9895a) null, true);
            }

            @Override // com.byazt.mgv.InterfaceC8936t
            /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo29807a(C10262y c10262y) {
                C10262y c10262y2 = this.f30273i;
                if (c10262y2 != null) {
                    c10262y2.m50234i(true);
                }
                C7231w.this.m29779vf(c10262y, c10261w, vfVar, (AbstractC9895a) null, jElapsedRealtime, true);
            }

            @Override // com.byazt.mgv.InterfaceC8936t
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo29810vf(C10258mj c10258mj) {
                C7231w.this.m29774vf(c10261w, c10258mj, vfVar, jElapsedRealtime);
            }
        }).m41784a();
        m29782vf(c10261w.m50219i(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public boolean m29699dt(boolean z) {
        return z && m29709h();
    }

    /* JADX INFO: renamed from: vf */
    private void m29769vf(final C8937vf c8937vf, final boolean z, final int i) {
        m29713i(z);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.bhf.w.2
            @Override // java.lang.Runnable
            public void run() {
                C7228mj.m29648dt(z ? C7231w.this.f30239td : C7231w.this.f30242ww, jCurrentTimeMillis);
                if (c8937vf == null) {
                    return;
                }
                System.currentTimeMillis();
                c8937vf.m41780vf(i);
                c8937vf.m41778a();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m29776vf(C10262y c10262y, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM50249z = c10262y.m50249z();
        if (zM50249z) {
            C7228mj.m29663vf(this.f30239td, c10262y);
            C7228mj.m29665vf(this.f30239td, c10262y, j, m29677a(zM50249z));
            C7228mj.m29653vf(m29677a(zM50249z), this.f30239td, c10262y);
            m29784vf(zM50249z, c10262y, jCurrentTimeMillis - this.f30210cz);
            C10262y c10262y2 = this.f30209cp;
            if (c10262y2 != null) {
                c10262y2.m50234i(true);
            }
        } else {
            C7228mj.m29663vf(this.f30242ww, c10262y);
            C7228mj.m29665vf(this.f30242ww, c10262y, j, m29677a(zM50249z));
            C7228mj.m29653vf(m29677a(zM50249z), this.f30242ww, c10262y);
            m29784vf(zM50249z, c10262y, jCurrentTimeMillis - this.f30235qa);
        }
        m29687a(c10262y, jCurrentTimeMillis);
        if (this.f30233po.get() <= 0 || this.f30217gn.get()) {
            return;
        }
        if (this.f30213f.get()) {
            if (zM50249z) {
                C7228mj.m29652vf(this.f30216g, this.f30239td, c10262y.mo50210a(), true, jCurrentTimeMillis);
            }
        } else {
            if (zM50249z) {
                return;
            }
            C7228mj.m29652vf(this.f30216g, this.f30242ww, c10262y.mo50210a(), false, jCurrentTimeMillis);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m29687a(C10262y c10262y, long j) {
        if (c10262y.m50249z()) {
            if (this.f30214fj.get()) {
                return;
            }
            this.f30226mg.m50162a(j - this.f30210cz);
            this.f30239td.m28683t(c10262y.m50247w());
            this.f30239td.m28639a(c10262y.m50235i());
            return;
        }
        if (this.f30243xj.get()) {
            return;
        }
        this.f30246yz.m50162a(j - this.f30235qa);
        this.f30242ww.m28683t(c10262y.m50247w());
        this.f30242ww.m28639a(c10262y.m50235i());
    }

    /* JADX INFO: renamed from: vf */
    private void m29784vf(boolean z, C10262y c10262y, long j) {
        String str = z ? "缓存广告" : "实时广告";
        if (c10262y.m50235i()) {
            if (c10262y.m50230fo()) {
                C10710vf.m52546vf("Splash_FullLink", str + "： 加载缓存视频素材--end, 耗时S2： " + j);
                return;
            }
            C10710vf.m52546vf("Splash_FullLink", str + "： 加载网络视频素材--end, 耗时S2： " + j);
            return;
        }
        if (c10262y.m50247w()) {
            C10710vf.m52546vf("Splash_FullLink", str + "： 加载缓存图片素材--end, 耗时S2： " + j);
            return;
        }
        C10710vf.m52546vf("Splash_FullLink", str + "： 加载网络图片素材--end, 耗时S2：" + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m29686a(C10261w c10261w, vf vfVar) {
        if (c10261w == null || vfVar == null) {
            return;
        }
        C7088k c7088kMo50210a = c10261w.mo50210a();
        boolean zM50219i = c10261w.m50219i();
        C8937vf c8937vfM29747vf = m29747vf(c10261w, new C10262y(c7088kMo50210a, zM50219i), vfVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C10254a c10254a = new C10254a(c7088kMo50210a, zM50219i);
        c10254a.m50156vf(zM50219i);
        c10254a.m50155vf(c10261w.m50215dt());
        c10254a.mo50212vf(c10261w.mo50211vf());
        c10254a.mo50197vf(c10261w.mo50195t());
        C8938w c8938wM29748vf = m29748vf(c10261w, vfVar, c8937vfM29747vf.m41779vf(), c10254a, jElapsedRealtime);
        c8937vfM29747vf.m41781vf(c8938wM29748vf);
        C7228mj.m29649t(zM50219i ? this.f30239td : this.f30242ww, System.currentTimeMillis());
        c8938wM29748vf.m41784a();
        m29782vf(zM50219i, 1);
        m29773vf(c10261w, c8937vfM29747vf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29778vf(final C10262y c10262y, C10261w c10261w, final vf vfVar, AbstractC9895a abstractC9895a) {
        if (c10262y != null && this.f30233po.get() <= 0) {
            final boolean zM50249z = c10262y.m50249z();
            if (!m29699dt(zM50249z)) {
                C10710vf.m52546vf("Splash_FullLink", "实时素材加载成功，不需要等待实时广告, 此时渲染结果: " + this.f30236r.get());
                c10262y.m50242vf(abstractC9895a);
                if (m29741t()) {
                    vfVar.m29829vf(c10262y);
                    if (this.f30236r.get()) {
                        vfVar.m29827vf(this.f30212e);
                        return;
                    }
                    return;
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.bhf.w.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C7228mj.m29648dt(zM50249z ? C7231w.this.f30239td : C7231w.this.f30242ww, jCurrentTimeMillis);
                        vfVar.m29829vf(c10262y);
                        if (C7231w.this.f30236r.get()) {
                            vfVar.m29827vf(C7231w.this.f30212e);
                        }
                    }
                });
                return;
            }
            C10710vf.m52546vf("Splash_FullLink", "缓存广告: 素材加载成功，需要等待实时广告");
            this.f30209cp = c10262y;
            this.f30232p = abstractC9895a;
            this.f30229n.set(true);
            if (this.f30225m.get()) {
                m29724mj();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private C8938w m29748vf(final C10261w c10261w, final vf vfVar, final AbstractC9895a abstractC9895a, C10254a c10254a, final long j) {
        return new C8938w(c10254a, new InterfaceC8936t<C10262y, C10258mj>() { // from class: com.byazt.bhf.w.4

            /* JADX INFO: renamed from: w */
            public C10262y f30291w;

            @Override // com.byazt.mgv.InterfaceC8936t
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public void mo29808t(C10262y c10262y) {
                this.f30291w = c10262y;
                C7231w.this.m29780vf(c10262y, c10261w, vfVar, abstractC9895a, false);
            }

            @Override // com.byazt.mgv.InterfaceC8936t
            /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo29807a(C10262y c10262y) {
                C10262y c10262y2 = this.f30291w;
                if (c10262y2 != null) {
                    c10262y2.m50234i(true);
                }
                C7231w.this.m29779vf(c10262y, c10261w, vfVar, abstractC9895a, j, false);
            }

            @Override // com.byazt.mgv.InterfaceC8936t
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo29810vf(C10258mj c10258mj) {
                C7231w.this.m29774vf(c10261w, c10258mj, vfVar, j);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private C8937vf m29747vf(final C10261w c10261w, C10262y c10262y, final vf vfVar) {
        return new C8937vf(new C10259t(this.f30216g, "splash_ad", c10261w, c10262y, this.f30219i, false), new InterfaceC8934dt<C10256g, C10258mj>() { // from class: com.byazt.bhf.w.5
            @Override // com.byazt.mgv.InterfaceC8934dt
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public void mo29812a(C10256g c10256g) {
                C7231w.this.m29794w(c10261w.m50219i());
                if (!C7231w.this.m29699dt(c10256g.m50181t())) {
                    C10710vf.m52546vf("Splash_FullLink", "createCSJSplashRenderParallel- 实时广告onSuccess");
                    C7231w.this.f30236r.set(true);
                    C7231w.this.f30212e = c10256g;
                    if (C7231w.this.f30233po.get() == 2) {
                        if (C7231w.this.m29709h()) {
                            if (C7231w.this.f30213f.get()) {
                                return;
                            }
                            vfVar.m29827vf(c10256g);
                            return;
                        }
                        vfVar.m29827vf(c10256g);
                        return;
                    }
                    return;
                }
                C10710vf.m52546vf("Splash_FullLink", "缓存渲染成功 需要等待实时广告: ");
                if (C7231w.this.f30228mp.get() && !C7231w.this.f30206ab.get()) {
                    C10710vf.m52546vf("Splash_FullLink", "已经超时走缓存广告");
                    C7231w.this.f30206ab.set(true);
                    vfVar.m29827vf(c10256g);
                }
                C7231w.this.f30237s.set(true);
                C7231w.this.f30234pw = c10256g;
            }

            @Override // com.byazt.mgv.InterfaceC8934dt
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo29815vf(C10258mj c10258mj) {
                if (!C7231w.this.m29699dt(c10258mj.m50202y())) {
                    C7231w.this.f30236r.set(false);
                    vfVar.m29824t(c10258mj);
                } else {
                    C7231w.this.f30237s.set(false);
                }
            }

            @Override // com.byazt.mgv.InterfaceC8934dt
            /* JADX INFO: renamed from: vf */
            public void mo29813vf() {
                C7231w.this.m29685a(c10261w);
            }
        }, this.f30221ju);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m29689a(C7088k c7088k, boolean z) {
        if (c7088k == null) {
            return false;
        }
        if (m29709h() && z && m29721lg()) {
            return false;
        }
        if ((C7462i.m31753vf().m31766ju() & 1) == 1) {
            return true;
        }
        return C7232y.m29830a(c7088k) && m29688a(c7088k) && c7088k.m28489we() == 1;
    }

    /* JADX INFO: renamed from: a */
    private boolean m29688a(C7088k c7088k) {
        return c7088k != null && C7084if.m28061vf(c7088k) == 2;
    }

    /* JADX INFO: renamed from: a */
    private C8937vf m29678a(final C10261w c10261w, C10262y c10262y, final vf vfVar) {
        if (c10261w == null || c10262y == null || vfVar == null) {
            return null;
        }
        return new C8937vf(new C10259t(this.f30216g, "splash_ad", c10261w, c10262y, this.f30219i, true), new InterfaceC8934dt<C10256g, C10258mj>() { // from class: com.byazt.bhf.w.6
            @Override // com.byazt.mgv.InterfaceC8934dt
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public void mo29812a(C10256g c10256g) {
                C7231w.this.m29794w(c10261w.m50219i());
                if (C7231w.this.f30213f.get()) {
                    if (c10261w.m50219i()) {
                        vfVar.m29827vf(c10256g);
                    }
                } else {
                    if (c10261w.m50219i()) {
                        return;
                    }
                    vfVar.m29827vf(c10256g);
                }
            }

            @Override // com.byazt.mgv.InterfaceC8934dt
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo29815vf(C10258mj c10258mj) {
                vfVar.m29824t(c10258mj);
            }

            @Override // com.byazt.mgv.InterfaceC8934dt
            /* JADX INFO: renamed from: vf */
            public void mo29813vf() {
                C7231w.this.m29685a(c10261w);
            }
        }, this.f30221ju);
    }

    /* JADX INFO: renamed from: vf */
    private void m29773vf(C10261w c10261w, C8937vf c8937vf) {
        if (c8937vf == null || this.f30217gn.get()) {
            return;
        }
        int iM29734t = m29734t(m29677a(c10261w.m50219i()));
        C10710vf.m52546vf("Splash_FullLink", "开始渲染 isCache " + c10261w.m50219i() + ", 渲染超时设置：" + iM29734t);
        m29769vf(c8937vf, c10261w.m50219i(), iM29734t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29770vf(C10256g c10256g) {
        if (c10256g == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM50181t = c10256g.m50181t();
        if (zM50181t) {
            C7228mj.m29655vf(m29677a(zM50181t), this.f30226mg, c10256g);
            this.f30226mg.m50165dt(jCurrentTimeMillis - this.f30224lg);
            this.f30226mg.m50164dt(this.f30211dt);
            this.f30226mg.m50177vf(zM50181t);
            C7228mj.m29654vf(m29677a(zM50181t), this.f30226mg);
            C7228mj.m29646a(m29677a(zM50181t), this.f30226mg);
        } else {
            C7228mj.m29655vf(m29677a(zM50181t), this.f30246yz, c10256g);
            this.f30246yz.m50165dt(jCurrentTimeMillis - this.f30224lg);
            this.f30246yz.m50164dt(this.f30211dt);
            this.f30246yz.m50177vf(zM50181t);
            C7228mj.m29654vf(m29677a(zM50181t), this.f30246yz);
            C7228mj.m29646a(m29677a(zM50181t), this.f30246yz);
            C10710vf.m52546vf("Splash_FullLink", "开屏广告渲染--end, 耗时S3： " + (jCurrentTimeMillis - this.f30220jq));
        }
        StringBuilder sb = new StringBuilder("渲染成功回调 开屏广告类型： ");
        sb.append(zM50181t ? "缓存" : "实时");
        C10710vf.m52546vf("Splash_FullLink", sb.toString());
        C10710vf.m52546vf("Splash_FullLink", "加载开屏广告--end，总耗时： " + (jCurrentTimeMillis - this.f30224lg));
        C10710vf.m52546vf("Splash_FullLink", "加载开屏广告--end，getReqId： " + m29677a(zM50181t).mo28151cp());
    }

    /* JADX INFO: renamed from: t */
    private int m29734t(C7088k c7088k) {
        return Math.max(C7462i.m31753vf().m31764h(), (this.f30223l - ((int) (System.currentTimeMillis() - this.f30224lg))) - (c7088k != null ? C7084if.m28055i(c7088k) : 100));
    }

    /* JADX INFO: renamed from: t */
    private C7101oi m29735t(C7762a c7762a) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C7101oi c7101oi = new C7101oi();
        c7101oi.f29439mj = 2;
        c7101oi.f29446y = jCurrentTimeMillis;
        c7101oi.f29433h = C9420y.m44864qa().m44939u();
        Object obj = this.f30244y;
        if (obj != null && (obj instanceof InterfaceC10459a)) {
            c7101oi.f29432g = ((InterfaceC10459a) obj).mo51053a();
        }
        return c7101oi;
    }

    /* JADX INFO: renamed from: vf */
    private void m29781vf(String str, int i, int i2) {
        int iM52282h = C9390c.m44357a().m52282h(str);
        if (iM52282h == 1) {
            this.f30223l = i > 0 ? Math.min(i, i2) : Math.max(i2, 500);
        } else if (iM52282h == 2) {
            this.f30223l = i > 0 ? i : Math.max(i2, 500);
        } else {
            this.f30223l = i > 0 ? Math.max(i, i2) : Math.max(i2, 500);
        }
        int iCurrentTimeMillis = (int) (((long) this.f30223l) - (System.currentTimeMillis() - this.f30241w.f29432g));
        if (iCurrentTimeMillis <= 0) {
            iCurrentTimeMillis = this.f30223l;
        }
        this.f30223l = iCurrentTimeMillis;
        C10710vf.m52546vf("Splash_FullLink", "splashTimeOutControlType = " + iM52282h + "; devTimeOut = " + i2 + "; cloudTimeOut = " + i + "; realTimeOut = " + this.f30223l);
        this.f30215fo.sendEmptyMessageDelayed(2, (long) this.f30223l);
        m29754vf(this.f30223l);
    }

    /* JADX INFO: renamed from: vf */
    private void m29754vf(int i) {
        int iM52269g = C9390c.m44357a().m52269g(this.f30247z);
        if (iM52269g >= i || iM52269g <= 0 || !m29709h() || this.f30215fo == null) {
            return;
        }
        int i2 = i - iM52269g;
        C10710vf.m52546vf("Splash_FullLink", "buffer time: " + iM52269g + "  减去buffer time后超时时间：" + i2);
        this.f30215fo.sendEmptyMessageDelayed(4, (long) i2);
    }

    /* JADX INFO: renamed from: ju */
    private void m29717ju() {
        this.f30242ww = new C7102or();
        C7102or c7102or = new C7102or();
        this.f30239td = c7102or;
        C7228mj.m29659vf(this.f30242ww, c7102or);
        this.f30246yz = new C10255dt();
        this.f30226mg = new C10255dt();
    }

    /* JADX INFO: renamed from: i */
    private void m29713i(boolean z) {
        if (z) {
            this.f30240tn = System.currentTimeMillis();
        } else {
            this.f30220jq = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m29794w(boolean z) {
        if (z) {
            this.f30226mg.m50173t(System.currentTimeMillis() - this.f30240tn);
        } else {
            this.f30246yz.m50173t(System.currentTimeMillis() - this.f30220jq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m29709h() {
        return this.f30211dt == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29780vf(final C10262y c10262y, final C10261w c10261w, final vf vfVar, final AbstractC9895a abstractC9895a, boolean z) {
        if (this.f30217gn.get()) {
            return;
        }
        m29687a(c10262y, System.currentTimeMillis());
        if (c10262y.m50249z()) {
            C10710vf.m52546vf("Splash_FullLink", "缓存广告： 素材首包回调");
            this.f30214fj.set(true);
        } else {
            C10710vf.m52546vf("Splash_FullLink", "实时广告： 素材首包回调");
            this.f30243xj.set(true);
        }
        C7228mj.m29657vf(c10262y.m50249z() ? this.f30239td : this.f30242ww, 3);
        m29726mj(c10262y.m50249z());
        if (z) {
            m29777vf(c10262y, c10261w, vfVar);
        } else {
            C7227i.m29643a(new Runnable() { // from class: com.byazt.bhf.w.7
                @Override // java.lang.Runnable
                public void run() {
                    C7231w.this.m29778vf(c10262y, c10261w, vfVar, abstractC9895a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29779vf(final C10262y c10262y, final C10261w c10261w, final vf vfVar, final AbstractC9895a abstractC9895a, long j, boolean z) {
        if (c10262y == null) {
            return;
        }
        m29775vf(c10261w, c10261w.m50219i(), false);
        if (this.f30217gn.get()) {
            return;
        }
        if (abstractC9895a instanceof C7952vf) {
            ((C7952vf) abstractC9895a).updateSplashResourceModel(c10262y, false);
        }
        m29776vf(c10262y, j);
        if (c10262y.m50249z() && this.f30214fj.get()) {
            return;
        }
        if (c10262y.m50249z() || !this.f30243xj.get()) {
            if (m29786vf(c10262y.mo50210a(), c10262y.m50235i()) || m29785vf(c10261w.mo50210a())) {
                C7228mj.m29657vf(c10262y.m50249z() ? this.f30239td : this.f30242ww, 2);
                m29726mj(c10262y.m50249z());
            }
            if (z) {
                m29777vf(c10262y, c10261w, vfVar);
            } else {
                C7227i.m29643a(new Runnable() { // from class: com.byazt.bhf.w.8
                    @Override // java.lang.Runnable
                    public void run() {
                        C7231w.this.m29778vf(c10262y, c10261w, vfVar, abstractC9895a);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29774vf(C10261w c10261w, C10258mj c10258mj, vf vfVar, long j) {
        if (c10258mj == null) {
            return;
        }
        boolean zM50202y = c10258mj.m50202y();
        if (!m29699dt(zM50202y)) {
            C10710vf.m52546vf("Splash_FullLink", "实时cac广告: 素材加载失败，直接给回调");
            vfVar.m29823a(c10258mj);
        } else {
            C10710vf.m52546vf("Splash_FullLink", "缓存广告: 素材加载失败");
            this.f30229n.set(false);
            if (this.f30225m.get()) {
                vfVar.m29823a(c10258mj);
            }
        }
        m29775vf(c10261w, zM50202y, false);
        int i = c10258mj.m50201w() ? -14 : -7;
        if (!c10258mj.m50201w()) {
            C7232y.m29835vf(j, false, false, m29677a(c10258mj.m50202y()), i, c10258mj.m50193i());
        }
        C10710vf.m52546vf("Splash_FullLink", (zM50202y ? "缓存广告" : "实时广告") + "加载素材失败 " + c10258mj.m50190dt());
    }

    /* JADX INFO: renamed from: mj */
    private void m29726mj(boolean z) {
        if (this.f30215fo != null) {
            if (m29709h()) {
                if (z) {
                    return;
                } else {
                    this.f30215fo.removeMessages(4);
                }
            }
            this.f30215fo.removeMessages(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m29685a(C10261w c10261w) {
        if (c10261w == null || !c10261w.m50219i()) {
            m29792w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29775vf(C10261w c10261w, boolean z, boolean z2) {
        if (z) {
            return;
        }
        try {
            if (this.f30233po.get() > 0 && !this.f30213f.get()) {
                C10710vf.m52546vf("lqmt", "该实时广告已回调媒体");
            } else {
                if (C8935i.m41767vf(this.f30219i, this.f30241w)) {
                    return;
                }
                if (this.f30233po.get() > 0 || this.f30218h.m29825t()) {
                    this.f30221ju.m55078vf(c10261w, this.f30219i, z2, this.f30211dt);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29782vf(boolean z, int i) {
        (z ? this.f30226mg : this.f30246yz).m50169i(i);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m29741t() {
        return (C7462i.m31753vf().m31767l() & 256) == 256;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m29790vf(C7762a c7762a) {
        return C8935i.m41767vf(c7762a, new C7101oi()) && (C7462i.m31753vf().m31767l() & 4) == 4;
    }

    /* JADX INFO: renamed from: lg */
    private boolean m29721lg() {
        return (C7462i.m31753vf().m31779z() & 4) == 4;
    }
}
