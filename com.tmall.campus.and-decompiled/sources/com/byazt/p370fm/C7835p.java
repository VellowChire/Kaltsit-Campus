package com.byazt.p370fm;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.byazt.hqs.C8151vf;
import com.byazt.kmn.C8661a;
import com.byazt.nqo.C9198a;
import com.byazt.p256af.C6965a;
import com.byazt.p271az.AbstractC7087ju;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7097mq;
import com.byazt.p271az.C7114td;
import com.byazt.p278bf.C7178y;
import com.byazt.p309cr.C7416vf;
import com.byazt.p334dt.C7555a;
import com.byazt.p349el.C7646t;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.AbstractC7819a;
import com.byazt.p377fu.C7887t;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p396gr.C8052t;
import com.byazt.p399gv.C8075y;
import com.byazt.p419hr.C8153t;
import com.byazt.p443ip.C8391vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8570i;
import com.byazt.p491kv.AbstractC8724vf;
import com.byazt.p491kv.C8720i;
import com.byazt.p491kv.C8723t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p568on.C9323vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9411r;
import com.byazt.p575oy.C9420y;
import com.byazt.p575oy.EmptyView;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p730vw.C10373a;
import com.byazt.p730vw.C10375vf;
import com.byazt.p762xc.InterfaceC10658t;
import com.byazt.p817zn.C11130mg;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11147xj;
import com.byazt.wmo.C10478vf;
import com.byazt.xft.C10707dt;
import com.byazt.zjs.C11075t;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fm.p */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 751})
public class C7835p extends AbstractC7819a {
    public static final String TAG = "TTNativeExpressAd";

    /* JADX INFO: renamed from: a */
    public final Context f33555a;

    /* JADX INFO: renamed from: cp */
    public final C8720i f33557cp;

    /* JADX INFO: renamed from: e */
    public EmptyView f33560e;

    /* JADX INFO: renamed from: fo */
    public C7555a f33561fo;

    /* JADX INFO: renamed from: i */
    public WeakReference<C7830ju> f33563i;

    /* JADX INFO: renamed from: jq */
    public C7842w f33564jq;

    /* JADX INFO: renamed from: mj */
    public InterfaceC8942vf f33568mj;

    /* JADX INFO: renamed from: ot */
    public final FrameLayout f33569ot;

    /* JADX INFO: renamed from: pw */
    public boolean f33571pw;

    /* JADX INFO: renamed from: t */
    public C7088k f33573t;

    /* JADX INFO: renamed from: td */
    public int f33574td;

    /* JADX INFO: renamed from: tn */
    public C7828i f33575tn;

    /* JADX INFO: renamed from: vf */
    public NativeExpressView f33576vf;

    /* JADX INFO: renamed from: w */
    public AbstractC7841vf f33577w;

    /* JADX INFO: renamed from: ww */
    public final C8570i f33578ww;

    /* JADX INFO: renamed from: z */
    public InterfaceC8941t f33580z;

    /* JADX INFO: renamed from: dt */
    public String f33559dt = C7555a.AD_TAG_FEED;

    /* JADX INFO: renamed from: l */
    public Double f33566l = null;

    /* JADX INFO: renamed from: ju */
    public boolean f33565ju = false;

    /* JADX INFO: renamed from: h */
    public boolean f33562h = false;

    /* JADX INFO: renamed from: lg */
    public AtomicBoolean f33567lg = new AtomicBoolean(false);

    /* JADX INFO: renamed from: qa */
    public AtomicBoolean f33572qa = new AtomicBoolean(false);

    /* JADX INFO: renamed from: cz */
    public AtomicBoolean f33558cz = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public volatile boolean f33556c = false;

    /* JADX INFO: renamed from: p */
    public final ViewGroup f33570p = new FrameLayout(C9390c.getContext());

