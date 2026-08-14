package com.byazt.p383ga;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.bhf.C7226g;
import com.byazt.bhf.C7228mj;
import com.byazt.bhf.C7230vf;
import com.byazt.bhf.SplashClickBarBtn;
import com.byazt.bhf.TsView;
import com.byazt.etf.C7706dt;
import com.byazt.evl.C7715vf;
import com.byazt.ezd.C7726a;
import com.byazt.gpz.C8041t;
import com.byazt.lra.C8857vf;
import com.byazt.mgv.InterfaceC8934dt;
import com.byazt.nqo.C9198a;
import com.byazt.nrl.C9214t;
import com.byazt.p256af.C6965a;
import com.byazt.p271az.C7066d;
import com.byazt.p271az.C7070dh;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7122x;
import com.byazt.p278bf.C7178y;
import com.byazt.p364fe.C7762a;
import com.byazt.p396gr.C8051i;
import com.byazt.p399gv.C8075y;
import com.byazt.p419hr.C8153t;
import com.byazt.p419hr.C8154vf;
import com.byazt.p443ip.C8391vf;
import com.byazt.p445ir.C8396dt;
import com.byazt.p445ir.C8400w;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8570i;
import com.byazt.p480kh.C8615w;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p575oy.EmptyView;
import com.byazt.p627rh.AbstractC9759mj;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p704uq.C10256g;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10259t;
import com.byazt.p704uq.C10261w;
import com.byazt.p704uq.C10262y;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p749wp.C10493dt;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11130mg;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.byazt.p817zn.C11147xj;
import com.byazt.p826zx.AbstractC11218vf;
import com.byazt.qhs.C9584a;
import com.byazt.qhs.InterfaceC9585dt;
import com.byazt.qhs.InterfaceC9587vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.rzg.EnumC9866t;
import com.byazt.sto.C10012vf;
import com.byazt.szf.C10078a;
import com.byazt.szf.C10079vf;
import com.byazt.wmo.C10478vf;
import com.byazt.yej.InterfaceC10903vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ga.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 31, 16})
public class C7952vf extends AbstractC9895a implements InterfaceC9804fj.vf, TsView.InterfaceC7222vf {

    /* JADX INFO: renamed from: a */
    public C7088k f34160a;

    /* JADX INFO: renamed from: au */
    public C10078a f34162au;

    /* JADX INFO: renamed from: bp */
    public float f34164bp;

    /* JADX INFO: renamed from: cp */
    public boolean f34166cp;

    /* JADX INFO: renamed from: cz */
    public C10261w f34167cz;

    /* JADX INFO: renamed from: dd */
    public Activity f34169dd;

    /* JADX INFO: renamed from: dg */
    public C7226g f34170dg;

    /* JADX INFO: renamed from: dh */
    public C8570i f34171dh;

    /* JADX INFO: renamed from: dt */
    public SoftReference<C11075t> f34172dt;

    /* JADX INFO: renamed from: f */
    public Context f34175f;

    /* JADX INFO: renamed from: i */
    public volatile C10012vf f34182i;

    /* JADX INFO: renamed from: jq */
    public C10262y f34184jq;

    /* JADX INFO: renamed from: jr */
    public boolean f34185jr;

    /* JADX INFO: renamed from: k */
    public float f34187k;

    /* JADX INFO: renamed from: kn */
    public C10259t f34188kn;

    /* JADX INFO: renamed from: ls */
    public C7762a f34191ls;

    /* JADX INFO: renamed from: m */
    public String f34192m;

    /* JADX INFO: renamed from: mg */
    public boolean f34193mg;

    /* JADX INFO: renamed from: mj */
    public a f34194mj;

    /* JADX INFO: renamed from: mp */
    public C9214t f34195mp;

    /* JADX INFO: renamed from: n */
    public C10493dt f34196n;

    /* JADX INFO: renamed from: ot */
    public boolean f34200ot;

    /* JADX INFO: renamed from: pw */
    public C10258mj f34203pw;

    /* JADX INFO: renamed from: t */
    public volatile InterfaceC8941t f34208t;

    /* JADX INFO: renamed from: vf */
    public TsView f34213vf;

    /* JADX INFO: renamed from: w */
    public View.OnTouchListener f34214w;

    /* JADX INFO: renamed from: x */
    public InterfaceC8934dt<C10256g, C10258mj> f34216x;

    /* JADX INFO: renamed from: xp */
    public boolean f34218xp;

    /* JADX INFO: renamed from: y */
    public C10079vf f34219y;

    /* JADX INFO: renamed from: yf */
    public AbstractC11218vf f34220yf;

    /* JADX INFO: renamed from: yz */
    public C7726a f34222yz;

    /* JADX INFO: renamed from: g */
    public AtomicBoolean f34178g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: fo */
    public final Map<String, Object> f34177fo = new HashMap();

    /* JADX INFO: renamed from: oi */
    public Double f34198oi = null;

    /* JADX INFO: renamed from: sh */
    public boolean f34207sh = false;

    /* JADX INFO: renamed from: yq */
    public boolean f34221yq = false;

    /* JADX INFO: renamed from: z */
    public boolean f34223z = false;

    /* JADX INFO: renamed from: l */
    public int f34189l = 3;

    /* JADX INFO: renamed from: ju */
    public int f34186ju = -1;

