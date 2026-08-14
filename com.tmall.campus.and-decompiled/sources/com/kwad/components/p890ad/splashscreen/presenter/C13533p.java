package com.kwad.components.p890ad.splashscreen.presenter;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C13009t;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.tachikoma.p1046e.C14164a;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a;
import com.kwad.components.p890ad.splashscreen.widget.C13561d;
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

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C13533p extends C13514e {

    /* JADX INFO: renamed from: HV */
    private AbstractC13495a f58122HV;

    /* JADX INFO: renamed from: IP */
    private C13609d f58123IP;

    /* JADX INFO: renamed from: IQ */
    private View f58124IQ;

    /* JADX INFO: renamed from: IR */
    private TextView f58125IR;

    /* JADX INFO: renamed from: IS */
    private TextView f58126IS;

    /* JADX INFO: renamed from: IT */
    private ImageView f58127IT;

    /* JADX INFO: renamed from: IU */
    private C13561d f58128IU;

    /* JADX INFO: renamed from: IV */
    private boolean f58129IV = false;

    /* JADX INFO: renamed from: IW */
    private boolean f58130IW = false;

    /* JADX INFO: renamed from: If */
    private KsSlideRoundView f58131If;

    /* JADX INFO: renamed from: Ig */
    private KsSplashSlidePathView f58132Ig;

    /* JADX INFO: renamed from: Im */
    private double f58133Im;

    /* JADX INFO: renamed from: In */
    private AdMatrixInfo.SplashSlideInfo f58134In;

    /* JADX INFO: renamed from: Io */
    private float f58135Io;

    /* JADX INFO: renamed from: Ip */
    private float f58136Ip;

    /* JADX INFO: renamed from: Iq */
    private float f58137Iq;

    /* JADX INFO: renamed from: Ir */
    private float f58138Ir;

    /* JADX INFO: renamed from: Is */
    private float f58139Is;
    private float mActionBarHeight;
    private AdInfo mAdInfo;
    private long mStartTime;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62625a(C13533p c13533p, boolean z) {
        c13533p.f58130IW = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m62629b(C13533p c13533p, boolean z) {
        c13533p.f58129IV = true;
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
        if (this.f57954HC == null) {
            C14994c.m68256w("SplashSlideBackupPresenter", "onBind: mCallerContext is null");
            return;
        }
        if (m62647mT()) {
            m62648mU();
            m62649mV();
            if (C15132a.m68802aL(this.mAdInfo)) {
                m62654na();
            }
            m62655nb();
            C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.p.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13533p.this.f57954HC.f57907He = SystemClock.elapsedRealtime() - C13533p.this.mStartTime;
                }
            });
        }
    }

    /* JADX INFO: renamed from: mT */
    private boolean m62647mT() {
        try {
            AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57954HC.mAdTemplate);
            this.mAdInfo = adInfoM69168eO;
            this.f58123IP = this.f57954HC.mApkDownloadHelper;
            this.f58134In = adInfoM69168eO.adMatrixInfo.adDataV2.splashInfo.interactionInfo.slideInfo;
            this.f58133Im = r0.convertDistance;
            return true;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: mU */
    private void m62648mU() {
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_splash_slideTouchView);
        if (viewStub != null) {
            this.f58132Ig = (KsSplashSlidePathView) viewStub.inflate();
        } else {
            this.f58132Ig = (KsSplashSlidePathView) findViewById(C14385R.id.ksad_splash_slideview_root);
        }
        KsSplashSlidePathView ksSplashSlidePathView = this.f58132Ig;
        if (ksSplashSlidePathView != null) {
            ksSplashSlidePathView.setOnSlideTouchListener(new KsSplashSlidePathView.InterfaceC13553a() { // from class: com.kwad.components.ad.splashscreen.presenter.p.2
                @Override // com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView.InterfaceC13553a
                /* JADX INFO: renamed from: a */
                public final void mo62582a(float f, float f2, float f3, float f4) {
                    C13533p.this.m62628b(f, f2, f3, f4);
                }

                @Override // com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView.InterfaceC13553a
                /* JADX INFO: renamed from: c */
                public final void mo62583c(MotionEvent motionEvent) {
                    C13533p.this.m62634d(motionEvent);
                }
            });
            this.f58132Ig.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.p.3
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13533p.this.f58132Ig.getLocationOnScreen(new int[2]);
                    C13533p.this.f58137Iq = r0[0];
                    C13533p.this.f58138Ir = r0[1];
                    C13533p.m62625a(C13533p.this, true);
                    C14994c.m68247d("SplashSlideBackupPresenter", "SlidePathView position: x=" + C13533p.this.f58137Iq + ", y=" + C13533p.this.f58138Ir);
                }
            });
        }
    }

    /* JADX INFO: renamed from: mV */
    private void m62649mV() {
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_slide_backup_layout);
        if (viewStub != null) {
            this.f58124IQ = viewStub.inflate();
        } else {
            this.f58124IQ = findViewById(C14385R.id.ksad_slide_backup_root);
        }
        this.f58125IR = (TextView) findViewById(C14385R.id.ksad_slide_backup_title);
        this.f58126IS = (TextView) findViewById(C14385R.id.ksad_slide_backup_sub_title);
        this.f58127IT = (ImageView) findViewById(C14385R.id.ksad_slide_backup_hand);
        this.f58131If = (KsSlideRoundView) findViewById(C14385R.id.ksad_slide_backup_round_bg);
        m62650mW();
        m62651mX();
        KsSlideRoundView ksSlideRoundView = this.f58131If;
        if (ksSlideRoundView != null) {
            ksSlideRoundView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.p.4
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13533p.this.f58131If.getLocationOnScreen(new int[2]);
                    C13533p.this.f58135Io = r0[0];
                    C13533p.this.f58136Ip = r0[1];
                    C13533p.this.f58139Is = r0.f58131If.getWidth();
                    C13533p.this.mActionBarHeight = r0.f58131If.getHeight();
                    C13533p.m62629b(C13533p.this, true);
                    C14994c.m68247d("SplashSlideBackupPresenter", "ActionBar position: x=" + C13533p.this.f58135Io + ", y=" + C13533p.this.f58136Ip + ", width=" + C13533p.this.f58139Is + ", height=" + C13533p.this.mActionBarHeight);
                }
            });
        }
    }

    /* JADX INFO: renamed from: mW */
    private void m62650mW() {
        if (this.f58127IT != null) {
            C13561d c13561d = new C13561d(m62646mS(), 0);
            this.f58128IU = c13561d;
            this.f58127IT.setImageDrawable(c13561d);
        }
    }

    /* JADX INFO: renamed from: mX */
    private void m62651mX() {
        String strM62652mY;
        if (this.f58125IR != null) {
            if (TextUtils.isEmpty(this.f58134In.title)) {
                strM62652mY = m62652mY();
            } else {
                strM62652mY = this.f58134In.title;
            }
            this.f58125IR.setText(strM62652mY);
        }
        TextView textView = this.f58126IS;
        if (textView != null) {
            textView.setText(m62653mZ());
        }
    }

    /* JADX INFO: renamed from: mY */
    private String m62652mY() {
        int i = this.f58134In.style;
        if (i == 1) {
            return "向左滑动";
        }
        if (i == 2) {
            return "向右滑动";
        }
        return "向上滑动";
    }

    /* JADX INFO: renamed from: mZ */
    private String m62653mZ() {
        C13609d c13609d;
        if (!TextUtils.isEmpty(this.f58134In.subtitle)) {
            return this.f58134In.subtitle;
        }
        if (C15132a.m68802aL(this.mAdInfo) && (c13609d = this.f58123IP) != null) {
            int iM63313qn = c13609d.m63313qn();
            AdMatrixInfo.DownloadTexts downloadTexts = this.f58134In.downloadTexts;
            if (iM63313qn == 8) {
                return downloadTexts.installAppLabel;
            }
            if (iM63313qn == 12) {
                return downloadTexts.openAppLabel;
            }
            return downloadTexts.adActionDescription;
        }
        String strM69038dV = C15133b.m69038dV(this.mAdInfo);
        return TextUtils.isEmpty(strM69038dV) ? "跳转详情页或第三方应用" : strM69038dV;
    }

    /* JADX INFO: renamed from: na */
    private void m62654na() {
        AbstractC13495a abstractC13495a = this.f58122HV;
        if (abstractC13495a == null) {
            AbstractC13495a abstractC13495a2 = new AbstractC13495a(m62646mS(), this.f57954HC.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.presenter.p.5
                {
                    super(adTemplate);
                }

                @Override // com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a
                /* JADX INFO: renamed from: k */
                public final void mo62306k(int i, String str) {
                    if (C13533p.this.f58126IS != null) {
                        C13533p.this.f58126IS.setText(str);
                    }
                }
            };
            this.f58122HV = abstractC13495a2;
            this.f58123IP.m63299b(abstractC13495a2);
            return;
        }
        abstractC13495a.setAdTemplate(this.f57954HC.mAdTemplate);
    }

    /* JADX INFO: renamed from: nb */
    private void m62655nb() {
        View view = this.f58124IQ;
        if (view != null && this.f57954HC != null) {
            view.setVisibility(0);
            C14552c.m67139b(this.f57954HC.mAdTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE, (JSONObject) null);
            C14164a.m65237zA().m65239cl(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE);
        }
        m62644jq();
    }

    /* JADX INFO: renamed from: jq */
    private void m62644jq() {
        C13561d c13561d = this.f58128IU;
        if (c13561d != null) {
            c13561d.start();
        }
        KsSlideRoundView ksSlideRoundView = this.f58131If;
        if (ksSlideRoundView != null) {
            ksSlideRoundView.m62925fY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m62628b(float f, float f2, float f3, float f4) {
        final float fPx2dip = C14445a.px2dip(m62646mS(), (float) Math.sqrt(Math.pow(f3 - f, 2.0d) + Math.pow(f4 - f2, 2.0d)));
        C14994c.m68247d("SplashSlideBackupPresenter", "handleSlideTouchUp: distance=" + fPx2dip + "dp, minDistance=" + this.f58133Im + C13009t.f54756q);
        if (SlideConvertHelper.m68772a(this.f57954HC.mAdTemplate, f, f2, f3, f4)) {
            C14994c.m68247d("SplashSlideBackupPresenter", "handleSlideTouchUp: slide convert allowed, executing conversion");
            this.f57954HC.m62329a(1, m62646mS(), 153, 1, new C13501h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.p.6
                @Override // com.kwad.components.p890ad.splashscreen.C13501h.a
                /* JADX INFO: renamed from: b */
                public final void mo62353b(@NonNull C14554b c14554b) {
                    c14554b.m67239em(C13533p.this.f58134In.style);
                    c14554b.m67240en((int) fPx2dip);
                }
            });
        } else {
            C14994c.m68247d("SplashSlideBackupPresenter", "handleSlideTouchUp: slide convert not allowed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m62634d(MotionEvent motionEvent) {
        if (m62637e(motionEvent)) {
            C14994c.m68247d("SplashSlideBackupPresenter", "handleSingleTouchUp: click on ActionBar area");
            m62656nc();
        } else if (C13501h.m62326o(this.mAdInfo)) {
            C14994c.m68247d("SplashSlideBackupPresenter", "handleSingleTouchUp: full screen click enabled");
            m62657nd();
        } else {
            C14994c.m68247d("SplashSlideBackupPresenter", "handleSingleTouchUp: full screen click disabled, no action");
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m62637e(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.f58129IV || !this.f58130IW) {
            C14994c.m68256w("SplashSlideBackupPresenter", "isClickOnActionBar: position not ready");
            return false;
        }
        float x = motionEvent.getX() + this.f58137Iq;
        float y = motionEvent.getY() + this.f58138Ir;
        float f = this.f58135Io;
        if (x >= f && x <= f + this.f58139Is) {
            float f2 = this.f58136Ip;
            if (y >= f2 && y <= f2 + this.mActionBarHeight) {
                z = true;
            }
        }
        C14994c.m68247d("SplashSlideBackupPresenter", "isClickOnActionBar: touchX=" + x + ", touchY=" + y + ", inRange=" + z);
        return z;
    }

    /* JADX INFO: renamed from: nc */
    private void m62656nc() {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62338c(1, m62646mS(), 53, 1);
        }
    }

    /* JADX INFO: renamed from: nd */
    private void m62657nd() {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62338c(1, m62646mS(), 53, 3);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: mS */
    private Context m62646mS() {
        Context context;
        View view;
        try {
            context = getContext();
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            context = null;
        }
        return (context != null || (view = this.f58124IQ) == null) ? context : view.getContext();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        C13609d c13609d;
        super.onUnbind();
        AbstractC13495a abstractC13495a = this.f58122HV;
        if (abstractC13495a == null || (c13609d = this.f58123IP) == null) {
            return;
        }
        c13609d.m63302c(abstractC13495a);
    }
}