    /* JADX INFO: renamed from: yz */
    public final AbstractC7841vf f33579yz = new AbstractC7841vf() { // from class: com.byazt.fm.p.1
        @Override // com.byazt.p370fm.AbstractC7841vf
        /* JADX INFO: renamed from: vf */
        public void mo30497vf(View view, int i) {
            if (C7835p.this.f33577w != null) {
                C7835p.this.f33577w.mo30497vf(C7835p.this.f33570p, i);
            }
        }

        @Override // com.byazt.p370fm.AbstractC7841vf
        /* JADX INFO: renamed from: a */
        public void mo30495a(View view, int i) {
            boolean zM52298j = C9390c.m44357a().m52298j();
            if (C7835p.this.f33577w != null && (!C7835p.this.f33558cz.getAndSet(true) || zM52298j)) {
                C7835p.this.f33577w.mo30495a(C7835p.this.f33570p, i);
                C7065cz c7065czMo28227h = C7835p.this.f33573t.mo28227h();
                if (C7835p.this.f33573t.m28497ww() && c7065czMo28227h != null) {
                    C10478vf.m51089vf().m51090vf(C7835p.this.f33555a, c7065czMo28227h.m27665a());
                }
            }
            if (C7835p.this.f33557cp == null || C7835p.this.f33557cp.m40412vf() == null) {
                return;
            }
            C7835p.this.f33557cp.m40412vf().mo38863dt();
        }

        @Override // com.byazt.p370fm.AbstractC7841vf
        /* JADX INFO: renamed from: vf */
        public void mo30498vf(View view, String str, int i) {
            if (C7835p.this.f33577w != null) {
                C7835p.this.f33577w.mo30498vf(C7835p.this.f33570p, str, i);
            }
        }

        @Override // com.byazt.p370fm.AbstractC7841vf
        /* JADX INFO: renamed from: vf */
        public void mo30496vf(View view, float f, float f2) {
            C7835p c7835p = C7835p.this;
            if (c7835p.f33576vf != null && c7835p.f33557cp != null) {
                C7835p c7835p2 = C7835p.this;
                c7835p2.f33576vf.setEasyPlayableSender(c7835p2.f33557cp.m40412vf());
                C7835p.this.f33557cp.m40413vf(C7835p.this.f33576vf.getEasyPlayableLayout(), C7835p.this.f33576vf.getVideoContainer());
            }
            C7835p.this.f33570p.removeAllViews();
            C7835p.this.f33570p.addView(view);
            C7835p.this.f33570p.addView(C7835p.this.f33569ot, new FrameLayout.LayoutParams((int) f, (int) f2));
            if (C7835p.this.f33577w != null) {
                C7835p.this.f33577w.mo30496vf(C7835p.this.f33570p, f, f2);
            }
        }
    };

