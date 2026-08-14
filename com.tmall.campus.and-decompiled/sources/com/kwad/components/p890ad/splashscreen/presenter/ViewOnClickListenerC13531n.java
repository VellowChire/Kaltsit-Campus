package com.kwad.components.p890ad.splashscreen.presenter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.SystemClock;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.webview.tachikoma.p1046e.C14164a;
import com.kwad.components.p890ad.splashscreen.C13492d;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.InterfaceC13500g;
import com.kwad.components.p890ad.splashscreen.widget.KsButtonBorderSpreadView;
import com.kwad.components.p890ad.splashscreen.widget.KsShakeView;
import com.kwad.components.p890ad.splashscreen.widget.KsSlideArrowView;
import com.kwad.components.p890ad.splashscreen.widget.KsSlidePopUpView;
import com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1117g.C15044d;
import com.kwad.sdk.core.p1117g.InterfaceC15042b;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.n */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13531n extends AbstractC13526i implements View.OnClickListener, InterfaceC13500g, InterfaceC15042b {

    /* JADX INFO: renamed from: IC */
    private TextView f58074IC;

    /* JADX INFO: renamed from: ID */
    private TextView f58075ID;

    /* JADX INFO: renamed from: IE */
    private KsSlidePopUpView f58076IE;

    /* JADX INFO: renamed from: IF */
    private KsButtonBorderSpreadView f58077IF;

    /* JADX INFO: renamed from: IG */
    private KsShakeView f58078IG;

    /* JADX INFO: renamed from: IH */
    private View f58079IH;

    /* JADX INFO: renamed from: II */
    private ImageView f58080II;

    /* JADX INFO: renamed from: Ig */
    private KsSplashSlidePathView f58081Ig;

    /* JADX INFO: renamed from: Ij */
    private C13492d f58082Ij;

    /* JADX INFO: renamed from: Ik */
    private KsSlideArrowView f58083Ik;

    /* JADX INFO: renamed from: Il */
    private KsSlideArrowView f58084Il;

    /* JADX INFO: renamed from: Im */
    private double f58085Im;

    /* JADX INFO: renamed from: In */
    private AdMatrixInfo.SplashSlideInfo f58086In;

    /* JADX INFO: renamed from: Io */
    private float f58087Io;

    /* JADX INFO: renamed from: Ip */
    private float f58088Ip;

    /* JADX INFO: renamed from: Iq */
    private float f58089Iq;

    /* JADX INFO: renamed from: Ir */
    private float f58090Ir;

    /* JADX INFO: renamed from: Is */
    private float f58091Is;

    /* JADX INFO: renamed from: It */
    private boolean f58092It = false;

    /* JADX INFO: renamed from: Iu */
    private boolean f58093Iu = false;

    /* JADX INFO: renamed from: hu */
    private C15044d f58094hu;

    /* JADX INFO: renamed from: hw */
    private Vibrator f58095hw;
    private float mActionBarHeight;
    private AdInfo mAdInfo;
    private long mStartTime;

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: aw */
    public final void mo62319aw(int i) {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62589a(ViewOnClickListenerC13531n viewOnClickListenerC13531n, boolean z) {
        viewOnClickListenerC13531n.f58093Iu = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m62592b(ViewOnClickListenerC13531n viewOnClickListenerC13531n, boolean z) {
        viewOnClickListenerC13531n.f58092It = true;
        return true;
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i, com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i, com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        View rootView;
        this.mStartTime = SystemClock.elapsedRealtime();
        super.mo59127ay();
        if (this.f57954HC == null || (rootView = getRootView()) == null) {
            return;
        }
        rootView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13501h c13501h = ViewOnClickListenerC13531n.this.f57954HC;
                if (c13501h != null) {
                    c13501h.f57907He = SystemClock.elapsedRealtime() - ViewOnClickListenerC13531n.this.mStartTime;
                }
            }
        });
        this.f57954HC.m62331a(this);
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57954HC.mAdTemplate);
        this.mAdInfo = adInfoM69168eO;
        try {
            this.f58086In = adInfoM69168eO.adMatrixInfo.adDataV2.splashInfo.interactionInfo.slideInfo;
            this.f58085Im = r0.convertDistance;
            ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_splash_slideTouchView);
            if (viewStub != null) {
                this.f58081Ig = (KsSplashSlidePathView) viewStub.inflate();
            } else {
                this.f58081Ig = (KsSplashSlidePathView) findViewById(C14385R.id.ksad_splash_slideview_root);
            }
            KsSplashSlidePathView ksSplashSlidePathView = this.f58081Ig;
            if (ksSplashSlidePathView != null) {
                ksSplashSlidePathView.setOnSlideTouchListener(new KsSplashSlidePathView.InterfaceC13553a() { // from class: com.kwad.components.ad.splashscreen.presenter.n.3
                    @Override // com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView.InterfaceC13553a
                    /* JADX INFO: renamed from: a */
                    public final void mo62582a(float f, float f2, float f3, float f4) {
                        ViewOnClickListenerC13531n viewOnClickListenerC13531n;
                        C13501h c13501h;
                        final float fPx2dip = C14445a.px2dip(ViewOnClickListenerC13531n.this.m62617mS(), (float) Math.sqrt(Math.pow(f3 - f, 2.0d) + Math.pow(f4 - f2, 2.0d)));
                        if (!SlideConvertHelper.m68772a(ViewOnClickListenerC13531n.this.f57954HC.mAdTemplate, f, f2, f3, f4) || (c13501h = (viewOnClickListenerC13531n = ViewOnClickListenerC13531n.this).f57954HC) == null) {
                            return;
                        }
                        c13501h.m62329a(1, viewOnClickListenerC13531n.m62617mS(), 153, 1, new C13501h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.n.3.1
                            @Override // com.kwad.components.p890ad.splashscreen.C13501h.a
                            /* JADX INFO: renamed from: b */
                            public final void mo62353b(@NonNull C14554b c14554b) {
                                c14554b.m67239em(ViewOnClickListenerC13531n.this.f58086In.style);
                                c14554b.m67240en((int) fPx2dip);
                            }
                        });
                    }

                    @Override // com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView.InterfaceC13553a
                    /* JADX INFO: renamed from: c */
                    public final void mo62583c(MotionEvent motionEvent) {
                        if (ViewOnClickListenerC13531n.this.f58092It && ViewOnClickListenerC13531n.this.f58093Iu) {
                            float x = motionEvent.getX() + ViewOnClickListenerC13531n.this.f58089Iq;
                            float y = motionEvent.getY() + ViewOnClickListenerC13531n.this.f58090Ir;
                            if (x >= ViewOnClickListenerC13531n.this.f58087Io && x <= ViewOnClickListenerC13531n.this.f58087Io + ViewOnClickListenerC13531n.this.f58091Is && y >= ViewOnClickListenerC13531n.this.f58088Ip && y <= ViewOnClickListenerC13531n.this.f58088Ip + ViewOnClickListenerC13531n.this.mActionBarHeight) {
                                ViewOnClickListenerC13531n.this.m62608mQ();
                                return;
                            }
                        }
                        if (C13501h.m62326o(ViewOnClickListenerC13531n.this.mAdInfo)) {
                            ViewOnClickListenerC13531n.this.m62609mR();
                        }
                    }
                });
                this.f58081Ig.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.4
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        ViewOnClickListenerC13531n.this.f58081Ig.getLocationOnScreen(new int[2]);
                        ViewOnClickListenerC13531n.this.f58089Iq = r0[0];
                        ViewOnClickListenerC13531n.this.f58090Ir = r0[1];
                        ViewOnClickListenerC13531n.m62589a(ViewOnClickListenerC13531n.this, true);
                    }
                });
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mQ */
    public void m62608mQ() {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62338c(1, m62617mS(), 53, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mR */
    public void m62609mR() {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62338c(1, m62617mS(), 53, 2);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14994c.m68247d("SplashShakeComboPresenter", "onUnbind");
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62337b(this);
        }
        KsShakeView ksShakeView = this.f58078IG;
        if (ksShakeView != null) {
            ksShakeView.m62879oe();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: mS */
    public final Context m62617mS() {
        Context context;
        View view;
        try {
            context = getContext();
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            context = null;
        }
        return (context != null || (view = this.f58079IH) == null) ? context : view.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62338c(1, m62617mS(), 158, 1);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: mc */
    public final void mo62320mc() {
        C15044d c15044d = this.f58094hu;
        if (c15044d != null) {
            c15044d.m68506cc(m62617mS());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    public final void initView() {
        Context contextM62617mS = m62617mS();
        if (contextM62617mS != null) {
            this.f58095hw = (Vibrator) contextM62617mS.getSystemService("vibrator");
        }
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_shake_combo_layout);
        if (viewStub != null) {
            this.f58079IH = viewStub.inflate();
        } else {
            this.f58079IH = findViewById(C14385R.id.ksad_shake_combo_root);
        }
        this.f58076IE = (KsSlidePopUpView) findViewById(C14385R.id.ksad_shake_combo_slide_popup_view);
        this.f58074IC = (TextView) findViewById(C14385R.id.ksad_shake_combo_shake_main_text);
        this.f58075ID = (TextView) findViewById(C14385R.id.ksad_shake_combo_sub_text);
        this.f58078IG = (KsShakeView) findViewById(C14385R.id.ksad_shake_combo_shake_icon);
        this.f58083Ik = (KsSlideArrowView) findViewById(C14385R.id.ksad_shake_combo_slide_arrow_top);
        this.f58084Il = (KsSlideArrowView) findViewById(C14385R.id.ksad_shake_combo_slide_arrow_bottom);
        this.f58077IF = (KsButtonBorderSpreadView) findViewById(C14385R.id.ksad_shake_combo_button_spread);
        ImageView imageView = (ImageView) findViewById(C14385R.id.ksad_shake_combo_button_background);
        this.f58080II = imageView;
        imageView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC13531n.this.f58080II.getLocationOnScreen(new int[2]);
                ViewOnClickListenerC13531n.this.f58087Io = r0[0];
                ViewOnClickListenerC13531n.this.f58088Ip = r0[1];
                ViewOnClickListenerC13531n.this.f58091Is = r0.f58080II.getWidth();
                ViewOnClickListenerC13531n.this.mActionBarHeight = r0.f58080II.getHeight();
                ViewOnClickListenerC13531n.m62592b(ViewOnClickListenerC13531n.this, true);
            }
        });
        this.f58083Ik.setAnimationDelayTime(500);
        this.f58084Il.setAnimationDelayTime(500);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mJ */
    public final void mo62538mJ() {
        AdTemplate adTemplate = this.f57954HC.mAdTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.f58082Ij = C13492d.m62287a(adTemplate, adInfoM69168eO, this.f57954HC.mApkDownloadHelper, 9);
        TextView textView = this.f58074IC;
        if (textView != null) {
            textView.setText(C15133b.m69031dS(adInfoM69168eO));
        }
        TextView textView2 = this.f58075ID;
        if (textView2 != null) {
            textView2.setText(this.f58082Ij.m62293lW());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mK */
    public final void mo62539mK() {
        View view = this.f58079IH;
        if (view == null || this.f57954HC == null) {
            return;
        }
        view.setVisibility(0);
        C14552c.m67139b(this.f57954HC.mAdTemplate, 199, (JSONObject) null);
        C14164a.m65237zA().m65239cl(199);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mL */
    public final void mo62540mL() {
        float fM69015dK = C15133b.m69015dK(this.f57954HC.mAdTemplate);
        boolean zM69046dZ = C15133b.m69046dZ(C15136e.m69168eO(this.f57954HC.mAdTemplate));
        boolean zM69086ea = C15133b.m69086ea(C15136e.m69168eO(this.f57954HC.mAdTemplate));
        C15044d c15044d = this.f58094hu;
        if (c15044d == null) {
            C15044d c15044d2 = new C15044d(zM69046dZ, fM69015dK);
            this.f58094hu = c15044d2;
            c15044d2.m68504bG(zM69086ea);
            this.f58094hu.m68503a(this);
        } else {
            c15044d.m68507m(fM69015dK);
        }
        KsShakeView ksShakeView = this.f58078IG;
        if (ksShakeView != null) {
            ksShakeView.setOnClickListener(this);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mM */
    public final void mo62541mM() {
        C15044d c15044d = this.f58094hu;
        if (c15044d != null) {
            c15044d.m68505cb(m62617mS());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mN */
    public final void mo62542mN() {
        C15044d c15044d = this.f58094hu;
        if (c15044d != null) {
            c15044d.m68506cc(m62617mS());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: fY */
    public final void mo62536fY() {
        KsShakeView ksShakeView = this.f58078IG;
        if (ksShakeView != null) {
            ksShakeView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.6
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13531n.this.f58078IG.m62878od();
                }
            });
        }
        KsSlidePopUpView ksSlidePopUpView = this.f58076IE;
        if (ksSlidePopUpView != null) {
            ksSlidePopUpView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.7
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13531n.this.f58076IE.m62880of();
                }
            });
        }
        KsButtonBorderSpreadView ksButtonBorderSpreadView = this.f58077IF;
        if (ksButtonBorderSpreadView != null) {
            ksButtonBorderSpreadView.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.8
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13531n.this.f58077IF.m62925fY();
                }
            }, 300L);
        }
        KsSlideArrowView ksSlideArrowView = this.f58083Ik;
        if (ksSlideArrowView != null) {
            ksSlideArrowView.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.9
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13531n.this.f58083Ik.m62925fY();
                }
            }, 1000L);
        }
        KsSlideArrowView ksSlideArrowView2 = this.f58084Il;
        if (ksSlideArrowView2 != null) {
            ksSlideArrowView2.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.n.10
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13531n.this.f58084Il.m62925fY();
                }
            }, 800L);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: j */
    public final void mo62537j(int i, String str) {
        if (this.f58075ID != null) {
            if (i != 2) {
                str = "或点击" + str;
            }
            this.f58075ID.setText(str);
        }
    }

    @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
    /* JADX INFO: renamed from: a */
    public final void mo59569a(final double d) {
        boolean zM63143pG = AlertDialogC13602b.m63143pG();
        if (!this.f57954HC.f57892GP.mo65465Ae() || zM63143pG) {
            return;
        }
        this.f58078IG.m62877b(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.presenter.n.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ViewOnClickListenerC13531n viewOnClickListenerC13531n = ViewOnClickListenerC13531n.this;
                C13501h c13501h = viewOnClickListenerC13531n.f57954HC;
                if (c13501h != null) {
                    c13501h.m62329a(1, viewOnClickListenerC13531n.m62617mS(), 157, 1, new C13501h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.n.2.1
                        @Override // com.kwad.components.p890ad.splashscreen.C13501h.a
                        /* JADX INFO: renamed from: b */
                        public final void mo62353b(@NonNull C14554b c14554b) {
                            c14554b.m67246j(d);
                        }
                    });
                }
                ViewOnClickListenerC13531n.this.f58078IG.m62878od();
            }
        });
        C15599by.m71275a(m62617mS(), this.f58095hw);
        mo62542mN();
    }

    @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
    /* JADX INFO: renamed from: cj */
    public final void mo59570cj() {
        C14552c.m67163cw(this.f57954HC.mAdTemplate);
    }
}