    /* JADX INFO: renamed from: em */
    public final HandlerC8813gn f34174em = new HandlerC8813gn(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: h */
    public boolean f34180h = false;

    /* JADX INFO: renamed from: lg */
    public boolean f34190lg = false;

    /* JADX INFO: renamed from: qa */
    public long f34204qa = 0;

    /* JADX INFO: renamed from: tn */
    public Map<String, Object> f34211tn = new HashMap();

    /* JADX INFO: renamed from: c */
    public AtomicBoolean f34165c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p */
    public boolean f34201p = true;

    /* JADX INFO: renamed from: e */
    public boolean f34173e = false;

    /* JADX INFO: renamed from: if */
    public C7230vf f34183if = new C7230vf();

    /* JADX INFO: renamed from: b */
    public boolean f34163b = false;

    /* JADX INFO: renamed from: o */
    public long f34197o = 0;

    /* JADX INFO: renamed from: u */
    public long f34212u = 5;

    /* JADX INFO: renamed from: ww */
    public AtomicBoolean f34215ww = new AtomicBoolean(false);

    /* JADX INFO: renamed from: td */
    public AtomicBoolean f34210td = new AtomicBoolean(false);

    /* JADX INFO: renamed from: gn */
    public AtomicBoolean f34179gn = new AtomicBoolean(false);

    /* JADX INFO: renamed from: tc */
    public boolean f34209tc = true;

    /* JADX INFO: renamed from: r */
    public AtomicBoolean f34205r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s */
    public int f34206s = -1;

    /* JADX INFO: renamed from: xj */
    public int f34217xj = -1;

    /* JADX INFO: renamed from: fj */
    public final AtomicBoolean f34176fj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f34168d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: po */
    public final AtomicInteger f34202po = new AtomicInteger(0);

    /* JADX INFO: renamed from: ab */
    public C9584a f34161ab = null;

    /* JADX INFO: renamed from: or */
    public boolean f34199or = false;

    /* JADX INFO: renamed from: hz */
    public int f34181hz = 0;

    /* JADX INFO: renamed from: com.byazt.ga.vf$a */
    public interface a {
        void onShow();
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public View getSplashView() {
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void showSplashView(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: w */
    public void mo35344w() {
    }

    /* JADX INFO: renamed from: vf */
    public void m35396vf(C10259t c10259t, InterfaceC8934dt<C10256g, C10258mj> interfaceC8934dt, AbstractC11218vf abstractC11218vf) {
        if (c10259t == null || interfaceC8934dt == null) {
            return;
        }
        this.f34188kn = c10259t;
        this.f34220yf = abstractC11218vf;
        this.f34205r.set(c10259t.m50205g());
        this.f34216x = interfaceC8934dt;
        C10258mj c10258mj = new C10258mj();
        this.f34203pw = c10258mj;
        c10258mj.m50189a(c10259t.m50205g());
        this.f34203pw.mo50213vf(c10259t.mo50210a());
        this.f34203pw.m50198vf(this);
        this.f34175f = c10259t.getContext();
        this.f34192m = c10259t.m50208w();
        this.f34167cz = c10259t.m50203dt();
        boolean z = true;
        updateSplashResourceModel(c10259t.m50206i(), true);
        this.f34191ls = c10259t.m50207mj();
        C10261w c10261w = this.f34167cz;
        C7088k c7088kMo50210a = c10261w == null ? null : c10261w.mo50210a();
        this.f34160a = c7088kMo50210a;
        this.f34171dh = new C8570i(c7088kMo50210a, this.f34192m);
        boolean zM52253el = C9390c.m44357a().m52253el();
        if (!C9390c.m44357a().m52221ay() && !zM52253el) {
            z = false;
        }
        this.f34199or = z;
    }

    public void initLifecycle(final C7088k c7088k, C7762a c7762a) {
        if (c7088k == null || c7762a == null) {
            return;
        }
        C9214t c9214t = (C9214t) C9742i.m46974vf(1);
        this.f34195mp = c9214t;
        c9214t.m43460a(getLifecycleId(), c7762a.m34116s());
        this.f34195mp.m46972vf(getLifecycleId(), new C7706dt());
        if (C8400w.m38465vf().m38473vf(C11136po.m54586z(c7088k))) {
            this.f34195mp.m46972vf(getLifecycleId(), new C8396dt());
        }
        this.f34195mp.m46970vf(getLifecycleId(), new AbstractC9741dt.vf() { // from class: com.byazt.ga.vf.1
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8041t) {
                    C8041t c8041t = (C8041t) interfaceC9740a;
                    C7088k c7088k2 = c7088k;
                    c8041t.f43822g = c7088k2;
                    if (c7088k2 != null) {
                        String strValueOf = String.valueOf(C11136po.m54514l(C7952vf.this.f34160a));
                        c8041t.f43823mj = C11136po.m54586z(C7952vf.this.f34160a);
                        c8041t.f43825y = strValueOf;
                    }
                }
            }
        });
        m35391mj();
    }

    public synchronized void updateSplashResourceModel(C10262y c10262y, boolean z) {
        if (this.f34184jq == null || !z) {
            this.f34184jq = c10262y;
            if (c10262y != null) {
                updateSplashVideoFlag(c10262y.m50235i());
                this.f34222yz = c10262y.m50227dt();
            }
        }
    }

    public void updateSplashVideoFlag(boolean z) {
        try {
            this.f34193mg = z;
            m35358fo();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public PluginValueSet values() {
        return C7715vf.m33672vf(super.values()).m33676vf(1, C9414td.f41929dt).m33673a();
    }

    /* JADX INFO: renamed from: vf */
    public void m35395vf(InterfaceC8934dt<C10256g, C10258mj> interfaceC8934dt) {
        if (this.f34167cz == null) {
            this.f34203pw.m50188a(3);
            this.f34203pw.m50199vf("render splash ad model is null");
            interfaceC8934dt.mo29815vf(this.f34203pw);
            return;
        }
        if (this.f34184jq == null) {
            this.f34203pw.m50188a(3);
            this.f34203pw.m50199vf("render splash material is null");
            interfaceC8934dt.mo29815vf(this.f34203pw);
            return;
        }
        if (this.f34160a == null) {
            return;
        }
        try {
            this.f34223z = false;
            TsView tsView = new TsView(this.f34175f, this.f34192m, this.f34160a);
            this.f34213vf = tsView;
            tsView.setAttachedToWindowListener(this);
            m35358fo();
            this.f34213vf.setCountDownViewPosition(this.f34160a);
            if (this.f34160a.m28493wm() == 0) {
                TsView tsView2 = this.f34213vf;
                if (tsView2 != null) {
                    tsView2.setAdlogoViewVisibility(8);
                }
            } else {
                TsView tsView3 = this.f34213vf;
                if (tsView3 != null) {
                    tsView3.setAdlogoViewVisibility(0);
                }
            }
            if (this.f34160a.m28242ic() <= 0) {
                m35377vf(3);
            } else {
                int iM28242ic = this.f34160a.m28242ic();
                this.f34189l = iM28242ic;
                m35377vf(iM28242ic);
            }
            m35379vf(this.f34160a);
            m35385z();
        } catch (ArrayIndexOutOfBoundsException e) {
            C8826qa.m41125dt("sbr", e.getMessage());
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m35358fo() {
        if (!this.f34193mg || this.f34213vf == null) {
            return;
        }
        C7088k c7088k = this.f34160a;
        if (c7088k != null && c7088k.m28339pd() != null && this.f34160a.m28339pd().m28544a() == 0) {
            this.f34213vf.setVideoViewVisibility(8);
        } else {
            this.f34213vf.setVideoViewVisibility(0);
            this.f34213vf.setVoiceViewListener(new View.OnClickListener() { // from class: com.byazt.ga.vf.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C8819lg.m41043vf(C7952vf.this.f34175f, C7952vf.this.f34209tc ? "tt_splash_unmute" : "tt_splash_mute", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.ga.vf.6.1
                        @Override // com.byazt.p743wj.InterfaceC10458vf
                        /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public void mo26956vf(Bitmap bitmap) {
                            C7952vf.this.f34213vf.setVoiceViewImageDrawable(new BitmapDrawable(C7952vf.this.f34175f.getResources(), bitmap));
                        }
                    }, 320);
                    C7952vf.this.f34209tc = !r4.f34209tc;
                    C7952vf c7952vf = C7952vf.this;
                    C10493dt c10493dt = c7952vf.f34196n;
                    if (c10493dt != null) {
                        c10493dt.mo33180a(c7952vf.f34209tc);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m35377vf(int i) {
        TsView tsView = this.f34213vf;
        if (tsView != null) {
            tsView.setCountDownTime(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m35379vf(C7088k c7088k) {
        TsView tsView;
        if (c7088k == null || (tsView = this.f34213vf) == null) {
            return;
        }
        tsView.m29585vf(c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public void m35397vf(boolean z) {
        AbstractC11218vf abstractC11218vf = this.f34220yf;
        if (abstractC11218vf != null) {
            abstractC11218vf.mo55056vf(this.f34216x, this.f34160a, this.f34191ls, z);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m35385z() {
        EmptyView emptyView = new EmptyView(this.f34175f, this.f34213vf, this.f34160a.m28481vz());
        emptyView.m44346vf(this.f34160a, this.f34192m);
        emptyView.setAdType(3);
        this.f34213vf.addView(emptyView);
        emptyView.setCallback(new EmptyView.InterfaceC9386vf() { // from class: com.byazt.ga.vf.7

            /* JADX INFO: renamed from: a */
            public volatile boolean f34244a = false;

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29630vf(boolean z) {
                if (C7952vf.this.f34208t != null) {
                    if (z) {
                        C7952vf.this.f34208t.mo41805a();
                    } else {
                        InterfaceC8941t interfaceC8941t = C7952vf.this.f34208t;
                    }
                }
                C7952vf.this.m35350a(z ? 12 : 13);
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29628vf() {
                m35400t();
                C7952vf.this.m35350a(14);
            }

            /* JADX INFO: renamed from: t */
            private void m35400t() {
                boolean z = true;
                if (this.f34244a) {
                    if (C7952vf.this.f34208t != null) {
                        try {
                            C7952vf.this.f34208t.mo41813vf();
                            C7952vf c7952vf = C7952vf.this;
                            if (C7084if.m28061vf(c7952vf.f34160a) == 1) {
                                z = false;
                            }
                            c7952vf.m35363i(z);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                this.f34244a = true;
                if (C7952vf.this.f34160a.mo28209g() == 4) {
                    C8075y.m36204vf(new AbstractRunnableC10183mj("splash_register_download") { // from class: com.byazt.ga.vf.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C7952vf c7952vf2 = C7952vf.this;
                            c7952vf2.m35355dt(C7084if.m28061vf(c7952vf2.f34160a) != 1);
                        }
                    });
                }
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: a */
            public void mo29627a() {
                C7952vf.this.m35350a(15);
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29629vf(View view, Map<String, Object> map) {
                boolean andSet;
                C10261w c10261w;
                C7952vf c7952vf = C7952vf.this;
                c7952vf.m35393t(c7952vf.f34165c.get());
                m35400t();
                C7952vf.this.m35350a(11);
                C7952vf.this.f34204qa = System.currentTimeMillis();
                a aVar = C7952vf.this.f34194mj;
                if (aVar != null) {
                    aVar.onShow();
                }
                C7952vf c7952vf2 = C7952vf.this;
                C7088k c7088k = c7952vf2.f34160a;
                if (c7088k != null && (c10261w = c7952vf2.f34167cz) != null) {
                    c7088k.m28205fo(c10261w.m50219i());
                    C7952vf.this.f34211tn.put("cache_type", Integer.valueOf(C9390c.m44357a().m52426y(C11136po.m54514l(C7952vf.this.f34160a))));
                    C7952vf c7952vf3 = C7952vf.this;
                    c7952vf3.f34211tn.put("splash_show_time_type", Integer.valueOf(c7952vf3.f34217xj));
                }
                if (map != null && map.containsKey("show_send_type")) {
                    C7952vf.this.f34211tn.put("show_send_type", map.get("show_send_type"));
                }
                C7952vf c7952vf4 = C7952vf.this;
                c7952vf4.f34211tn.put("is_repeat", Boolean.valueOf(c7952vf4.f34165c.get()));
                C7952vf.this.f34176fj.set(true);
                boolean z = false;
                if (!C7952vf.this.f34168d.get()) {
                    C7952vf.this.f34168d.set(true);
                    C7952vf c7952vf5 = C7952vf.this;
                    C7088k c7088k2 = c7952vf5.f34160a;
                    String str = c7952vf5.f34192m;
                    C7952vf c7952vf6 = C7952vf.this;
                    C8567dt.m39500vf(c7088k2, str, c7952vf6.f34211tn, c7952vf6.f34198oi);
                    C8391vf.m38418vf().m38421dt();
                    C7088k c7088k3 = C7952vf.this.f34160a;
                    C11147xj.m54692vf(c7088k3 != null ? c7088k3.m28315n() : 0);
                }
                C7952vf.this.m35360h();
                if (!C7952vf.this.f34199or) {
                    C7952vf.this.m35365ju();
                }
                C7952vf c7952vf7 = C7952vf.this;
                c7952vf7.m35387a(c7952vf7.f34178g.get());
                boolean zM52298j = C9390c.m44357a().m52298j();
                C7952vf c7952vf8 = C7952vf.this;
                if (c7952vf8.f34219y != null && (!(andSet = c7952vf8.f34165c.getAndSet(true)) || zM52298j)) {
                    C7952vf c7952vf9 = C7952vf.this;
                    c7952vf9.f34219y.mo39218vf(c7952vf9);
                    C7088k c7088k4 = C7952vf.this.f34160a;
                    if (c7088k4 != null && c7088k4.m28497ww() && C7952vf.this.f34160a.mo28227h() != null) {
                        C10478vf.m51089vf().m51090vf(C7952vf.this.f34175f, C7952vf.this.f34160a.mo28227h().m27665a());
                    }
                    if (!andSet) {
                        if (view == null) {
                            view = C7952vf.this.f34213vf;
                        }
                        if (view != null) {
                            C7952vf c7952vf10 = C7952vf.this;
                            C7088k c7088k5 = c7952vf10.f34160a;
                            String str2 = c7952vf10.f34192m;
                            C7088k c7088k6 = C7952vf.this.f34160a;
                            if (c7088k6 != null && c7088k6.m28542zq()) {
                                z = true;
                            }
                            C9198a.m43285vf(c7088k5, str2, view, z);
                        }
                    }
                }
                C7952vf.this.m35367l();
                C7952vf.this.f34179gn.set(true);
                TsView tsView = C7952vf.this.f34213vf;
                if (tsView != null) {
                    tsView.setIsShowSuccess(true);
                }
                C7952vf.this.m35397vf(true);
            }
        });
        if (!this.f34199or) {
            emptyView.setNeedCheckingShow(true);
        }
        this.f34177fo.put("splash_show_type", Integer.valueOf(this.f34186ju));
        this.f34182i = new C10012vf(this.f34175f, this.f34160a, this.f34192m, 4) { // from class: com.byazt.ga.vf.8
            @Override // com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
            /* JADX INFO: renamed from: vf */
            public void mo30494vf(View view, C7076fo c7076fo) {
                if ((view instanceof SplashClickBarBtn) && C7952vf.this.f34223z) {
                    return;
                }
                super.mo30494vf(view, c7076fo);
            }
        };
        ((C9957vf) this.f34182i.m48344vf(C9957vf.class)).m48090vf(this);
        ((C8154vf) this.f34182i.m48344vf(C8154vf.class)).m36853vf(this.f34177fo);
        setAdShowCallback((C8153t) this.f34182i.m48344vf(C8153t.class), emptyView);
        this.f34182i.m48337a(this.f34213vf.getDislikeView());
        C9957vf.vf vfVar = new C9957vf.vf() { // from class: com.byazt.ga.vf.9
            @Override // com.byazt.p658so.C9957vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo29626vf(View view, int i) {
                C7952vf.this.m35389g();
                C7952vf c7952vf = C7952vf.this;
                C8567dt.m39446a(c7952vf.f34204qa, c7952vf.f34160a);
                C7952vf c7952vf2 = C7952vf.this;
                C10079vf c10079vf = c7952vf2.f34219y;
                if (c10079vf != null) {
                    c10079vf.mo39217a(c7952vf2);
                }
                C7952vf.this.m35386a();
                C7952vf.this.mo35344w();
            }
        };
        ((C9957vf) this.f34182i.m48344vf(C9957vf.class)).m48088vf(vfVar);
        C7088k c7088k = this.f34160a;
        if (c7088k != null) {
            C9407ot.m44696a(c7088k.m28480vp(), vfVar, C9957vf.vf.class);
        }
        this.f34213vf.setSkipListener(new View.OnClickListener() { // from class: com.byazt.ga.vf.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7952vf.this.m35394vf();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35350a(int i) {
        this.f34171dh.m39584vf(1.0f, i);
    }

    /* JADX INFO: renamed from: vf */
    public void m35394vf() {
        C6965a.m26589t(getLifecycleId(), 1);
        if (!this.f34190lg) {
            this.f34190lg = true;
            this.f34223z = true;
            if (!TextUtils.isEmpty(this.f34160a.mo28488w_())) {
                C8567dt.m39476vf(this.f34204qa > 0 ? System.currentTimeMillis() - this.f34204qa : 0L, this.f34160a);
            }
            m35371qa();
            C8567dt.m39446a(this.f34204qa, this.f34160a);
            m35397vf(false);
            m35390i();
        }
        C10079vf c10079vf = this.f34219y;
        if (c10079vf != null) {
            c10079vf.mo39219vf(this, 1);
        }
    }

    public void setAdShowCallback(final C8153t c8153t, final EmptyView emptyView) {
        c8153t.m36837vf(new C8153t.vf() { // from class: com.byazt.ga.vf.11
            @Override // com.byazt.p419hr.C8153t.vf
            /* JADX INFO: renamed from: vf */
            public boolean mo34598vf() {
                c8153t.m36838vf(emptyView);
                c8153t.m36841vf(C7952vf.this.f34211tn);
                c8153t.m36840vf(C7952vf.this.f34192m);
                c8153t.m36839vf(C7952vf.this.f34198oi);
                return C7952vf.this.f34176fj.get();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m35386a() {
        this.f34174em.postDelayed(new Runnable() { // from class: com.byazt.ga.vf.12
            @Override // java.lang.Runnable
            public void run() {
                C7952vf.this.f34180h = true;
                if (!C8615w.f38230vf) {
                    if (C7952vf.this.f34170dg != null) {
                        C7952vf.this.f34170dg.m29619a();
                    }
                } else {
                    C8615w.f38230vf = false;
                    if (C7952vf.this.f34208t instanceof AbstractC10633vf) {
                        ((AbstractC10633vf) C7952vf.this.f34208t).m51827y().m39928vf(new InterfaceC10903vf() { // from class: com.byazt.ga.vf.12.1
                            @Override // com.byazt.yej.InterfaceC10903vf
                            /* JADX INFO: renamed from: a */
                            public void mo29637a() {
                            }

                            @Override // com.byazt.yej.InterfaceC10903vf
                            /* JADX INFO: renamed from: vf */
                            public void mo29639vf() {
                            }

                            @Override // com.byazt.yej.InterfaceC10903vf
                            /* JADX INFO: renamed from: t */
                            public void mo29638t() {
                                if (C7952vf.this.f34170dg != null) {
                                    C7952vf.this.f34170dg.m29619a();
                                }
                            }
                        });
                    }
                }
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m35367l() {
        C9420y.m44864qa().m44932t().m54664t(new vf(this.f34160a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ju */
    public void m35365ju() {
        TsView tsView = this.f34213vf;
        if (tsView != null && tsView.getChildCount() > 0) {
            for (int i = 0; i < this.f34213vf.getChildCount(); i++) {
                View childAt = this.f34213vf.getChildAt(i);
                if (childAt != null && (childAt instanceof EmptyView)) {
                    this.f34213vf.removeView(childAt);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m35360h() {
        TsView tsView = this.f34213vf;
        if (tsView != null) {
            tsView.m29584vf(this.f34160a.m28417uj(), this.f34182i);
            if (C7084if.m28061vf(this.f34160a) == 1) {
                m35392t();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m35392t() {
        C7066d c7066dM28373rp;
        C7088k c7088k = this.f34160a;
        if (c7088k == null || (c7066dM28373rp = c7088k.m28373rp()) == null || c7066dM28373rp.m27695g() != 5) {
            return;
        }
        final int iM27706lg = c7066dM28373rp.m27706lg();
        final C7066d.vf vfVarM27697h = c7066dM28373rp.m27697h();
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.byazt.ga.vf.13
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int iM54235dt = C11112ab.m54235dt(C7952vf.this.f34175f, view.getWidth());
                int iM54235dt2 = C11112ab.m54235dt(C7952vf.this.f34175f, view.getHeight());
                int iM54235dt3 = C11112ab.m54235dt(C7952vf.this.f34175f, motionEvent.getX());
                int iM54235dt4 = C11112ab.m54235dt(C7952vf.this.f34175f, motionEvent.getY());
                boolean z = iM54235dt3 >= vfVarM27697h.m27737vf() && iM54235dt4 >= vfVarM27697h.m27736t() && iM54235dt - iM54235dt3 >= vfVarM27697h.m27733a() && iM54235dt2 - iM54235dt4 >= vfVarM27697h.m27734dt();
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            C7952vf.this.f34164bp = motionEvent.getY();
                        }
                    } else {
                        if (!z) {
                            return false;
                        }
                        C7952vf.this.f34164bp = motionEvent.getY();
                        int iM54235dt5 = C11112ab.m54235dt(C7952vf.this.f34175f, Math.abs(C7952vf.this.f34164bp - C7952vf.this.f34187k));
                        if (C7952vf.this.f34164bp - C7952vf.this.f34187k < 0.0f && iM54235dt5 > iM27706lg && C7952vf.this.f34182i != null) {
                            C7952vf c7952vf = C7952vf.this;
                            if (c7952vf.f34213vf != null) {
                                c7952vf.f34182i.onClick(C7952vf.this.f34213vf);
                            }
                        }
                    }
                } else {
                    if (!z) {
                        return false;
                    }
                    C7952vf.this.f34187k = motionEvent.getY();
                }
                return true;
            }
        };
        this.f34214w = onTouchListener;
        TsView tsView = this.f34213vf;
        if (tsView != null) {
            tsView.setSlideUpTouchListener(onTouchListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35387a(boolean z) {
        if (z || this.f34213vf == null) {
            return;
        }
        if (this.f34202po.get() == 2 && C7070dh.m27757vf(this.f34160a)) {
            C9584a c9584a = this.f34161ab;
            if (c9584a != null) {
                c9584a.m45957a();
                return;
            }
            return;
        }
        InterfaceC9585dt countDownView = this.f34213vf.getCountDownView();
        if (countDownView != null) {
            countDownView.setCountdownListener(new InterfaceC9587vf() { // from class: com.byazt.ga.vf.2
                @Override // com.byazt.qhs.InterfaceC9587vf
                /* JADX INFO: renamed from: vf */
                public void mo35399vf() {
                    C7952vf.this.m35388dt();
                }
            });
            countDownView.mo45935vf(false);
            countDownView.mo45934vf();
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m35388dt() {
        m35371qa();
        C8567dt.m39446a(this.f34204qa, this.f34160a);
        C6965a.m26589t(getLifecycleId(), 1);
        C10079vf c10079vf = this.f34219y;
        if (c10079vf != null && !this.f34223z) {
            this.f34223z = true;
            c10079vf.mo39219vf(this, 2);
            m35397vf(false);
        }
        m35390i();
    }

    /* JADX INFO: renamed from: i */
    public void m35390i() {
        C9420y.m44864qa().m44894fo(true);
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        if (c11144vfM44932t == null) {
            return;
        }
        c11144vfM44932t.m54664t((C11144vf.a) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m35355dt(boolean z) {
        TsView tsView;
        Context context;
        this.f34208t = C7178y.m29416vf(this.f34175f, this.f34160a, this.f34192m);
        m35363i(z);
        bindDownloadAdapterToClickListener(this.f34208t);
        if (this.f34208t != null) {
            this.f34208t.mo41813vf();
        }
        if (this.f34208t == null || (tsView = this.f34213vf) == null || tsView.getParent() == null) {
            return;
        }
        try {
            context = ((View) this.f34213vf.getParent()).getContext();
        } catch (Exception unused) {
            context = null;
        }
        if (context instanceof Activity) {
            this.f34208t.mo41816vf((Activity) context, false);
        }
    }

    public void bindDownloadAdapterToClickListener(InterfaceC8941t interfaceC8941t) {
        if (this.f34182i != null) {
            ((C9957vf) this.f34182i.m48344vf(C9957vf.class)).m48087vf(this.f34208t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m35363i(final boolean z) {
        final String strMo28171dt = this.f34160a.mo28171dt();
        this.f34208t.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.ga.vf.3
            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29633vf() {
                SoftReference<C11075t> softReference = C7952vf.this.f34172dt;
                if (softReference != null && softReference.get() != null) {
                    C7952vf.this.f34172dt.get().mo39213vf();
                }
                if (z) {
                    C8857vf.m41245vf(strMo28171dt);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29634vf(long j, long j2, String str, String str2) {
                SoftReference<C11075t> softReference = C7952vf.this.f34172dt;
                if (softReference != null && softReference.get() != null) {
                    C7952vf.this.f34172dt.get().mo39214vf(j, j2, str, str2);
                }
                if (!z || j <= 0) {
                    return;
                }
                C8857vf.m41246vf(strMo28171dt, j, j2);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: a */
            public void mo29631a(long j, long j2, String str, String str2) {
                SoftReference<C11075t> softReference = C7952vf.this.f34172dt;
                if (softReference != null && softReference.get() != null) {
                    C7952vf.this.f34172dt.get().mo39211a(j, j2, str, str2);
                }
                if (!z || j <= 0) {
                    return;
                }
                C8857vf.m41242a(strMo28171dt, j, j2);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: t */
            public void mo29632t(long j, long j2, String str, String str2) {
                SoftReference<C11075t> softReference = C7952vf.this.f34172dt;
                if (softReference != null && softReference.get() != null) {
                    C7952vf.this.f34172dt.get().mo39212t(j, j2, str, str2);
                }
                if (!z || j <= 0) {
                    return;
                }
                C8857vf.m41244t(strMo28171dt, j, j2);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29635vf(long j, String str, String str2) {
                SoftReference<C11075t> softReference = C7952vf.this.f34172dt;
                if (softReference != null && softReference.get() != null) {
                    C7952vf.this.f34172dt.get().mo39215vf(j, str, str2);
                }
                if (z) {
                    C8857vf.m41241a(strMo28171dt);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29636vf(String str, String str2) {
                SoftReference<C11075t> softReference = C7952vf.this.f34172dt;
                if (softReference != null && softReference.get() != null) {
                    C7952vf.this.f34172dt.get().mo39216vf(str, str2);
                }
                if (z) {
                    C8857vf.m41243t(strMo28171dt);
                }
            }
        });
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        int i = message.what;
        if (i == 1) {
            long j = this.f34197o + 1;
            this.f34197o = j;
            if (j >= this.f34212u) {
                this.f34174em.sendEmptyMessage(2);
                return;
            } else {
                this.f34174em.sendEmptyMessageDelayed(1, 1000L);
                return;
            }
        }
        if (i != 2) {
            return;
        }
        if (!this.f34218xp && C7122x.m28985vf(this.f34160a)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("splash_card_close_type", 0);
                C8567dt.m39456a(this.f34160a, "splash_ad", "splash_card_close", jSONObject);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        m35353cz();
    }

    @Override // com.byazt.bhf.TsView.InterfaceC7222vf
    public void onAttachedToWindow() {
        AtomicBoolean atomicBoolean = this.f34179gn;
        if (atomicBoolean != null && atomicBoolean.get()) {
            C8826qa.m41126t("开屏view重复展示");
            TsView tsView = this.f34213vf;
            if (tsView != null && tsView.getCountDownView() != null && this.f34213vf.getCountDownView().getView() != null) {
                this.f34213vf.getCountDownView().getView().setVisibility(0);
            }
            m35387a(this.f34178g.get());
        }
        this.f34181hz = 1;
    }

    public void onDetachedFromWindow() {
        if (this.f34208t != null) {
            this.f34208t.mo41811t();
        }
        C7088k c7088k = this.f34160a;
        if (c7088k != null) {
            C9407ot.m44699vf(c7088k.mo28330ot());
            C9407ot.m44699vf(this.f34160a.m28480vp());
        }
        C7088k c7088k2 = this.f34160a;
        C11147xj.m54689a(c7088k2 != null ? c7088k2.m28315n() : 0);
        C9584a c9584a = this.f34161ab;
        if (c9584a != null) {
            c9584a.m45958vf();
        }
        C7228mj.m29651vf(1, this.f34160a, this.f34192m, this.f34181hz);
    }

    @Override // com.byazt.bhf.TsView.InterfaceC7222vf
    public void onWindowFocusChanged(boolean z) {
        C9584a c9584a = this.f34161ab;
        if (c9584a != null) {
            c9584a.m45961vf(z);
        }
        this.f34181hz++;
    }

    /* JADX INFO: renamed from: com.byazt.ga.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 31, 303})
    public static class vf implements C11144vf.a {

        /* JADX INFO: renamed from: vf */
        public C7088k f34249vf;

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppExit() {
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppStart() {
        }

        public vf(C7088k c7088k) {
            this.f34249vf = c7088k;
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppBackground() {
            C8567dt.m39453a(this.f34249vf, "splash_ad", "splash_enter_background", System.currentTimeMillis());
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppForeground() {
            C8567dt.m39453a(this.f34249vf, "splash_ad", "splash_enter_foreground", System.currentTimeMillis());
        }
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public View getSplashCardView() {
        if (!this.f34166cp || this.f34170dg == null) {
            return null;
        }
        C7088k c7088k = this.f34160a;
        if (c7088k != null) {
            C9198a.m43287vf(c7088k.m28425vf());
        }
        return this.f34170dg.m29620vf();
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public int getInteractionType() {
        C7088k c7088k = this.f34160a;
        if (c7088k == null) {
            return -1;
        }
        return c7088k.mo28209g();
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void setDownloadListener(C11075t c11075t) {
        if (c11075t == null) {
            return;
        }
        this.f34172dt = new SoftReference<>(c11075t);
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void setSplashAdListener(C10079vf c10079vf) {
        this.f34219y = c10079vf;
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void hideSkipButton() {
        if (!this.f34178g.getAndSet(true)) {
            C7228mj.m29651vf(2, this.f34160a, this.f34192m, 0);
        }
        TsView tsView = this.f34213vf;
        if (tsView != null) {
            tsView.setSkipIconVisibility(8);
        }
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void setSplashCardListener(C10078a c10078a) {
        this.f34162au = c10078a;
        C7230vf c7230vf = this.f34183if;
        if (c7230vf != null) {
            c7230vf.m29676vf(c10078a);
        }
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public void showSplashCardView(ViewGroup viewGroup, Activity activity) {
        this.f34169dd = activity;
        m35378vf(viewGroup);
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public AbstractC9759mj getMediationManager() {
        return new C8051i();
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public Map<String, Object> getMediaExtraInfo() {
        C7088k c7088k = this.f34160a;
        if (c7088k == null) {
            return null;
        }
        C7109r c7109r = c7088k.m28346pv().get(0);
        if (c7109r == null) {
            return this.f34160a.m28372rm();
        }
        if (!c7109r.m28764w()) {
            return this.f34160a.m28372rm();
        }
        String strM28759vf = c7109r.m28759vf();
        Map<String, Object> mapM28372rm = this.f34160a.m28372rm();
        mapM28372rm.put("image_url", strM28759vf);
        return mapM28372rm;
    }

    /* JADX INFO: renamed from: vf */
    private void m35378vf(ViewGroup viewGroup) {
        TsView tsView;
        if (!this.f34166cp || (tsView = this.f34213vf) == null || this.f34160a == null || this.f34170dg == null || this.f34185jr) {
            return;
        }
        ViewParent parent = tsView.getParent();
        this.f34185jr = true;
        ViewGroup viewGroupM29620vf = this.f34170dg.m29620vf();
        if (viewGroupM29620vf == null) {
            return;
        }
        C10493dt c10493dt = this.f34196n;
        if (c10493dt != null) {
            c10493dt.mo34045w();
        }
        if (viewGroupM29620vf.getParent() != null) {
            ((ViewGroup) viewGroupM29620vf.getParent()).removeView(viewGroupM29620vf);
        }
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).addView(viewGroupM29620vf);
            C11112ab.m54294y(this.f34213vf);
            this.f34213vf.removeAllViews();
            this.f34213vf = null;
        }
        viewGroupM29620vf.setOnClickListener(null);
        viewGroupM29620vf.setOnTouchListener(null);
        if (this.f34173e) {
            C10493dt c10493dt2 = this.f34196n;
            if (c10493dt2 != null) {
                c10493dt2.mo34011fo();
            }
            this.f34196n = null;
        }
        this.f34170dg.m29623vf(this.f34196n, new C7226g.vf() { // from class: com.byazt.ga.vf.4
            @Override // com.byazt.bhf.C7226g.vf
            /* JADX INFO: renamed from: vf */
            public void mo29642vf(long j) {
                C7952vf.this.f34174em.removeMessages(1);
                if (j < 0) {
                    C7952vf.this.f34174em.sendEmptyMessageDelayed(1, 1000L);
                } else {
                    if (j == 0) {
                        C7952vf.this.f34174em.sendEmptyMessage(2);
                        return;
                    }
                    C7952vf.this.f34212u = j;
                    C7952vf.this.f34197o = 0L;
                    C7952vf.this.f34174em.sendEmptyMessageDelayed(1, 1000L);
                }
            }

            @Override // com.byazt.bhf.C7226g.vf
            /* JADX INFO: renamed from: vf */
            public void mo29641vf() {
                C7952vf.this.f34174em.removeMessages(1);
            }

            @Override // com.byazt.bhf.C7226g.vf
            /* JADX INFO: renamed from: a */
            public void mo29640a() {
                C7952vf.this.f34218xp = true;
                C7952vf.this.m35353cz();
            }

            @Override // com.byazt.bhf.C7226g.vf
            public Context getActivity() {
                return C7952vf.this.f34169dd;
            }
        });
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
        if (this.f34207sh) {
            return;
        }
        C11130mg.m54433vf(this.f34160a, d);
        this.f34207sh = true;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
        if (this.f34221yq) {
            return;
        }
        C11130mg.m54434vf(this.f34160a, d, str, str2);
        this.f34221yq = true;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
        this.f34198oi = d;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        C7088k c7088k = this.f34160a;
        if (c7088k != null) {
            C9407ot.m44700vf(c7088k.mo28330ot(), c11074a, C11074a.class);
        }
    }

    /* JADX INFO: renamed from: lg */
    private boolean m35369lg() {
        return (!C7122x.m28985vf(this.f34160a) || this.f34180h || this.f34190lg || this.f34200ot) ? false : true;
    }

    /* JADX INFO: renamed from: qa */
    private void m35371qa() {
        this.f34218xp = false;
        C7226g c7226g = new C7226g();
        this.f34170dg = c7226g;
        c7226g.m29622vf(this.f34175f, this.f34160a);
        if (this.f34183if.m29673t() || !m35369lg()) {
            return;
        }
        SoftReference<C11075t> softReference = this.f34172dt;
        if (softReference == null) {
            this.f34170dg.m29624vf(this.f34192m, this.f34186ju, this.f34183if, null);
        } else {
            this.f34170dg.m29624vf(this.f34192m, this.f34186ju, this.f34183if, softReference.get());
        }
        this.f34166cp = true;
        this.f34170dg.m29621vf(2);
        C7230vf c7230vf = this.f34183if;
        if (c7230vf != null) {
            c7230vf.m29675vf(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public void m35353cz() {
        if (!this.f34185jr) {
            this.f34201p = false;
            return;
        }
        if (this.f34163b) {
            return;
        }
        this.f34163b = true;
        C7230vf c7230vf = this.f34183if;
        if (c7230vf != null) {
            c7230vf.m29674vf();
            this.f34183if = null;
        }
        C10493dt c10493dt = this.f34196n;
        if (c10493dt != null) {
            c10493dt.mo34011fo();
        }
        this.f34219y = null;
        this.f34208t = null;
        this.f34169dd = null;
    }

    public void syncCallbackStatus(int i) {
        this.f34206s = i;
    }

    /* JADX INFO: renamed from: mj */
    public void m35391mj() {
        C9214t c9214t = this.f34195mp;
        if (c9214t != null) {
            c9214t.m43461vf(getLifecycleId(), EnumC9866t.CREATED);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m35398y() {
        C9214t c9214t = this.f34195mp;
        if (c9214t != null) {
            c9214t.m43461vf(getLifecycleId(), EnumC9866t.STARTED);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m35393t(final boolean z) {
        C9214t c9214t = this.f34195mp;
        if (c9214t != null) {
            c9214t.m46970vf(getLifecycleId(), new AbstractC9741dt.vf() { // from class: com.byazt.ga.vf.5
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8041t) {
                        ((C8041t) interfaceC9740a).f34760dt = z;
                    }
                }
            });
            this.f34195mp.m43461vf(getLifecycleId(), EnumC9866t.SHOWED);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m35389g() {
        C9214t c9214t = this.f34195mp;
        if (c9214t != null) {
            c9214t.m43461vf(getLifecycleId(), EnumC9866t.CLICKED);
        }
    }

    @Override // com.byazt.p649se.AbstractC9895a
    public String getLifecycleId() {
        C7088k c7088k = this.f34160a;
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28347pw();
    }

    public boolean isSerialRender() {
        C10259t c10259t = this.f34188kn;
        if (c10259t != null) {
            return c10259t.m50204fo();
        }
        return false;
    }
}
