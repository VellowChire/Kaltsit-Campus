package com.kwad.components.p890ad.splashscreen.presenter;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.tachikoma.p1046e.C14164a;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a;
import com.kwad.components.p890ad.splashscreen.widget.KsSlideHandView;
import com.kwad.components.p890ad.splashscreen.widget.KsSlideRoundView;
import com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C13538q extends C13514e {

    /* JADX INFO: renamed from: HV */
    private AbstractC13495a f58192HV;

    /* JADX INFO: renamed from: IP */
    private C13609d f58193IP;

    /* JADX INFO: renamed from: IY */
    private View f58194IY;

    /* JADX INFO: renamed from: IZ */
    private TextView f58195IZ;

    /* JADX INFO: renamed from: If */
    private KsSlideRoundView f58196If;

    /* JADX INFO: renamed from: Ig */
    private KsSplashSlidePathView f58197Ig;

    /* JADX INFO: renamed from: Im */
    private double f58198Im;

    /* JADX INFO: renamed from: In */
    private AdMatrixInfo.SplashSlideInfo f58199In;

    /* JADX INFO: renamed from: Io */
    private float f58200Io;

    /* JADX INFO: renamed from: Ip */
    private float f58201Ip;

    /* JADX INFO: renamed from: Iq */
    private float f58202Iq;

    /* JADX INFO: renamed from: Ir */
    private float f58203Ir;

    /* JADX INFO: renamed from: Is */
    private float f58204Is;

    /* JADX INFO: renamed from: It */
    private boolean f58205It = false;

    /* JADX INFO: renamed from: Iu */
    private boolean f58206Iu = false;

    /* JADX INFO: renamed from: Ja */
    private KsSlideHandView f58207Ja;
    private float mActionBarHeight;
    private AdInfo mAdInfo;
    private long mStartTime;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62741a(C13538q c13538q, boolean z) {
        c13538q.f58206Iu = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m62745b(C13538q c13538q, boolean z) {
        c13538q.f58205It = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mStartTime = SystemClock.elapsedRealtime();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13501h c13501h = this.f57954HC;
        if (c13501h == null) {
            return;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(c13501h.mAdTemplate);
        this.mAdInfo = adInfoM69168eO;
        this.f58193IP = this.f57954HC.mApkDownloadHelper;
        this.f58199In = adInfoM69168eO.adMatrixInfo.adDataV2.splashInfo.interactionInfo.slideInfo;
        this.f58198Im = r0.convertDistance;
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_splash_slideTouchView);
        if (viewStub != null) {
            this.f58197Ig = (KsSplashSlidePathView) viewStub.inflate();
        } else {
            this.f58197Ig = (KsSplashSlidePathView) findViewById(C14385R.id.ksad_splash_slideview_root);
        }
        KsSplashSlidePathView ksSplashSlidePathView = this.f58197Ig;
        if (ksSplashSlidePathView != null) {
            ksSplashSlidePathView.setOnSlideTouchListener(new KsSplashSlidePathView.InterfaceC13553a() { // from class: com.kwad.components.ad.splashscreen.presenter.q.1
                @Override // com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView.InterfaceC13553a
                /* JADX INFO: renamed from: a */
                public final void mo62582a(float f, float f2, float f3, float f4) {
                    C13538q c13538q;
                    C13501h c13501h2;
                    final float fPx2dip = C14445a.px2dip(C13538q.this.m62769mS(), (float) Math.sqrt(Math.pow(f3 - f, 2.0d) + Math.pow(f4 - f2, 2.0d)));
                    if (!SlideConvertHelper.m68772a(C13538q.this.f57954HC.mAdTemplate, f, f2, f3, f4) || (c13501h2 = (c13538q = C13538q.this).f57954HC) == null) {
                        return;
                    }
                    c13501h2.m62329a(1, c13538q.m62769mS(), 153, 1, new C13501h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.q.1.1
                        @Override // com.kwad.components.p890ad.splashscreen.C13501h.a
                        /* JADX INFO: renamed from: b */
                        public final void mo62353b(@NonNull C14554b c14554b) {
                            c14554b.m67239em(C13538q.this.f58199In.style);
                            c14554b.m67240en((int) fPx2dip);
                        }
                    });
                }

                @Override // com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView.InterfaceC13553a
                /* JADX INFO: renamed from: c */
                public final void mo62583c(MotionEvent motionEvent) {
                    if (C13538q.this.f58205It && C13538q.this.f58206Iu) {
                        float x = motionEvent.getX() + C13538q.this.f58202Iq;
                        float y = motionEvent.getY() + C13538q.this.f58203Ir;
                        if (x >= C13538q.this.f58200Io && x <= C13538q.this.f58200Io + C13538q.this.f58204Is && y >= C13538q.this.f58201Ip && y <= C13538q.this.f58201Ip + C13538q.this.mActionBarHeight) {
                            C13538q.this.m62762mQ();
                            return;
                        }
                    }
                    if (C13501h.m62326o(C13538q.this.mAdInfo)) {
                        C13538q.this.m62763mR();
                    }
                }
            });
            this.f58197Ig.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.q.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13538q.this.f58197Ig.getLocationOnScreen(new int[2]);
                    C13538q.this.f58202Iq = r0[0];
                    C13538q.this.f58203Ir = r0[1];
                    C13538q.m62741a(C13538q.this, true);
                }
            });
        }
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.q.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13538q.this.f57954HC.f57907He = SystemClock.elapsedRealtime() - C13538q.this.mStartTime;
            }
        });
        initView();
        if (C15132a.m68802aL(this.mAdInfo)) {
            m62766na();
        }
        m62742aq();
        m62758jq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mQ */
    public void m62762mQ() {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62338c(1, m62769mS(), 53, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mR */
    public void m62763mR() {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62338c(1, m62769mS(), 53, 3);
        }
    }

    private void initView() {
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_slide_combo_layout);
        if (viewStub != null) {
            this.f58194IY = viewStub.inflate();
        } else {
            this.f58194IY = findViewById(C14385R.id.ksad_slide_combo_root);
        }
        this.f58207Ja = (KsSlideHandView) findViewById(C14385R.id.ksad_slide_combo_slide_hand);
        this.f58195IZ = (TextView) findViewById(C14385R.id.ksad_slide_combo_action_sub_text);
        this.f58196If = (KsSlideRoundView) findViewById(C14385R.id.ksad_slide_combo_round_bg);
        this.f58195IZ.setText(m62764mZ());
        this.f58196If.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.q.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13538q.this.f58196If.getLocationOnScreen(new int[2]);
                C13538q.this.f58200Io = r0[0];
                C13538q.this.f58201Ip = r0[1];
                C13538q.this.f58204Is = r0.f58196If.getWidth();
                C13538q.this.mActionBarHeight = r0.f58196If.getHeight();
                C13538q.m62745b(C13538q.this, true);
            }
        });
    }

    @Nullable
    /* JADX INFO: renamed from: mS */
    public final Context m62769mS() {
        Context context;
        View view;
        try {
            context = getContext();
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            context = null;
        }
        return (context != null || (view = this.f58194IY) == null) ? context : view.getContext();
    }

    /* JADX INFO: renamed from: aq */
    private void m62742aq() {
        View view = this.f58194IY;
        if (view == null || this.f57954HC == null) {
            return;
        }
        view.setVisibility(0);
        C14552c.m67139b(this.f57954HC.mAdTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE, (JSONObject) null);
        C14164a.m65237zA().m65239cl(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE);
    }

    /* JADX INFO: renamed from: na */
    private void m62766na() {
        AbstractC13495a abstractC13495a = this.f58192HV;
        if (abstractC13495a == null) {
            AbstractC13495a abstractC13495a2 = new AbstractC13495a(m62769mS(), this.f57954HC.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.presenter.q.5
                {
                    super(adTemplate);
                }

                @Override // com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a
                /* JADX INFO: renamed from: k */
                public final void mo62306k(int i, String str) {
                    if (C13538q.this.f58195IZ != null) {
                        C13538q.this.f58195IZ.setText(str);
                    }
                }
            };
            this.f58192HV = abstractC13495a2;
            this.f58193IP.m63299b(abstractC13495a2);
            return;
        }
        abstractC13495a.setAdTemplate(this.f57954HC.mAdTemplate);
    }

    /* JADX INFO: renamed from: mZ */
    private String m62764mZ() {
        try {
            if (!TextUtils.isEmpty(C15133b.m69038dV(this.mAdInfo))) {
                return "跳转详情页或第三方应用";
            }
            return C15133b.m69038dV(this.mAdInfo);
        } catch (Exception unused) {
            return "跳转详情页或第三方应用";
        }
    }

    /* JADX INFO: renamed from: jq */
    private void m62758jq() {
        KsSlideHandView ksSlideHandView = this.f58207Ja;
        if (ksSlideHandView != null) {
            ksSlideHandView.m62925fY();
        }
        KsSlideRoundView ksSlideRoundView = this.f58196If;
        if (ksSlideRoundView != null) {
            ksSlideRoundView.m62925fY();
        }
    }
}
