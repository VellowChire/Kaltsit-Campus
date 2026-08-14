package com.byazt.p677ti;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.hqs.C8151vf;
import com.byazt.kmn.C8661a;
import com.byazt.nqo.C9198a;
import com.byazt.p256af.C6965a;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7118vf;
import com.byazt.p278bf.C7178y;
import com.byazt.p334dt.C7555a;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.AbstractC7819a;
import com.byazt.p370fm.AbstractC7841vf;
import com.byazt.p370fm.C7828i;
import com.byazt.p370fm.C7842w;
import com.byazt.p370fm.C7843ww;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p377fu.C7887t;
import com.byazt.p396gr.C8052t;
import com.byazt.p399gv.C8075y;
import com.byazt.p419hr.C8153t;
import com.byazt.p443ip.C8391vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8570i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p568on.C9321a;
import com.byazt.p568on.C9323vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.EmptyView;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p730vw.C10373a;
import com.byazt.p730vw.C10375vf;
import com.byazt.p744wk.C10465vf;
import com.byazt.p762xc.InterfaceC10658t;
import com.byazt.p817zn.C11130mg;
import com.byazt.p817zn.C11147xj;
import com.byazt.wmo.C10478vf;
import com.byazt.xft.C10707dt;
import com.byazt.zjs.C11075t;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ti.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 468, 63})
public class C10120a extends AbstractC7819a implements InterfaceC9804fj.vf {
    public static final String TAG = "TTBannerExpressAd";

    /* JADX INFO: renamed from: a */
    public final Context f45618a;

    /* JADX INFO: renamed from: dt */
    public C7762a f45622dt;

    /* JADX INFO: renamed from: e */
    public C7842w f45623e;

    /* JADX INFO: renamed from: fo */
    public InterfaceC8941t f45624fo;

    /* JADX INFO: renamed from: h */
    public C8151vf f45625h;

    /* JADX INFO: renamed from: i */
    public AbstractC7841vf f45626i;

    /* JADX INFO: renamed from: ju */
    public int f45628ju;

    /* JADX INFO: renamed from: l */
    public HandlerC8813gn f45629l;

    /* JADX INFO: renamed from: mj */
    public WeakReference<BannerExpressBackupView> f45631mj;

    /* JADX INFO: renamed from: p */
    public volatile View f45633p;

    /* JADX INFO: renamed from: pw */
    public C7828i f45634pw;

    /* JADX INFO: renamed from: t */
    public C7088k f45636t;

    /* JADX INFO: renamed from: td */
    public boolean f45637td;

    /* JADX INFO: renamed from: vf */
    public C10122vf f45639vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC8942vf f45640w;

    /* JADX INFO: renamed from: ww */
    public NativeExpressView f45641ww;

    /* JADX INFO: renamed from: z */
    public C7555a f45642z;

    /* JADX INFO: renamed from: lg */
    public String f45630lg = C7555a.AD_TAG_BANNER;

    /* JADX INFO: renamed from: qa */
    public final Queue<Long> f45635qa = new LinkedList();

    /* JADX INFO: renamed from: cz */
    public Double f45621cz = null;

    /* JADX INFO: renamed from: jq */
    public boolean f45627jq = false;

    /* JADX INFO: renamed from: tn */
    public boolean f45638tn = false;

    /* JADX INFO: renamed from: c */
    public AtomicBoolean f45619c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ot */
    public AtomicBoolean f45632ot = new AtomicBoolean(false);

    /* JADX INFO: renamed from: cp */
    public AtomicBoolean f45620cp = new AtomicBoolean(false);

    @Override // com.byazt.p649se.AbstractC9899h
    public void registerClickableRects(JSONObject jSONObject) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void unRegisterRects() {
    }

    public C10120a(Context context, C7088k c7088k, C7762a c7762a) {
        this.f45637td = false;
        this.f45618a = context;
        this.f45636t = c7088k;
        this.f45622dt = c7762a;
        boolean z = true;
        C6965a.m26591vf(c7088k, c7762a, 1, getLifecycleId());
        boolean zM52253el = C9390c.m44357a().m52253el();
        if (!C9390c.m44357a().m52221ay() && !zM52253el) {
            z = false;
        }
        this.f45637td = z;
        mo49297vf(context, c7088k, c7762a);
        m49298vf(this.f45639vf.getCurView(), this.f45636t, false);
    }

