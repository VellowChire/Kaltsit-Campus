package com.kwad.components.p890ad.splashscreen.presenter;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.webview.tachikoma.p1046e.C14164a;
import com.kwad.components.p890ad.splashscreen.C13492d;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.InterfaceC13500g;
import com.kwad.components.p890ad.splashscreen.widget.KsRotateTypeTwoView;
import com.kwad.components.p890ad.splashscreen.widget.KsSlideArrowView;
import com.kwad.components.p890ad.splashscreen.widget.KsSlideRoundView;
import com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1117g.C15043c;
import com.kwad.sdk.core.p1117g.InterfaceC15041a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.l */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13529l extends AbstractC13526i implements View.OnClickListener, InterfaceC13500g, InterfaceC15041a {

    /* JADX INFO: renamed from: Ie */
    private TextView f58034Ie;

    /* JADX INFO: renamed from: If */
    private KsSlideRoundView f58035If;

    /* JADX INFO: renamed from: Ig */
    private KsSplashSlidePathView f58036Ig;

    /* JADX INFO: renamed from: Ih */
    private KsRotateTypeTwoView f58037Ih;

    /* JADX INFO: renamed from: Ii */
    private View f58038Ii;

    /* JADX INFO: renamed from: Ij */
    private C13492d f58039Ij;

    /* JADX INFO: renamed from: Ik */
    private KsSlideArrowView f58040Ik;

    /* JADX INFO: renamed from: Il */
    private KsSlideArrowView f58041Il;

    /* JADX INFO: renamed from: Im */
    private double f58042Im;

    /* JADX INFO: renamed from: In */
    private AdMatrixInfo.SplashSlideInfo f58043In;

    /* JADX INFO: renamed from: Io */
    private float f58044Io;

    /* JADX INFO: renamed from: Ip */
    private float f58045Ip;

    /* JADX INFO: renamed from: Iq */
    private float f58046Iq;

    /* JADX INFO: renamed from: Ir */
    private float f58047Ir;

    /* JADX INFO: renamed from: Is */
    private float f58048Is;

    /* JADX INFO: renamed from: It */
    private boolean f58049It = false;

    /* JADX INFO: renamed from: Iu */
    private boolean f58050Iu = false;

    /* JADX INFO: renamed from: hv */
    private C15043c f58051hv;
    private float mActionBarHeight;
    private AdInfo mAdInfo;
    private long mStartTime;

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: aw */
    public final void mo62319aw(int i) {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62555a(ViewOnClickListenerC13529l viewOnClickListenerC13529l, boolean z) {
        viewOnClickListenerC13529l.f58050Iu = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m62558b(ViewOnClickListenerC13529l viewOnClickListenerC13529l, boolean z) {
        viewOnClickListenerC13529l.f58049It = true;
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
        rootView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13501h c13501h = ViewOnClickListenerC13529l.this.f57954HC;
                if (c13501h != null) {
                    c13501h.f57907He = SystemClock.elapsedRealtime() - ViewOnClickListenerC13529l.this.mStartTime;
                }
            }
        });
        this.f57954HC.m62331a(this);
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57954HC.mAdTemplate);
        this.mAdInfo = adInfoM69168eO;
        try {
            this.f58043In = adInfoM69168eO.adMatrixInfo.adDataV2.splashInfo.interactionInfo.slideInfo;
            this.f58042Im = r0.convertDistance;
            ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_splash_slideTouchView);
            if (viewStub != null) {
                this.f58036Ig = (KsSplashSlidePathView) viewStub.inflate();
            } else {
                this.f58036Ig = (KsSplashSlidePathView) findViewById(C14385R.id.ksad_splash_slideview_root);
            }
            KsSplashSlidePathView ksSplashSlidePathView = this.f58036Ig;
            if (ksSplashSlidePathView != null) {
                ksSplashSlidePathView.setOnSlideTouchListener(new KsSplashSlidePathView.InterfaceC13553a() { // from class: com.kwad.components.ad.splashscreen.presenter.l.2
                    @Override // com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView.InterfaceC13553a
                    /* JADX INFO: renamed from: a */
                    public final void mo62582a(float f, float f2, float f3, float f4) {
                        ViewOnClickListenerC13529l viewOnClickListenerC13529l;
                        C13501h c13501h;
                        final float fPx2dip = C14445a.px2dip(ViewOnClickListenerC13529l.this.m62581mS(), (float) Math.sqrt(Math.pow(f3 - f, 2.0d) + Math.pow(f4 - f2, 2.0d)));
                        if (!SlideConvertHelper.m68772a(ViewOnClickListenerC13529l.this.f57954HC.mAdTemplate, f, f2, f3, f4) || (c13501h = (viewOnClickListenerC13529l = ViewOnClickListenerC13529l.this).f57954HC) == null) {
                            return;
                        }
                        c13501h.m62329a(1, viewOnClickListenerC13529l.m62581mS(), 153, 1, new C13501h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.l.2.1
                            @Override // com.kwad.components.p890ad.splashscreen.C13501h.a
                            /* JADX INFO: renamed from: b */
                            public final void mo62353b(@NonNull C14554b c14554b) {
                                c14554b.m67239em(ViewOnClickListenerC13529l.this.f58043In.style);
                                c14554b.m67240en((int) fPx2dip);
                            }
                        });
                    }

                    @Override // com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView.InterfaceC13553a
                    /* JADX INFO: renamed from: c */
                    public final void mo62583c(MotionEvent motionEvent) {
                        if (ViewOnClickListenerC13529l.this.f58049It && ViewOnClickListenerC13529l.this.f58050Iu) {
                            float x = motionEvent.getX() + ViewOnClickListenerC13529l.this.f58046Iq;
                            float y = motionEvent.getY() + ViewOnClickListenerC13529l.this.f58047Ir;
                            if (x >= ViewOnClickListenerC13529l.this.f58044Io && x <= ViewOnClickListenerC13529l.this.f58044Io + ViewOnClickListenerC13529l.this.f58048Is && y >= ViewOnClickListenerC13529l.this.f58045Ip && y <= ViewOnClickListenerC13529l.this.f58045Ip + ViewOnClickListenerC13529l.this.mActionBarHeight) {
                                ViewOnClickListenerC13529l.this.m62574mQ();
                                return;
                            }
                        }
                        if (C13501h.m62326o(ViewOnClickListenerC13529l.this.mAdInfo)) {
                            ViewOnClickListenerC13529l.this.m62575mR();
                        }
                    }
                });
                this.f58036Ig.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.3
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        ViewOnClickListenerC13529l.this.f58036Ig.getLocationOnScreen(new int[2]);
                        ViewOnClickListenerC13529l.this.f58046Iq = r0[0];
                        ViewOnClickListenerC13529l.this.f58047Ir = r0[1];
                        ViewOnClickListenerC13529l.m62555a(ViewOnClickListenerC13529l.this, true);
                    }
                });
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mQ */
    public void m62574mQ() {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62338c(1, m62581mS(), 53, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mR */
    public void m62575mR() {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62338c(1, m62581mS(), 53, 2);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14994c.m68247d("SplashRotateComboPresenter", "onUnbind");
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62337b(this);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    public final void initView() {
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_rotate_combo_layout);
        if (viewStub != null) {
            this.f58038Ii = viewStub.inflate();
        } else {
            this.f58038Ii = findViewById(C14385R.id.ksad_rotate_combo_root);
        }
        this.f58035If = (KsSlideRoundView) findViewById(C14385R.id.ksad_rotate_combo_slide_round_img);
        this.f58034Ie = (TextView) findViewById(C14385R.id.ksad_rotate_combo_action_text);
        this.f58037Ih = (KsRotateTypeTwoView) findViewById(C14385R.id.ksad_rotate_combo_rotate_view);
        this.f58040Ik = (KsSlideArrowView) findViewById(C14385R.id.ksad_rotate_combo_slide_arrow_top);
        this.f58041Il = (KsSlideArrowView) findViewById(C14385R.id.ksad_rotate_combo_slide_arrow_bottom);
        this.f58040Ik.setAnimationDelayTime(200);
        this.f58041Il.setAnimationDelayTime(200);
        this.f58035If.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC13529l.this.f58035If.getLocationOnScreen(new int[2]);
                ViewOnClickListenerC13529l.this.f58044Io = r0[0];
                ViewOnClickListenerC13529l.this.f58045Ip = r0[1];
                ViewOnClickListenerC13529l.this.f58048Is = r0.f58035If.getWidth();
                ViewOnClickListenerC13529l.this.mActionBarHeight = r0.f58035If.getHeight();
                ViewOnClickListenerC13529l.m62558b(ViewOnClickListenerC13529l.this, true);
            }
        });
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mJ */
    public final void mo62538mJ() {
        AdTemplate adTemplate = this.f57954HC.mAdTemplate;
        C13492d c13492dM62287a = C13492d.m62287a(adTemplate, C15136e.m69168eO(adTemplate), this.f57954HC.mApkDownloadHelper, 10);
        this.f58039Ij = c13492dM62287a;
        TextView textView = this.f58034Ie;
        if (textView != null) {
            textView.setText(c13492dM62287a.m62293lW());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mK */
    public final void mo62539mK() {
        View view = this.f58038Ii;
        if (view == null || this.f57954HC == null) {
            return;
        }
        view.setVisibility(0);
        C14552c.m67139b(this.f57954HC.mAdTemplate, 200, (JSONObject) null);
        C14164a.m65237zA().m65239cl(200);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mL */
    public final void mo62540mL() {
        AdMatrixInfo.RotateInfo rotateInfoM69017dL = C15133b.m69017dL(this.f57954HC.mAdTemplate);
        C15043c c15043c = this.f58051hv;
        if (c15043c == null) {
            C15043c c15043c2 = new C15043c(rotateInfoM69017dL);
            this.f58051hv = c15043c2;
            c15043c2.m68490a(this);
        } else {
            c15043c.m68492b(rotateInfoM69017dL);
        }
        KsRotateTypeTwoView ksRotateTypeTwoView = this.f58037Ih;
        if (ksRotateTypeTwoView != null) {
            ksRotateTypeTwoView.setOnClickListener(this);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mM */
    public final void mo62541mM() {
        C15043c c15043c = this.f58051hv;
        if (c15043c != null) {
            c15043c.m68493cb(m62581mS());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mN */
    public final void mo62542mN() {
        C15043c c15043c = this.f58051hv;
        if (c15043c != null) {
            c15043c.m68494cc(m62581mS());
        }
    }

    @Nullable
    /* JADX INFO: renamed from: mS */
    public final Context m62581mS() {
        Context context;
        View view;
        try {
            context = getContext();
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            context = null;
        }
        return (context != null || (view = this.f58038Ii) == null) ? context : view.getContext();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: fY */
    public final void mo62536fY() {
        KsSlideArrowView ksSlideArrowView = this.f58040Ik;
        if (ksSlideArrowView != null && this.f58041Il != null) {
            ksSlideArrowView.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.5
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13529l.this.f58040Ik.m62925fY();
                }
            }, 200L);
            this.f58041Il.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.6
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13529l.this.f58041Il.m62925fY();
                }
            });
        }
        KsRotateTypeTwoView ksRotateTypeTwoView = this.f58037Ih;
        if (ksRotateTypeTwoView != null) {
            ksRotateTypeTwoView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.7
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13529l.this.f58037Ih.m62925fY();
                }
            });
        }
        KsSlideRoundView ksSlideRoundView = this.f58035If;
        if (ksSlideRoundView != null) {
            ksSlideRoundView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.l.8
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ViewOnClickListenerC13529l.this.f58035If.m62925fY();
                }
            });
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: j */
    public final void mo62537j(int i, String str) {
        if (this.f58034Ie != null) {
            if (i != 2) {
                str = "扭动或点击" + str;
            }
            this.f58034Ie.setText(str);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62338c(1, m62581mS(), 162, 1);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: mc */
    public final void mo62320mc() {
        C15043c c15043c = this.f58051hv;
        if (c15043c != null) {
            c15043c.m68494cc(m62581mS());
        }
    }

    @Override // com.kwad.sdk.core.p1117g.InterfaceC15041a
    /* JADX INFO: renamed from: t */
    public final void mo59572t(final String str) {
        boolean zMo65465Ae = this.f57954HC.f57892GP.mo65465Ae();
        boolean zM63143pG = AlertDialogC13602b.m63143pG();
        if (!zMo65465Ae || zM63143pG) {
            return;
        }
        this.f58040Ik.m62926oc();
        this.f58041Il.m62926oc();
        this.f58035If.m62926oc();
        this.f58037Ih.m62926oc();
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62329a(1, m62581mS(), 161, 1, new C13501h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.l.9
                @Override // com.kwad.components.p890ad.splashscreen.C13501h.a
                /* JADX INFO: renamed from: b */
                public final void mo62353b(@NonNull C14554b c14554b) {
                    c14554b.m67232ef(str);
                }
            });
        }
        m62543mP();
        mo62542mN();
    }

    @Override // com.kwad.sdk.core.p1117g.InterfaceC15041a
    /* JADX INFO: renamed from: ck */
    public final void mo59571ck() {
        C14552c.m67163cw(this.f57954HC.mAdTemplate);
    }
}
