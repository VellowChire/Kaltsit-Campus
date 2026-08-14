package com.byazt.p383ga;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.bhf.C7227i;
import com.byazt.bhf.TsView;
import com.byazt.mgv.InterfaceC8934dt;
import com.byazt.nqo.C9198a;
import com.byazt.p256af.C6965a;
import com.byazt.p271az.AbstractC7087ju;
import com.byazt.p271az.C7066d;
import com.byazt.p271az.C7070dh;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7097mq;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7114td;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.AbstractC7841vf;
import com.byazt.p370fm.C7828i;
import com.byazt.p370fm.C7842w;
import com.byazt.p370fm.C7843ww;
import com.byazt.p370fm.NativeExpressVideoView;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p370fm.SplashExpressBackupView;
import com.byazt.p383ga.C7952vf;
import com.byazt.p383ga.SlideInterceptView;
import com.byazt.p386gf.C7966vf;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p399gv.C8075y;
import com.byazt.p419hr.C8154vf;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p468js.C8567dt;
import com.byazt.p491kv.AbstractC8724vf;
import com.byazt.p491kv.C8720i;
import com.byazt.p491kv.C8723t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9390c;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p704uq.C10256g;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10259t;
import com.byazt.p749wp.C10493dt;
import com.byazt.p762xc.InterfaceC10658t;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.p826zx.AbstractC11218vf;
import com.byazt.qhs.C9584a;
import com.byazt.qhs.InterfaceC9586t;
import com.byazt.szf.C10079vf;
import com.byazt.xft.C10710vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ga.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 31, 63})
public class C7951a extends C7952vf implements InterfaceC8551t.dt, InterfaceC8551t.t, C7952vf.a, C7966vf.vf {

    /* JADX INFO: renamed from: b */
    public volatile C7828i f34125b;

    /* JADX INFO: renamed from: bp */
    public String f34126bp;

    /* JADX INFO: renamed from: em */
    public C8720i f34127em;

    /* JADX INFO: renamed from: f */
    public NativeExpressView f34128f;

    /* JADX INFO: renamed from: if */
    public SlideInterceptView f34129if;

    /* JADX INFO: renamed from: jr */
    public volatile C7842w f34130jr;

    /* JADX INFO: renamed from: k */
    public C7762a f34131k;

    /* JADX INFO: renamed from: m */
    public Context f34132m;

    /* JADX INFO: renamed from: oi */
    public int f34134oi;

    /* JADX INFO: renamed from: yq */
    public WeakReference<ViewGroup> f34136yq;

    /* JADX INFO: renamed from: sh */
    public final AtomicBoolean f34135sh = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o */
    public final SlideInterceptView.InterfaceC7950vf f34133o = new SlideInterceptView.InterfaceC7950vf() { // from class: com.byazt.ga.a.1
        @Override // com.byazt.p383ga.SlideInterceptView.InterfaceC7950vf
        /* JADX INFO: renamed from: vf */
        public void mo35319vf(View view, C7072e c7072e) {
            if (C7951a.this.f34128f != null) {
                C7951a.this.f34128f.mo30416vf(view, 2, c7072e, -1);
            }
            C7951a.this.mo35344w();
        }

        @Override // com.byazt.p383ga.SlideInterceptView.InterfaceC7950vf
        /* JADX INFO: renamed from: vf */
        public C7828i mo35318vf() {
            return C7951a.this.f34125b;
        }
    };

    @Override // com.byazt.p386gf.C7966vf.vf
    public boolean getHasUseCustomizeVideo() {
        return false;
    }

    public void onClickSkip() {
    }

    public void onCountDownEnd() {
    }

    public void onCountDownPause() {
    }