    /* JADX INFO: renamed from: vf */
    public void mo49297vf(Context context, C7088k c7088k, C7762a c7762a) {
        if (context == null) {
            return;
        }
        this.f45639vf = new C10122vf(context, c7088k, c7762a);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public View getExpressAdView() {
        C10707dt.m52517vf().m52520vf(this.f45636t).m52519vf(1);
        C9198a.m43287vf(this.f45636t.m28425vf());
        return this.f45639vf;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public int getImageMode() {
        C7088k c7088k = this.f45636t;
        if (c7088k == null) {
            return -1;
        }
        return c7088k.m28539zc();
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public AbstractC9896dt getDislikeInfo() {
        C7088k c7088k = this.f45636t;
        if (c7088k == null || c7088k.m28319nn() == null) {
            return null;
        }
        this.f45636t.m28319nn().m44037a(this.f45630lg);
        return new C9323vf(this.f45636t.m28319nn());
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setExpressInteractionListener(C10373a c10373a) {
        AbstractC7841vf abstractC7841vfM34609vf = AbstractC7841vf.m34609vf(this, c10373a);
        this.f45626i = abstractC7841vfM34609vf;
        this.f45639vf.setExpressInteractionListener(abstractC7841vfM34609vf);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setExpressInteractionListener(C10375vf c10375vf) {
        AbstractC7841vf abstractC7841vfM34610vf = AbstractC7841vf.m34610vf((AbstractC9899h) this, c10375vf);
        this.f45626i = abstractC7841vfM34610vf;
        this.f45639vf.setExpressInteractionListener(abstractC7841vfM34610vf);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setDownloadListener(C11075t c11075t) {
        InterfaceC8942vf interfaceC8942vfM41824vf = InterfaceC8942vf.vf.m41824vf(c11075t);
        this.f45640w = interfaceC8942vfM41824vf;
        AbstractC7819a.vf vfVar = this.f33435y;
        if (vfVar != null) {
            vfVar.m34474vf(interfaceC8942vfM41824vf);
        }
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public int getInteractionType() {
        C7088k c7088k = this.f45636t;
        if (c7088k == null) {
            return -1;
        }
        return c7088k.mo28209g();
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void render() {
        C7555a c7555a = this.f45642z;
        if (c7555a != null) {
            c7555a.setMonitorView(this.f45639vf);
        }
        this.f45639vf.mo49259i();
        C10707dt.m52517vf().m52520vf(this.f45636t).m52519vf(1);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void destroy() {
        super.destroy();
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.ti.a.1
            @Override // java.lang.Runnable
            public void run() {
                C10122vf c10122vf = C10120a.this.f45639vf;
                if (c10122vf != null) {
                    c10122vf.mo49258dt();
                }
            }
        });
        HandlerC8813gn handlerC8813gn = this.f45629l;
        if (handlerC8813gn != null) {
            handlerC8813gn.removeCallbacksAndMessages(null);
            this.f45629l = null;
        }
        C7088k c7088k = this.f45636t;
        C11147xj.m54689a(c7088k != null ? c7088k.m28315n() : 0);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setDislikeCallback(Activity activity, final C8151vf c8151vf) {
        if (c8151vf == null || activity == null) {
            return;
        }
        C8151vf c8151vf2 = new C8151vf(null) { // from class: com.byazt.ti.a.2
            @Override // com.byazt.hqs.C8151vf
            /* JADX INFO: renamed from: a */
            public void mo31607a() {
                c8151vf.mo31607a();
            }

            @Override // com.byazt.hqs.C8151vf
            /* JADX INFO: renamed from: vf */
            public void mo31585vf(int i, String str, boolean z) {
                C6965a.m26589t(C10120a.this.getLifecycleId(), 1);
                c8151vf.mo31585vf(i, str, z);
            }

            @Override // com.byazt.hqs.C8151vf
            /* JADX INFO: renamed from: vf */
            public void mo31608vf() {
                c8151vf.mo31608vf();
            }
        };
        this.f45625h = c8151vf2;
        m49285vf(activity, c8151vf2);
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void uploadDislikeEvent(String str) {
        C8567dt.m39449a(this.f45636t, str);
    }

    @Override // com.byazt.p370fm.AbstractC7819a
    /* JADX INFO: renamed from: vf */
    public void mo34472vf(Dialog dialog) {
        if (dialog == null) {
            C8826qa.m41126t("dialog is null, please check");
            return;
        }
        C10122vf c10122vf = this.f45639vf;
        if (c10122vf == null || c10122vf.getCurView() == null) {
            return;
        }
        this.f45639vf.getCurView().setOuterDislike(dialog);
    }

    @Override // com.byazt.p370fm.AbstractC7819a
    public C7088k getMaterialMeta() {
        return this.f45636t;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        if (this.f45642z == null) {
            m49285vf(activity, (C8151vf) null);
        }
        return this.f45642z;
    }

    /* JADX INFO: renamed from: vf */
    private void m49285vf(Activity activity, C8151vf c8151vf) {
        if (this.f45642z == null) {
            C7555a c7555a = new C7555a(activity, this.f45636t.m28319nn(), this.f45630lg, false, C8661a.m40081vf());
            this.f45642z = c7555a;
            C7887t.m34887vf(activity, this.f45636t, c7555a);
        }
        C7555a c7555a2 = this.f45642z;
        if (c7555a2 != null) {
            c7555a2.setMonitorView(this.f45639vf);
        }
        this.f45642z.setDislikeInteractionCallback(c8151vf);
        C10122vf c10122vf = this.f45639vf;
        if (c10122vf == null || c10122vf.getCurView() == null) {
            return;
        }
        this.f45639vf.getCurView().setDislike(this.f45642z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49284vf() {
        if (this.f45636t.mo28209g() == 4) {
            C8075y.m36204vf(new AbstractRunnableC10183mj("banner_express_register_download") { // from class: com.byazt.ti.a.3
                @Override // java.lang.Runnable
                public void run() {
                    if (C10120a.this.f45636t.mo28209g() == 4) {
                        C10120a c10120a = C10120a.this;
                        c10120a.f45624fo = C7178y.m29416vf(c10120a.f45618a, c10120a.f45636t, c10120a.f45630lg);
                        C10120a.this.f45624fo.mo41805a();
                        C10120a c10120a2 = C10120a.this;
                        if (c10120a2.f45618a instanceof Activity) {
                            c10120a2.f45624fo.mo41816vf((Activity) C10120a.this.f45618a, false);
                        }
                        if (C10120a.this.f45623e != null) {
                            ((C9957vf) C10120a.this.f45623e.m48344vf(C9957vf.class)).m48087vf(C10120a.this.f45624fo);
                        }
                        if (C10120a.this.f45634pw != null) {
                            ((C9957vf) C10120a.this.f45634pw.m48344vf(C9957vf.class)).m48087vf(C10120a.this.f45624fo);
                        }
                        C10120a c10120a3 = C10120a.this;
                        c10120a3.m49288vf(c10120a3.f45624fo, C10120a.this.f45641ww);
                        C10120a.this.f45624fo.mo41813vf();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49264a() {
        HandlerC8813gn handlerC8813gn;
        if (this.f45633p == null || !this.f45633p.isShown() || (handlerC8813gn = this.f45629l) == null) {
            return;
        }
        handlerC8813gn.removeCallbacksAndMessages(null);
        this.f45629l.sendEmptyMessageDelayed(112201, this.f45628ju);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m49278t() {
        HandlerC8813gn handlerC8813gn = this.f45629l;
        if (handlerC8813gn != null) {
            handlerC8813gn.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49286vf(C7088k c7088k) {
        if (this.f45639vf.getNextView() == null || !this.f45639vf.mo49257a()) {
            return;
        }
        m49287vf(this.f45639vf.getNextView(), c7088k.m28319nn());
        this.f45620cp.set(false);
        m49298vf(this.f45639vf.getNextView(), c7088k, true);
    }

    /* JADX INFO: renamed from: vf */
    private void m49287vf(NativeExpressView nativeExpressView, C9321a c9321a) {
        if (c9321a == null) {
            return;
        }
        if (this.f45625h != null) {
            this.f45642z.resetData(c9321a);
            if (nativeExpressView != null) {
                nativeExpressView.setDislike(this.f45642z);
            }
        }
        if (this.f33433g != null) {
            m34473vf(c9321a);
            if (nativeExpressView != null) {
                nativeExpressView.setOuterDislike(this.f33433g);
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: vf */
    public void m49298vf(final NativeExpressView nativeExpressView, final C7088k c7088k, boolean z) {
        if (nativeExpressView == null || c7088k == null) {
            return;
        }
        this.f45641ww = nativeExpressView;
        C7088k c7088k2 = this.f45636t;
        if (c7088k2 != null) {
            C11147xj.m54689a(c7088k2.m28315n());
        }
        this.f45636t = c7088k;
        nativeExpressView.setBackupListener(new InterfaceC10658t() { // from class: com.byazt.ti.a.4
            @Override // com.byazt.p762xc.InterfaceC10658t
            /* JADX INFO: renamed from: vf */
            public boolean mo34597vf(ViewGroup viewGroup, int i) {
                try {
                    ((NativeExpressView) viewGroup).m34441tn();
                    BannerExpressBackupView bannerExpressBackupView = new BannerExpressBackupView(viewGroup.getContext());
                    C10120a c10120a = C10120a.this;
                    bannerExpressBackupView.m49256vf(c10120a.f45636t, (NativeExpressView) viewGroup, c10120a.f45624fo);
                    bannerExpressBackupView.setDislikeInner(C10120a.this.f45642z);
                    bannerExpressBackupView.setDislikeOuter(C10120a.this.f33433g);
                    C10120a c10120a2 = C10120a.this;
                    if (c10120a2.f45636t != null) {
                        c10120a2.m34473vf(c7088k.m28319nn());
                    }
                    C10120a.this.f45631mj = new WeakReference<>(bannerExpressBackupView);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        C8567dt.m39479vf(c7088k);
        EmptyView emptyViewM49280vf = m49280vf(nativeExpressView);
        if (emptyViewM49280vf == null) {
            EmptyView emptyView = new EmptyView(this.f45618a, nativeExpressView, c7088k.m28481vz());
            emptyView.setAdType(1);
            emptyView.m44346vf(this.f45636t, this.f45630lg);
            nativeExpressView.addView(emptyView);
            emptyViewM49280vf = emptyView;
        }
        this.f45633p = emptyViewM49280vf;
        emptyViewM49280vf.setCallback(new EmptyView.InterfaceC9386vf() { // from class: com.byazt.ti.a.5
            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29630vf(boolean z2) {
                String unused = C10120a.this.f45630lg;
                if (C10120a.this.f45624fo != null) {
                    if (z2) {
                        C10120a.this.f45624fo.mo41805a();
                    } else {
                        InterfaceC8941t unused2 = C10120a.this.f45624fo;
                    }
                }
                if (z2) {
                    C10120a.this.m49264a();
                } else {
                    C10120a.this.m49278t();
                }
                C10120a.this.m49293vf(z2, c7088k);
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29628vf() {
                C10120a.this.m49284vf();
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: a */
            public void mo29627a() {
                if (C10120a.this.f45624fo != null) {
                    C10120a.this.f45624fo.mo41811t();
                }
                C10120a.this.m49265a(c7088k);
                C10120a.this.f45619c.set(false);
                C10120a.this.f45632ot.set(false);
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29629vf(View view, Map<String, Object> map) {
                if (C10120a.this.f45635qa != null) {
                    C10120a.this.f45635qa.offer(Long.valueOf(SystemClock.elapsedRealtime()));
                }
                Map mapM49282vf = C10120a.this.m49282vf(nativeExpressView, c7088k);
                if (map != null && map.containsKey("show_send_type")) {
                    mapM49282vf.put("show_send_type", map.get("show_send_type"));
                }
                mapM49282vf.put("is_repeat", Boolean.valueOf(C10120a.this.f45620cp.get()));
                C10120a.this.f45619c.set(true);
                if (!C10120a.this.f45632ot.get()) {
                    C10120a.this.f45632ot.set(true);
                    C8567dt.m39500vf(c7088k, C10120a.this.f45630lg, (Map<String, Object>) mapM49282vf, C10120a.this.f45621cz);
                    C8391vf.m38418vf().m38421dt();
                    C7088k c7088k3 = c7088k;
                    C11147xj.m54692vf(c7088k3 != null ? c7088k3.m28315n() : 0);
                }
                boolean zM52298j = C9390c.m44357a().m52298j();
                boolean andSet = C10120a.this.f45620cp.getAndSet(true);
                AbstractC7841vf abstractC7841vf = C10120a.this.f45626i;
                if (abstractC7841vf != null && (!andSet || zM52298j)) {
                    abstractC7841vf.mo30495a(view, c7088k.mo28209g());
                    if (c7088k.m28497ww() && c7088k.mo28227h() != null) {
                        C10478vf.m51089vf().m51090vf(C10120a.this.f45618a, c7088k.mo28227h().m27665a());
                    }
                }
                if (!andSet) {
                    if (view == null) {
                        view = nativeExpressView;
                    }
                    C9198a.m43285vf(c7088k, C10120a.this.f45630lg, view, c7088k.m28542zq());
                }
                C10120a.this.m49264a();
                C10122vf c10122vf = C10120a.this.f45639vf;
                if (c10122vf == null || c10122vf.getCurView() == null) {
                    return;
                }
                C10120a.this.f45639vf.getCurView().m34434cz();
                C10120a.this.f45639vf.getCurView().m34436lg();
            }
        });
        C7842w c7842w = new C7842w(this.f45618a, c7088k, this.f45630lg, 2);
        this.f45623e = c7842w;
        final C8153t c8153t = (C8153t) c7842w.m48344vf(C8153t.class);
        final EmptyView emptyView2 = emptyViewM49280vf;
        c8153t.m36837vf(new C8153t.vf() { // from class: com.byazt.ti.a.6
            @Override // com.byazt.p419hr.C8153t.vf
            /* JADX INFO: renamed from: vf */
            public boolean mo34598vf() {
                c8153t.m36838vf(emptyView2);
                c8153t.m36841vf(C10120a.this.m49282vf(nativeExpressView, c7088k));
                c8153t.m36840vf(C10120a.this.f45630lg);
                c8153t.m36839vf(C10120a.this.f45621cz);
                return C10120a.this.f45619c.get();
            }
        });
        this.f45623e.m48341vf(nativeExpressView);
        ((C9957vf) this.f45623e.m48344vf(C9957vf.class)).m48090vf(this);
        nativeExpressView.setClickListener(this.f45623e);
        C7828i c7828i = new C7828i(this.f45618a, c7088k, this.f45630lg, 2);
        this.f45634pw = c7828i;
        final C8153t c8153t2 = (C8153t) c7828i.m48344vf(C8153t.class);
        c8153t2.m36837vf(new C8153t.vf() { // from class: com.byazt.ti.a.7
            @Override // com.byazt.p419hr.C8153t.vf
            /* JADX INFO: renamed from: vf */
            public boolean mo34598vf() {
                c8153t2.m36838vf(emptyView2);
                c8153t2.m36841vf(C10120a.this.m49282vf(nativeExpressView, c7088k));
                c8153t2.m36840vf(C10120a.this.f45630lg);
                c8153t2.m36839vf(C10120a.this.f45621cz);
                return C10120a.this.f45619c.get();
            }
        });
        this.f45634pw.m48341vf(nativeExpressView);
        ((C9957vf) this.f45634pw.m48344vf(C9957vf.class)).m48090vf(this);
        nativeExpressView.setClickCreativeListener(this.f45634pw);
        if (!this.f45637td) {
            emptyViewM49280vf.setNeedCheckingShow(true);
        }
        if (z) {
            m49284vf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m49282vf(NativeExpressView nativeExpressView, C7088k c7088k) {
        HashMap map = new HashMap();
        C7843ww.m34633vf(map, this.f45636t, nativeExpressView);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49288vf(InterfaceC8941t interfaceC8941t, NativeExpressView nativeExpressView) {
        String strMo28171dt;
        if (interfaceC8941t == null || nativeExpressView == null) {
            return;
        }
        C7088k c7088k = this.f45636t;
        if (c7088k == null) {
            strMo28171dt = "";
        } else {
            strMo28171dt = c7088k.mo28171dt();
        }
        AbstractC7819a.vf vfVar = new AbstractC7819a.vf(this.f45640w, strMo28171dt);
        this.f33435y = vfVar;
        interfaceC8941t.mo41819vf(vfVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49265a(C7088k c7088k) {
        Queue<Long> queue = this.f45635qa;
        if (queue == null || queue.size() <= 0 || c7088k == null) {
            return;
        }
        try {
            long jLongValue = this.f45635qa.poll().longValue();
            if (jLongValue > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(SystemClock.elapsedRealtime() - jLongValue);
                String string = sb.toString();
                C8570i c8570i = new C8570i(this.f45636t, this.f45630lg);
                c8570i.m39583vf(1.0f);
                C8567dt.m39507vf(string, c7088k, this.f45630lg, 15, c8570i.m39582a());
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49293vf(boolean z, C7088k c7088k) {
        Queue<Long> queue = this.f45635qa;
        if (queue == null) {
            return;
        }
        try {
            if (z) {
                queue.offer(Long.valueOf(SystemClock.elapsedRealtime()));
                return;
            }
            if (queue.size() > 0) {
                long jLongValue = this.f45635qa.poll().longValue();
                StringBuilder sb = new StringBuilder();
                sb.append(SystemClock.elapsedRealtime() - jLongValue);
                String string = sb.toString();
                C8570i c8570i = new C8570i(this.f45636t, this.f45630lg);
                c8570i.m39583vf(1.0f);
                C8567dt.m39507vf(string, c7088k, this.f45630lg, 13, c8570i.m39582a());
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private EmptyView m49280vf(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            try {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof EmptyView) {
                    return (EmptyView) childAt;
                }
            } catch (Throwable unused) {
            }
            return null;
        }
        return null;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public Map<String, Object> getMediaExtraInfo() {
        C7088k c7088k = this.f45636t;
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
        C7088k c7088k = this.f45636t;
        if (c7088k != null) {
            return c7088k.m28347pw();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e A[PHI: r0
  0x001e: PHI (r0v7 int) = (r0v4 int), (r0v5 int) binds: [B:5:0x001c, B:8:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSlideIntervalTime(int i) {
        if (i <= 0) {
            return;
        }
        this.f45630lg = C7555a.AD_TAG_EXPRESS_BANNER;
        m49298vf(this.f45639vf.getCurView(), this.f45636t, false);
        this.f45639vf.setDuration(1000);
        int i2 = 30000;
        if (i < 30000) {
            i = i2;
        } else {
            i2 = 120000;
            if (i > 120000) {
            }
        }
        this.f45628ju = i;
        this.f45629l = new HandlerC8813gn(Looper.getMainLooper(), this);
    }

    /* JADX INFO: renamed from: dt */
    private void m49268dt() {
        C7101oi c7101oi = new C7101oi();
        c7101oi.f29439mj = 2;
        C9390c.m44358vf().mo44458vf(this.f45622dt, c7101oi, 1, new C10465vf(new InterfaceC9408p.a() { // from class: com.byazt.ti.a.8
            @Override // com.byazt.p575oy.InterfaceC9408p.a
            /* JADX INFO: renamed from: vf */
            public void mo38803vf(int i, String str, C7058a c7058a) {
                C10120a.this.m49264a();
            }

            @Override // com.byazt.p575oy.InterfaceC9408p.a
            /* JADX INFO: renamed from: vf */
            public void mo38804vf(C7118vf c7118vf, C7058a c7058a) {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(c7118vf.m28914a());
                if (copyOnWriteArrayList.isEmpty()) {
                    C10120a.this.m49264a();
                    return;
                }
                C7088k c7088k = (C7088k) copyOnWriteArrayList.get(0);
                C10120a c10120a = C10120a.this;
                c10120a.f45639vf.mo49262vf(c7088k, c10120a.f45622dt);
                C10120a.this.m49286vf(c7088k);
                C10120a.this.f45639vf.mo49260t();
            }
        }));
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what == 112201 && this.f45633p != null && this.f45633p.isShown()) {
            m49268dt();
        }
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
        if (this.f45627jq) {
            return;
        }
        C11130mg.m54433vf(this.f45636t, d);
        this.f45627jq = true;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
        if (this.f45638tn) {
            return;
        }
        C11130mg.m54434vf(this.f45636t, d, str, str2);
        this.f45638tn = true;
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
        this.f45621cz = d;
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6965a.m26589t(getLifecycleId(), 3);
    }
}