    public C7835p(Context context, final C7088k c7088k, C7762a c7762a, int i) {
        this.f33571pw = false;
        this.f33574td = 5;
        this.f33574td = i;
        this.f33555a = context;
        this.f33573t = c7088k;
        this.f33571pw = C9390c.m44357a().m52221ay() || C9390c.m44357a().m52253el();
        C6965a.m26591vf(c7088k, c7762a, i, getLifecycleId());
        initExpressView(context, c7088k, c7762a);
        this.f33569ot = new FrameLayout(context);
        this.f33578ww = new C8570i(this.f33573t, this.f33559dt);
        this.f33557cp = new C8720i(c7088k, new AbstractC8724vf() { // from class: com.byazt.fm.p.2
            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: dt */
            public void mo30477dt(int i2) {
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34596vf(ViewGroup viewGroup) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30490vf(C7088k c7088k2) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30488vf(int i2) {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    nativeExpressView.mo30488vf(i2);
                }
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public long mo30485vf() {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    return nativeExpressView.mo30485vf();
                }
                return 0L;
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: a */
            public int mo30474a() {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    return nativeExpressView.mo30474a();
                }
                return 0;
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: t */
            public int mo30483t() {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    return nativeExpressView.mo30483t();
                }
                return 0;
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: dt */
            public void mo30476dt() {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    nativeExpressView.mo30476dt();
                }
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: a */
            public void mo30475a(int i2) {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    nativeExpressView.mo30475a(i2);
                }
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: i */
            public void mo30480i() {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    nativeExpressView.mo30480i();
                }
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30489vf(int i2, String str) {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    nativeExpressView.mo30489vf(i2, str);
                }
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            public void setPauseFromExpressView(boolean z) {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    nativeExpressView.setPauseFromExpressView(z);
                }
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30486vf(float f) {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    nativeExpressView.mo30486vf(f);
                }
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: t */
            public void mo30484t(int i2) {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    nativeExpressView.mo30484t(i2);
                }
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34593vf(View view) {
                C7835p.this.f33579yz.mo30497vf(view, c7088k.mo28209g());
                C7088k c7088k2 = c7088k;
                C8723t.m40420a(c7088k2, C7114td.m28838mj(c7088k2), true, null);
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34595vf(View view, int i2, InterfaceC8047t interfaceC8047t, C7097mq c7097mq) {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    nativeExpressView.mo30416vf(view, i2, interfaceC8047t, -1);
                }
                C8723t.m40428vf(c7088k, (AbstractC7087ju) c7097mq, false, (JSONObject) null, interfaceC8047t instanceof C7072e ? ((C7072e) interfaceC8047t).m27781vf().optBoolean("isLottieInternalClick", false) : false);
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34594vf(View view, int i2, InterfaceC8047t interfaceC8047t, int i3) {
                NativeExpressView nativeExpressView = C7835p.this.f33576vf;
                if (nativeExpressView != null) {
                    nativeExpressView.mo30416vf(view, i2, interfaceC8047t, i3);
                }
            }
        });
    }

    public void initExpressView(Context context, C7088k c7088k, C7762a c7762a) {
        NativeExpressView nativeExpressView = new NativeExpressView(context, c7088k, c7762a, this.f33559dt);
        this.f33576vf = nativeExpressView;
        this.f33570p.addView(nativeExpressView);
        m34592vf(this.f33576vf, this.f33573t);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public View getExpressAdView() {
        C10707dt.m52517vf().m52520vf(this.f33573t);
        C9198a.m43287vf(this.f33573t.m28425vf());
        return this.f33570p;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public int getImageMode() {
        C7088k c7088k = this.f33573t;
        if (c7088k == null) {
            return -1;
        }
        return c7088k.m28539zc();
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public AbstractC9896dt getDislikeInfo() {
        C7088k c7088k = this.f33573t;
        if (c7088k == null || c7088k.m28319nn() == null) {
            return null;
        }
        this.f33573t.m28319nn().m44037a(this.f33559dt);
        return new C9323vf(this.f33573t.m28319nn());
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setExpressInteractionListener(C10373a c10373a) {
        this.f33577w = AbstractC7841vf.m34609vf(this, c10373a);
        this.f33576vf.setExpressInteractionListener(this.f33579yz);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setExpressInteractionListener(C10375vf c10375vf) {
        this.f33577w = AbstractC7841vf.m34610vf((AbstractC9899h) this, c10375vf);
        this.f33576vf.setExpressInteractionListener(this.f33579yz);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setDownloadListener(C11075t c11075t) {
        InterfaceC8942vf interfaceC8942vfM41824vf = InterfaceC8942vf.vf.m41824vf(c11075t);
        this.f33568mj = interfaceC8942vfM41824vf;
        AbstractC7819a.vf vfVar = this.f33435y;
        if (vfVar != null) {
            vfVar.m34474vf(interfaceC8942vfM41824vf);
        }
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public Map<String, Object> getMediaExtraInfo() {
        C7088k c7088k = this.f33573t;
        if (c7088k != null) {
            return c7088k.m28372rm();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public AbstractC9758i getMediationManager() {
        return new C8052t();
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public String getLifecycleId() {
        C7088k c7088k = this.f33573t;
        if (c7088k != null) {
            return c7088k.m28347pw();
        }
        return null;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public int getInteractionType() {
        C7088k c7088k = this.f33573t;
        if (c7088k == null) {
            return -1;
        }
        return c7088k.mo28209g();
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void render() {
        C7555a c7555a = this.f33561fo;
        if (c7555a != null) {
            c7555a.setMonitorView(this.f33576vf);
        }
        this.f33576vf.m34439qa();
        C10707dt.m52517vf().m52520vf(this.f33573t);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void destroy() {
        super.destroy();
        C6965a.m26589t(getLifecycleId(), 2);
        NativeExpressView nativeExpressView = this.f33576vf;
        if (nativeExpressView != null) {
            nativeExpressView.mo34384l();
        }
        this.f33578ww.m39584vf(C9411r.m44708a(this.f33576vf), 16);
        InterfaceC8941t interfaceC8941t = this.f33580z;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41811t();
        }
        C8720i c8720i = this.f33557cp;
        if (c8720i != null) {
            c8720i.m40411a();
        }
        C7088k c7088k = this.f33573t;
        C11147xj.m54689a(c7088k != null ? c7088k.m28315n() : 0);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setDislikeCallback(Activity activity, final C8151vf c8151vf) {
        if (c8151vf == null || activity == null) {
            return;
        }
        m34586vf(activity, new C8151vf(null) { // from class: com.byazt.fm.p.3
            @Override // com.byazt.hqs.C8151vf
            /* JADX INFO: renamed from: a */
            public void mo31607a() {
                c8151vf.mo31607a();
            }

            @Override // com.byazt.hqs.C8151vf
            /* JADX INFO: renamed from: vf */
            public void mo31585vf(int i, String str, boolean z) {
                C6965a.m26589t(C7835p.this.getLifecycleId(), 1);
                c8151vf.mo31585vf(i, str, z);
            }

            @Override // com.byazt.hqs.C8151vf
            /* JADX INFO: renamed from: vf */
            public void mo31608vf() {
                c8151vf.mo31608vf();
            }
        });
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void uploadDislikeEvent(String str) {
        C8567dt.m39449a(this.f33573t, str);
    }

    @Override // com.byazt.p370fm.AbstractC7819a
    /* JADX INFO: renamed from: vf */
    public void mo34472vf(Dialog dialog) {
        if (dialog == null) {
            C8826qa.m41126t("dialog is null, please check");
            return;
        }
        NativeExpressView nativeExpressView = this.f33576vf;
        if (nativeExpressView != null) {
            nativeExpressView.setOuterDislike(dialog);
        }
    }

    @Override // com.byazt.p370fm.AbstractC7819a
    public C7088k getMaterialMeta() {
        return this.f33573t;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        if (this.f33561fo == null) {
            m34586vf(activity, (C8151vf) null);
        }
        return this.f33561fo;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void registerClickableRects(JSONObject jSONObject) {
        NativeExpressView nativeExpressView = this.f33576vf;
        if (nativeExpressView != null) {
            nativeExpressView.m34449vf(jSONObject);
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void unRegisterRects() {
        NativeExpressView nativeExpressView = this.f33576vf;
        if (nativeExpressView != null) {
            nativeExpressView.m34433cp();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34586vf(Activity activity, C8151vf c8151vf) {
        if (this.f33561fo == null) {
            C7555a c7555a = new C7555a(activity, this.f33573t.m28319nn(), this.f33559dt, false, C8661a.m40081vf());
            this.f33561fo = c7555a;
            C7887t.m34887vf(activity, this.f33573t, c7555a);
        }
        C7555a c7555a2 = this.f33561fo;
        if (c7555a2 != null) {
            c7555a2.setMonitorView(this.f33576vf);
        }
        this.f33561fo.setDislikeInteractionCallback(c8151vf);
        NativeExpressView nativeExpressView = this.f33576vf;
        if (nativeExpressView != null) {
            nativeExpressView.setDislike(this.f33561fo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m34585vf() {
        if (this.f33556c) {
            if (this.f33580z != null) {
                C7842w c7842w = this.f33564jq;
                if (c7842w != null) {
                    ((C9957vf) c7842w.m48344vf(C9957vf.class)).m48087vf(this.f33580z);
                }
                C7828i c7828i = this.f33575tn;
                if (c7828i != null) {
                    ((C9957vf) c7828i.m48344vf(C9957vf.class)).m48087vf(this.f33580z);
                }
                try {
                    m34588vf(this.f33580z, this.f33576vf);
                    this.f33580z.mo41813vf();
                    this.f33580z.mo41819vf(this.f33435y);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            return;
        }
        this.f33556c = true;
        if (this.f33573t.mo28209g() == 4) {
            C8075y.m36204vf(new AbstractRunnableC10183mj("native_register_download") { // from class: com.byazt.fm.p.4
                @Override // java.lang.Runnable
                public void run() {
                    C7835p c7835p = C7835p.this;
                    c7835p.f33580z = C7178y.m29416vf(c7835p.f33555a, c7835p.f33573t, c7835p.f33559dt);
                    if (C7835p.this.f33564jq != null) {
                        ((C9957vf) C7835p.this.f33564jq.m48344vf(C9957vf.class)).m48087vf(C7835p.this.f33580z);
                    }
                    if (C7835p.this.f33575tn != null) {
                        ((C9957vf) C7835p.this.f33575tn.m48344vf(C9957vf.class)).m48087vf(C7835p.this.f33580z);
                    }
                    C7835p c7835p2 = C7835p.this;
                    if (c7835p2.f33555a instanceof Activity) {
                        c7835p2.f33580z.mo41816vf((Activity) C7835p.this.f33555a, false);
                    }
                    C7835p c7835p3 = C7835p.this;
                    c7835p3.m34588vf(c7835p3.f33580z, C7835p.this.f33576vf);
                    C7835p.this.f33580z.mo41813vf();
                    C7835p.this.f33580z.mo41819vf(C7835p.this.f33435y);
                }
            });
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: vf */
    public void m34592vf(final NativeExpressView nativeExpressView, final C7088k c7088k) {
        this.f33573t = c7088k;
        nativeExpressView.setBackupListener(new InterfaceC10658t() { // from class: com.byazt.fm.p.5
            @Override // com.byazt.p762xc.InterfaceC10658t
            /* JADX INFO: renamed from: vf */
            public boolean mo34597vf(ViewGroup viewGroup, int i) {
                try {
                    ((NativeExpressView) viewGroup).m34441tn();
                    C7830ju c7830ju = new C7830ju(viewGroup.getContext());
                    C7416vf.m31228vf(Integer.valueOf(c7088k.hashCode()), C7835p.this);
                    C7835p c7835p = C7835p.this;
                    c7830ju.m34550vf(c7835p.f33573t, (NativeExpressView) viewGroup, c7835p.f33580z);
                    c7830ju.setDislikeInner(C7835p.this.f33561fo);
                    c7830ju.setDislikeOuter(C7835p.this.f33433g);
                    C7835p c7835p2 = C7835p.this;
                    C7088k c7088k2 = c7835p2.f33573t;
                    if (c7088k2 != null) {
                        c7835p2.m34473vf(c7088k2.m28319nn());
                    }
                    C7835p.this.f33563i = new WeakReference<>(c7830ju);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        C8567dt.m39479vf(c7088k);
        EmptyView emptyViewM34584vf = m34584vf(nativeExpressView);
        this.f33560e = emptyViewM34584vf;
        if (emptyViewM34584vf == null) {
            EmptyView emptyView = new EmptyView(this.f33555a, nativeExpressView, c7088k != null ? c7088k.m28481vz() : 1000);
            this.f33560e = emptyView;
            emptyView.setAdType(this.f33574td);
            this.f33560e.m44346vf(this.f33573t, this.f33559dt);
            nativeExpressView.addView(this.f33560e);
        }
        this.f33560e.setCallback(new EmptyView.InterfaceC9386vf() { // from class: com.byazt.fm.p.6
            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29630vf(boolean z) {
                Activity activity;
                WeakReference<Activity> weakReferenceM54665vf;
                Activity activity2;
                if (C7835p.this.f33580z != null) {
                    if (z) {
                        C7835p.this.f33580z.mo41805a();
                    } else {
                        InterfaceC8941t unused = C7835p.this.f33580z;
                    }
                }
                C7835p.this.f33578ww.m39584vf(C9411r.m44708a(nativeExpressView), z ? 12 : 13);
                if (C11136po.m54540t(C7835p.this.f33573t)) {
                    if (z) {
                        if (!C11136po.m54540t(C7835p.this.f33573t) || (weakReferenceM54665vf = C9420y.m44864qa().m44932t().m54665vf()) == null || (activity2 = weakReferenceM54665vf.get()) == null) {
                            return;
                        }
                        C7646t c7646tM33134vf = C7646t.m33134vf();
                        Window window = activity2.getWindow();
                        C7088k c7088k2 = C7835p.this.f33573t;
                        c7646tM33134vf.m33149vf(window, c7088k2, C11136po.m54530pw(c7088k2));
                        return;
                    }
                    WeakReference<Activity> weakReferenceM54665vf2 = C9420y.m44864qa().m44932t().m54665vf();
                    if (weakReferenceM54665vf2 == null || (activity = weakReferenceM54665vf2.get()) == null) {
                        return;
                    }
                    C7646t.m33134vf().m33140a((Context) activity, C7835p.this.f33573t, true);
                }
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29628vf() {
                WeakReference<Activity> weakReferenceM54665vf;
                Activity activity;
                C7835p.this.m34585vf();
                C7835p.this.f33578ww.m39584vf(C9411r.m44708a(nativeExpressView), 14);
                if (!C11136po.m54540t(C7835p.this.f33573t) || (weakReferenceM54665vf = C9420y.m44864qa().m44932t().m54665vf()) == null || (activity = weakReferenceM54665vf.get()) == null) {
                    return;
                }
                C7646t c7646tM33134vf = C7646t.m33134vf();
                Window window = activity.getWindow();
                C7088k c7088k2 = C7835p.this.f33573t;
                c7646tM33134vf.m33149vf(window, c7088k2, C11136po.m54530pw(c7088k2));
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: a */
            public void mo29627a() {
                WeakReference<Activity> weakReferenceM54665vf;
                Activity activity;
                if (C7835p.this.f33580z != null) {
                    C7835p.this.f33580z.mo41811t();
                }
                C7835p.this.f33578ww.m39584vf(C9411r.m44708a(nativeExpressView), 15);
                C7835p.this.f33567lg.set(false);
                C7835p.this.f33572qa.set(false);
                if (!C11136po.m54540t(C7835p.this.f33573t) || (weakReferenceM54665vf = C9420y.m44864qa().m44932t().m54665vf()) == null || (activity = weakReferenceM54665vf.get()) == null) {
                    return;
                }
                C7646t.m33134vf().m33141a(activity.getWindow(), C7835p.this.f33573t, true);
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29629vf(View view, Map<String, Object> map) {
                C7835p.this.m34585vf();
                C7835p.this.f33578ww.m39584vf(C9411r.m44708a(view), 11);
                Map mapM34569a = C7835p.this.m34569a();
                mapM34569a.put("is_repeat", Boolean.valueOf(C7835p.this.f33558cz.get()));
                if (map != null && map.containsKey("show_send_type")) {
                    mapM34569a.put("show_send_type", map.get("show_send_type"));
                }
                mapM34569a.put("is_repeat", Boolean.valueOf(C7835p.this.f33558cz.get()));
                C7835p.this.f33567lg.set(true);
                if (!C7835p.this.f33572qa.get()) {
                    C7835p.this.f33572qa.set(true);
                    C7088k c7088k2 = c7088k;
                    C7835p c7835p = C7835p.this;
                    C8567dt.m39500vf(c7088k2, c7835p.f33559dt, (Map<String, Object>) mapM34569a, c7835p.f33566l);
                    C8391vf.m38418vf().m38421dt();
                    C7088k c7088k3 = c7088k;
                    C11147xj.m54692vf(c7088k3 != null ? c7088k3.m28315n() : 0);
                }
                boolean z = (C7835p.this.f33577w == null || C7835p.this.f33558cz.get()) ? false : true;
                C7835p.this.f33579yz.mo30495a(view, c7088k.mo28209g());
                if (z) {
                    if (view == null) {
                        view = C7835p.this.f33570p;
                    }
                    C7088k c7088k4 = c7088k;
                    C9198a.m43285vf(c7088k4, C7835p.this.f33559dt, view, c7088k4 != null && c7088k4.m28542zq());
                }
                NativeExpressView nativeExpressView2 = C7835p.this.f33576vf;
                if (nativeExpressView2 != null) {
                    nativeExpressView2.m34434cz();
                    C7835p.this.f33576vf.m34436lg();
                }
            }
        });
        Context context = this.f33555a;
        String str = this.f33559dt;
        C7842w c7842w = new C7842w(context, c7088k, str, C11136po.m54487dt(str));
        this.f33564jq = c7842w;
        setAdShowCallBack((C8153t) c7842w.m48344vf(C8153t.class));
        this.f33564jq.m48341vf(nativeExpressView);
        ((C9957vf) this.f33564jq.m48344vf(C9957vf.class)).m48090vf(this);
        this.f33576vf.setClickListener(this.f33564jq);
        Context context2 = this.f33555a;
        String str2 = this.f33559dt;
        C7828i c7828i = new C7828i(context2, c7088k, str2, C11136po.m54487dt(str2));
        this.f33575tn = c7828i;
        setAdShowCallBack((C8153t) c7828i.m48344vf(C8153t.class));
        this.f33575tn.m48341vf(nativeExpressView);
        ((C9957vf) this.f33575tn.m48344vf(C9957vf.class)).m48090vf(this);
        this.f33576vf.setClickCreativeListener(this.f33575tn);
        if (this.f33571pw) {
            return;
        }
        this.f33560e.setNeedCheckingShow(true);
    }

    public void setAdShowCallBack(final C8153t c8153t) {
        c8153t.m36837vf(new C8153t.vf() { // from class: com.byazt.fm.p.7
            @Override // com.byazt.p419hr.C8153t.vf
            /* JADX INFO: renamed from: vf */
            public boolean mo34598vf() {
                c8153t.m36838vf(C7835p.this.f33560e);
                c8153t.m36841vf(C7835p.this.m34569a());
                c8153t.m36840vf(C7835p.this.f33559dt);
                c8153t.m36839vf(C7835p.this.f33566l);
                return C7835p.this.f33567lg.get();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Map<String, Object> m34569a() {
        HashMap map = new HashMap();
        C7843ww.m34633vf(map, this.f33573t, this.f33576vf);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m34588vf(InterfaceC8941t interfaceC8941t, NativeExpressView nativeExpressView) {
        String strMo28171dt;
        if (interfaceC8941t == null || nativeExpressView == null) {
            return;
        }
        C7088k c7088k = this.f33573t;
        if (c7088k == null) {
            strMo28171dt = "";
        } else {
            strMo28171dt = c7088k.mo28171dt();
        }
        AbstractC7819a.vf vfVar = new AbstractC7819a.vf(this.f33568mj, strMo28171dt);
        this.f33435y = vfVar;
        interfaceC8941t.mo41819vf(vfVar);
    }

    /* JADX INFO: renamed from: vf */
    private EmptyView m34584vf(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
        if (this.f33565ju) {
            return;
        }
        C11130mg.m54433vf(this.f33573t, d);
        this.f33565ju = true;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
        if (this.f33562h) {
            return;
        }
        C11130mg.m54434vf(this.f33573t, d, str, str2);
        this.f33562h = true;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
        this.f33566l = d;
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6965a.m26589t(getLifecycleId(), 3);
    }
}