    public void onCountDownStart() {
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onProgressUpdate(long j, long j2) {
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdContinuePlay() {
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdPaused() {
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdStartPlay() {
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.dt
    public void onVideoLoad() {
    }

    public C7951a(Context context, C7762a c7762a, String str, int i, C10259t c10259t, InterfaceC8934dt<C10256g, C10258mj> interfaceC8934dt, AbstractC11218vf abstractC11218vf) {
        if (c10259t != null) {
            this.f34160a = c10259t.mo50210a();
            initLifecycle(c10259t.mo50210a(), c10259t.m50207mj());
        }
        this.f34132m = context;
        this.f34131k = c7762a;
        this.f34126bp = str;
        this.f34134oi = i;
        this.f34194mj = this;
        m35396vf(c10259t, interfaceC8934dt, abstractC11218vf);
        m35321a(interfaceC8934dt);
    }

    /* JADX INFO: renamed from: a */
    private void m35321a(final InterfaceC8934dt<C10256g, C10258mj> interfaceC8934dt) {
        try {
            C7227i.m29644vf(new Runnable() { // from class: com.byazt.ga.a.2
                @Override // java.lang.Runnable
                public void run() {
                    System.currentTimeMillis();
                    C7951a.this.m35395vf(interfaceC8934dt);
                    C7951a.this.m35330lg();
                    System.currentTimeMillis();
                }
            });
        } catch (Throwable th) {
            C8826qa.m41125dt("splrender", th.getMessage());
        }
    }

    public void renderSplash(C10259t c10259t, InterfaceC8934dt<C10256g, C10258mj> interfaceC8934dt) {
        this.f34186ju = 3;
        m35333t(interfaceC8934dt);
        renderExpressAd();
    }

    public void setExpressTimeOut(int i) {
        this.f34134oi = i;
    }

    /* JADX INFO: renamed from: fo */
    private void m35324fo() {
        if (this.f34160a.m28362qw() == 2) {
            this.f34128f = new NativeExpressView(true, this.f34132m, this.f34160a, this.f34131k, this.f34126bp, true);
        } else {
            this.f34128f = new NativeExpressView(false, this.f34132m, this.f34160a, this.f34131k, this.f34126bp, true);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m35343z() {
        if (this.f34160a.m28362qw() == 2) {
            this.f34128f = new NativeExpressVideoView(true, this.f34132m, this.f34160a, this.f34131k, this.f34126bp);
        } else {
            this.f34128f = new NativeExpressVideoView(false, this.f34132m, this.f34160a, this.f34131k, this.f34126bp);
        }
        if (this.f34128f.getVideoController() instanceof C10493dt) {
            this.f34196n = (C10493dt) this.f34128f.getVideoController();
        }
        this.f34128f.setVideoAdListener(this);
        this.f34128f.setVideoAdInteractionListener(this);
    }

    /* JADX INFO: renamed from: t */
    private void m35333t(final InterfaceC8934dt<C10256g, C10258mj> interfaceC8934dt) {
        if (interfaceC8934dt == null || this.f34160a == null) {
            return;
        }
        if (this.f34193mg) {
            this.f34200ot = true;
            m35343z();
        } else {
            this.f34200ot = false;
            m35324fo();
        }
        C10258mj c10258mj = this.f34203pw;
        if (c10258mj != null) {
            c10258mj.m50198vf(this);
        }
        NativeExpressView nativeExpressView = this.f34128f;
        if (nativeExpressView == null) {
            this.f34203pw.m50188a(3);
            this.f34203pw.m50199vf("no render express");
            interfaceC8934dt.mo29815vf(this.f34203pw);
        } else {
            nativeExpressView.setBackupListener(new InterfaceC10658t() { // from class: com.byazt.ga.a.3
                @Override // com.byazt.p762xc.InterfaceC10658t
                /* JADX INFO: renamed from: vf */
                public boolean mo34597vf(ViewGroup viewGroup, int i) {
                    try {
                        SplashExpressBackupView splashExpressBackupView = new SplashExpressBackupView(C7951a.this.f34132m);
                        C7951a c7951a = C7951a.this;
                        splashExpressBackupView.m34469vf(c7951a.f34222yz, c7951a.f34160a, (NativeExpressView) viewGroup);
                        if (splashExpressBackupView.getVideoController() instanceof C10493dt) {
                            C7951a.this.f34196n = (C10493dt) splashExpressBackupView.getVideoController();
                        }
                        splashExpressBackupView.setVideoAdListener(C7951a.this);
                        C7951a.this.m35392t();
                        TsView tsView = ((C7952vf) C7951a.this).f34213vf;
                        if (tsView == null) {
                            return true;
                        }
                        tsView.m29583vf();
                        return true;
                    } catch (Exception unused) {
                        return false;
                    }
                }
            });
            this.f34186ju = 3;
            this.f34128f.setExpressInteractionListener(new AbstractC7841vf() { // from class: com.byazt.ga.a.4
                @Override // com.byazt.p370fm.AbstractC7841vf
                /* JADX INFO: renamed from: vf */
                public void mo30497vf(View view, int i) {
                    C7951a.this.m35389g();
                    C7951a c7951a = C7951a.this;
                    C8567dt.m39446a(c7951a.f34204qa, c7951a.f34160a);
                    C7951a c7951a2 = C7951a.this;
                    C10079vf c10079vf = c7951a2.f34219y;
                    if (c10079vf != null) {
                        c10079vf.mo39217a(c7951a2);
                    }
                    C7951a.this.m35386a();
                    C7951a.this.mo35344w();
                }

                @Override // com.byazt.p370fm.AbstractC7841vf
                /* JADX INFO: renamed from: vf */
                public void mo30498vf(View view, final String str, int i) {
                    final Runnable runnable = new Runnable() { // from class: com.byazt.ga.a.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                C8826qa.m41125dt(MediationConstant.RIT_TYPE_SPLASH, "onRenderFail:" + str);
                                C7951a.this.f34203pw.m50188a(3);
                                C7951a.this.f34203pw.m50199vf("render splash express fail");
                                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                interfaceC8934dt.mo29815vf(C7951a.this.f34203pw);
                            } catch (Throwable th) {
                                C8826qa.m41139vf(th);
                            }
                        }
                    };
                    C7227i.m29644vf(new Runnable() { // from class: com.byazt.ga.a.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C8075y.m36205vf(runnable);
                        }
                    });
                }

                @Override // com.byazt.p370fm.AbstractC7841vf
                /* JADX INFO: renamed from: vf */
                public void mo30496vf(final View view, final float f, final float f2) {
                    C10710vf.m52546vf("Splash_FullLink", "CSJSplashExpressRender- onRenderSuccess");
                    final Runnable runnable = new Runnable() { // from class: com.byazt.ga.a.4.3
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                C10710vf.m52546vf("Splash_FullLink", "CSJSplashExpressRender- runOnUiThread - onRenderSuccess");
                                if (view != null && f > 0.0f && f2 > 0.0f) {
                                    C10256g c10256g = new C10256g(C7951a.this.f34205r.get(), C7951a.this);
                                    boolean zM34438ot = C7951a.this.f34128f.m34438ot();
                                    if (C7951a.this.f34128f != null && !zM34438ot) {
                                        ((C7952vf) C7951a.this).f34213vf.setComplianceBarVisibility(8);
                                    }
                                    c10256g.m50183vf(zM34438ot);
                                    C7951a.this.f34202po.set(zM34438ot ? 1 : 2);
                                    C7951a.this.f34215ww.set(true);
                                    C7951a c7951a = C7951a.this;
                                    ((C7952vf) c7951a).f34213vf.setExpressView(c7951a.f34128f);
                                    C7951a.this.f34135sh.set(true);
                                    if (C7951a.this.f34210td.get()) {
                                        C7951a c7951a2 = C7951a.this;
                                        c7951a2.m35338vf((WeakReference<ViewGroup>) c7951a2.f34136yq);
                                        C7951a.this.f34210td.set(false);
                                    }
                                    if (!C7951a.this.f34178g.get() && !zM34438ot && C7070dh.m27757vf(C7951a.this.f34160a)) {
                                        C7951a.this.m35326h();
                                    }
                                    interfaceC8934dt.mo29812a(c10256g);
                                    C7951a.this.f34127em.m40413vf(((C7952vf) C7951a.this).f34213vf.getEasyPlayableLayout(), C7951a.this.f34128f.getVideoContainer());
                                    C7951a.this.m35329l();
                                    return;
                                }
                                C7951a.this.f34203pw.m50188a(3);
                                C7951a.this.f34203pw.m50199vf("render splash view error");
                                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                interfaceC8934dt.mo29815vf(C7951a.this.f34203pw);
                            } catch (Throwable th) {
                                C8826qa.m41139vf(th);
                                C8826qa.m41125dt(MediationConstant.RIT_TYPE_SPLASH, "onRenderFail:" + th.getMessage());
                            }
                        }
                    };
                    C7227i.m29644vf(new Runnable() { // from class: com.byazt.ga.a.4.4
                        @Override // java.lang.Runnable
                        public void run() {
                            C8075y.m36205vf(runnable);
                        }
                    });
                }
            });
        }
    }

    @Override // com.byazt.p383ga.C7952vf, com.byazt.p649se.AbstractC9895a
    public void showSplashView(ViewGroup viewGroup) {
        m35398y();
        if (viewGroup == null) {
            C8826qa.m41125dt(MediationConstant.RIT_TYPE_SPLASH, "展示开屏的容器不能为空");
            return;
        }
        C7088k c7088k = this.f34160a;
        if (c7088k != null) {
            C9198a.m43287vf(c7088k.m28425vf());
        }
        m35328ju();
        WeakReference<ViewGroup> weakReference = new WeakReference<>(viewGroup);
        this.f34136yq = weakReference;
        if (this.f34215ww.get() && ((C7952vf) this).f34213vf != null) {
            m35338vf(weakReference);
        } else {
            this.f34210td.set(true);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m35339vf(JSONArray jSONArray, View view) {
        if (view == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", view.getClass().getSimpleName());
            jSONObject.put("id", view.getId());
            if (view instanceof ViewGroup) {
                JSONArray jSONArray2 = new JSONArray();
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m35339vf(jSONArray2, viewGroup.getChildAt(i));
                }
                jSONObject.put("children", jSONArray2);
            }
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35338vf(WeakReference<ViewGroup> weakReference) {
        ViewGroup viewGroup;
        if (weakReference == null || (viewGroup = weakReference.get()) == null) {
            return;
        }
        if (((C7952vf) this).f34213vf.getParent() != null) {
            ((ViewGroup) ((C7952vf) this).f34213vf.getParent()).removeView(((C7952vf) this).f34213vf);
        }
        try {
            viewGroup.addView(((C7952vf) this).f34213vf);
        } catch (Exception e) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                m35339vf(jSONArray, ((C7952vf) this).f34213vf);
                jSONObject.put(ProtocolConst.KEY_ROOT, jSONArray);
                C8826qa.m41125dt(MediationConstant.RIT_TYPE_SPLASH, "showTsView.addView:" + e.getMessage());
                C10944h.m53426vf().m53489vf("splash_add_view_error", jSONObject, e);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m35329l() {
        final C7066d c7066dM28373rp = this.f34160a.m28373rp();
        if (c7066dM28373rp == null || ((C7952vf) this).f34213vf == null) {
            return;
        }
        if ((this.f34202po.get() != 1 || c7066dM28373rp.m27689cz() == 1) && c7066dM28373rp.m27713qa() > 0.0f) {
            ((C7952vf) this).f34213vf.postDelayed(new Runnable() { // from class: com.byazt.ga.a.5
                @Override // java.lang.Runnable
                public void run() {
                    int iM27712pw;
                    View rootView = ((C7952vf) C7951a.this).f34213vf.getRootView();
                    if (rootView instanceof FrameLayout) {
                        ViewGroup viewGroup = (ViewGroup) rootView;
                        int height = ((C7952vf) C7951a.this).f34213vf.getHeight();
                        int iM54292y = C11112ab.m54292y(C7951a.this.f34132m);
                        if (c7066dM28373rp.m27713qa() >= 1.0f) {
                            float f = iM54292y;
                            if (height <= c7066dM28373rp.m27713qa() * f && !C7951a.this.f34223z) {
                                if (c7066dM28373rp.m27687c() == 1) {
                                    iM27712pw = iM54292y - height;
                                } else {
                                    iM27712pw = c7066dM28373rp.m27712pw() > 0.0f ? (int) (f * c7066dM28373rp.m27712pw()) : 0;
                                }
                                C7951a.this.f34129if = new SlideInterceptView(C7951a.this.f34132m, c7066dM28373rp, C7951a.this.f34133o);
                                if (iM27712pw <= 0) {
                                    iM27712pw = -1;
                                }
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, iM27712pw);
                                layoutParams.gravity = 80;
                                viewGroup.addView(C7951a.this.f34129if, layoutParams);
                            }
                        }
                    }
                }
            }, c7066dM28373rp.m27710ot());
        }
    }

    @Override // com.byazt.p383ga.C7952vf
    /* JADX INFO: renamed from: w */
    public void mo35344w() {
        try {
            SlideInterceptView slideInterceptView = this.f34129if;
            if (slideInterceptView == null) {
                return;
            }
            slideInterceptView.m35317vf();
            if (((ViewGroup) this.f34129if.getParent()) == null) {
                return;
            }
            this.f34129if.post(new Runnable() { // from class: com.byazt.ga.a.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ViewGroup viewGroup = (ViewGroup) C7951a.this.f34129if.getParent();
                        if (viewGroup == null) {
                            return;
                        }
                        viewGroup.removeView(C7951a.this.f34129if);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.p383ga.C7952vf, com.byazt.p649se.AbstractC9895a
    public View getSplashView() {
        if (this.f34217xj == -1) {
            this.f34217xj = 0;
        }
        C7088k c7088k = this.f34160a;
        if (c7088k != null) {
            C9198a.m43287vf(c7088k.m28425vf());
        }
        return ((C7952vf) this).f34213vf;
    }

    public void renderExpressAd() {
        NativeExpressView nativeExpressView = this.f34128f;
        if (nativeExpressView == null) {
            return;
        }
        nativeExpressView.m34450y(this.f34134oi);
        this.f34128f.m34439qa();
    }

    @Override // com.byazt.p383ga.C7952vf.a
    public void onShow() {
        C7088k c7088k = this.f34160a;
        if (c7088k == null || this.f34211tn == null) {
            return;
        }
        if (C7084if.m28061vf(c7088k) == 2) {
            if (this.f34135sh.get()) {
                NativeExpressView nativeExpressView = this.f34128f;
                if (nativeExpressView != null) {
                    nativeExpressView.m34436lg();
                    C7843ww.m34633vf(this.f34211tn, this.f34160a, this.f34128f);
                }
                this.f34211tn.put("splash_show_type", 3);
            }
        } else if (!this.f34193mg) {
            this.f34211tn.put("splash_show_type", 0);
        } else {
            if (TextUtils.isEmpty(C7104ox.m28725vf(this.f34160a))) {
                this.f34211tn.put("splash_show_type", 2);
            }
            this.f34211tn.put("splash_show_type", 1);
        }
        m35336vf(this.f34160a);
    }

    /* JADX INFO: renamed from: vf */
    private void m35336vf(C7088k c7088k) {
        if (this.f34128f == null || c7088k == null) {
            return;
        }
        Context context = this.f34132m;
        String str = this.f34126bp;
        this.f34130jr = new C7842w(context, c7088k, str, C11136po.m54487dt(str));
        this.f34130jr.m48341vf(this.f34128f);
        ((C9957vf) this.f34130jr.m48344vf(C9957vf.class)).m48087vf(this.f34208t);
        ((C8154vf) this.f34130jr.m48344vf(C8154vf.class)).m36853vf(this.f34177fo);
        this.f34128f.setClickListener(this.f34130jr);
        Context context2 = this.f34132m;
        String str2 = this.f34126bp;
        this.f34125b = new C7828i(context2, c7088k, str2, C11136po.m54487dt(str2));
        ((C9957vf) this.f34125b.m48344vf(C9957vf.class)).m48090vf(this);
        this.f34125b.m48341vf(this.f34128f);
        ((C9957vf) this.f34125b.m48344vf(C9957vf.class)).m48087vf(this.f34208t);
        ((C8154vf) this.f34125b.m48344vf(C8154vf.class)).m36853vf(this.f34177fo);
        this.f34128f.setClickCreativeListener(this.f34125b);
        if (this.f34208t != null) {
            this.f34208t.mo41818vf(this);
        }
    }

    @Override // com.byazt.p383ga.C7952vf
    public void bindDownloadAdapterToClickListener(InterfaceC8941t interfaceC8941t) {
        super.bindDownloadAdapterToClickListener(interfaceC8941t);
        if (this.f34130jr != null) {
            ((C9957vf) this.f34130jr.m48344vf(C9957vf.class)).m48087vf(interfaceC8941t);
        }
        if (this.f34125b != null) {
            ((C9957vf) this.f34125b.m48344vf(C9957vf.class)).m48087vf(interfaceC8941t);
        }
        if (this.f34208t != null) {
            this.f34208t.mo41818vf(this);
        }
    }

    @Override // com.byazt.p386gf.C7966vf.vf
    public C7966vf getVideoModel() {
        NativeExpressView nativeExpressView;
        C7966vf c7966vf = new C7966vf();
        InterfaceC8551t videoController = this.f34196n;
        if (videoController == null && (nativeExpressView = this.f34128f) != null) {
            videoController = nativeExpressView.getVideoController();
        }
        if (videoController != null) {
            c7966vf.f34338mj = videoController.mo33219z();
            c7966vf.f34340vf = videoController.mo33182c();
            c7966vf.f34342y = videoController.mo33206tn();
        }
        return c7966vf;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.dt
    public void onVideoError(int i, int i2) {
        this.f34201p = false;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoComplete() {
        C6965a.m26589t(getLifecycleId(), 1);
        this.f34201p = false;
        C8567dt.m39446a(this.f34204qa, this.f34160a);
        C10079vf c10079vf = this.f34219y;
        if (c10079vf != null) {
            this.f34223z = true;
            c10079vf.mo39219vf(this, 4);
            m35397vf(false);
        }
        m35390i();
    }

    @Override // com.byazt.p383ga.C7952vf, com.byazt.bhf.TsView.InterfaceC7222vf
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NativeExpressView nativeExpressView = this.f34128f;
        if (nativeExpressView != null) {
            nativeExpressView.mo34384l();
        }
        this.f34128f = null;
        this.f34194mj = null;
        this.f34214w = null;
        Map<String, Object> map = this.f34177fo;
        if (map != null) {
            map.clear();
        }
        C8720i c8720i = this.f34127em;
        if (c8720i != null) {
            c8720i.m40411a();
        }
        mo35344w();
        m35397vf(false);
        m35390i();
    }

    /* JADX INFO: renamed from: ju */
    private void m35328ju() {
        if (this.f34217xj > 0) {
            return;
        }
        if (this.f34206s == 1) {
            this.f34217xj = 1;
        } else {
            this.f34217xj = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m35326h() {
        NativeExpressView nativeExpressView = this.f34128f;
        if (nativeExpressView == null) {
            return;
        }
        nativeExpressView.m34442vf(this.f34189l, 0);
        this.f34128f.setDynamicSkipListener(new InterfaceC9586t() { // from class: com.byazt.ga.a.7
            @Override // com.byazt.qhs.InterfaceC9586t
            /* JADX INFO: renamed from: vf */
            public void mo35345vf() {
                C7951a.this.m35394vf();
            }
        });
        ((C7952vf) this).f34213vf.m29581a();
        C9584a c9584a = new C9584a();
        this.f34161ab = c9584a;
        c9584a.m45959vf(this.f34189l);
        this.f34161ab.m45960vf(new C9584a.vf() { // from class: com.byazt.ga.a.8
            @Override // com.byazt.qhs.C9584a.vf
            /* JADX INFO: renamed from: vf */
            public void mo35346vf() {
                C7951a.this.m35388dt();
            }

            @Override // com.byazt.qhs.C9584a.vf
            /* JADX INFO: renamed from: vf */
            public void mo35347vf(int i) {
                if (C7951a.this.f34128f != null) {
                    C7951a.this.f34128f.m34442vf(C7951a.this.f34189l, i);
                }
            }
        });
        if (this.f34176fj.get()) {
            this.f34161ab.m45957a();
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6965a.m26589t(getLifecycleId(), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lg */
    public void m35330lg() {
        this.f34127em = new C8720i(this.f34160a, new AbstractC8724vf() { // from class: com.byazt.ga.a.9
            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: a */
            public int mo30474a() {
                return 0;
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: a */
            public void mo30475a(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: dt */
            public void mo30476dt() {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: dt */
            public void mo30477dt(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: i */
            public void mo30480i() {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            public void setPauseFromExpressView(boolean z) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: t */
            public int mo30483t() {
                return 0;
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: t */
            public void mo30484t(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public long mo30485vf() {
                return 0L;
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30486vf(float f) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30488vf(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30489vf(int i, String str) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30490vf(C7088k c7088k) {
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34593vf(View view) {
                C7951a.this.m35389g();
                C7951a c7951a = C7951a.this;
                C10079vf c10079vf = c7951a.f34219y;
                if (c10079vf != null) {
                    c10079vf.mo39217a(c7951a);
                }
                C7088k c7088k = C7951a.this.f34160a;
                C8723t.m40420a(c7088k, C7114td.m28838mj(c7088k), true, null);
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34595vf(View view, int i, InterfaceC8047t interfaceC8047t, C7097mq c7097mq) {
                if (C7951a.this.f34128f != null) {
                    C7951a.this.f34128f.mo30416vf(view, i, interfaceC8047t, -1);
                }
                C8723t.m40428vf(C7951a.this.f34160a, (AbstractC7087ju) c7097mq, false, (JSONObject) null, interfaceC8047t instanceof C7072e ? ((C7072e) interfaceC8047t).m27781vf().optBoolean("isLottieInternalClick", false) : false);
                C7951a.this.mo35344w();
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34594vf(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
                if (C7951a.this.f34128f != null) {
                    C7951a.this.f34128f.mo30416vf(view, i, interfaceC8047t, i2);
                }
                C7951a.this.mo35344w();
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34596vf(ViewGroup viewGroup) {
                if (C7114td.m28843y(C7951a.this.f34160a).m28612z()) {
                    TextView textView = new TextView(C7951a.this.f34132m);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    textView.setTextSize(1, 20.0f);
                    int iM54256t = C11112ab.m54256t(C9390c.getContext(), 80.0f);
                    textView.setText("跳转至详情页或第三方应用");
                    layoutParams.bottomMargin = iM54256t;
                    int i = iM54256t / 3;
                    layoutParams.leftMargin = i;
                    layoutParams.rightMargin = i;
                    layoutParams.gravity = 81;
                    textView.setTextColor(-1);
                    int i2 = iM54256t / 6;
                    textView.setPadding(0, i2, 0, i2);
                    textView.setGravity(17);
                    textView.setLayoutParams(layoutParams);
                    textView.setClickable(true);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ga.a.9.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (C7951a.this.f34128f != null) {
                                C7951a.this.f34128f.mo30416vf(view, 2, new C7072e.vf().m27821vf(), -1);
                            }
                        }
                    });
                    textView.bringToFront();
                    viewGroup.addView(textView);
                }
            }
        });
    }
}
