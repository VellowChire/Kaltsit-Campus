package com.kwad.components.p890ad.splashscreen.presenter;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.tachikoma.p1046e.C14164a;
import com.kwad.components.p890ad.splashscreen.C13492d;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a;
import com.kwad.components.p890ad.splashscreen.widget.C13561d;
import com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C13539r extends C13514e {

    /* JADX INFO: renamed from: HV */
    private AbstractC13495a f58215HV;

    /* JADX INFO: renamed from: IP */
    private C13609d f58216IP;

    /* JADX INFO: renamed from: IU */
    private C13561d f58217IU;

    /* JADX INFO: renamed from: Ig */
    private KsSplashSlidePathView f58218Ig;

    /* JADX INFO: renamed from: Im */
    private double f58219Im;

    /* JADX INFO: renamed from: In */
    private AdMatrixInfo.SplashSlideInfo f58220In;

    /* JADX INFO: renamed from: Jd */
    private TextView f58221Jd;

    /* JADX INFO: renamed from: Je */
    private ImageView f58222Je;

    /* JADX INFO: renamed from: kO */
    private TextView f58223kO;
    private AdInfo mAdInfo;
    private long mStartTime;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mStartTime = SystemClock.elapsedRealtime();
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_slide_layout);
        if (viewStub != null) {
            viewStub.inflate();
        }
        this.f58223kO = (TextView) findViewById(C14385R.id.ksad_splash_slide_title);
        this.f58221Jd = (TextView) findViewById(C14385R.id.ksad_splash_slide_actiontext);
        this.f58222Je = (ImageView) findViewById(C14385R.id.ksad_splash_slideView);
        ViewStub viewStub2 = (ViewStub) findViewById(C14385R.id.ksad_splash_slideTouchView);
        if (viewStub2 != null) {
            this.f58218Ig = (KsSplashSlidePathView) viewStub2.inflate();
        } else {
            this.f58218Ig = (KsSplashSlidePathView) findViewById(C14385R.id.ksad_splash_slideview_root);
        }
        KsSplashSlidePathView ksSplashSlidePathView = this.f58218Ig;
        if (ksSplashSlidePathView != null) {
            ksSplashSlidePathView.setOnSlideTouchListener(new KsSplashSlidePathView.InterfaceC13553a() { // from class: com.kwad.components.ad.splashscreen.presenter.r.1
                @Override // com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView.InterfaceC13553a
                /* JADX INFO: renamed from: a */
                public final void mo62582a(float f, float f2, float f3, float f4) {
                    C13539r c13539r;
                    C13501h c13501h;
                    final float fPx2dip = C14445a.px2dip(C13539r.this.getContext(), (float) Math.sqrt(Math.pow(f3 - f, 2.0d) + Math.pow(f4 - f2, 2.0d)));
                    if (!SlideConvertHelper.m68772a(C13539r.this.f57954HC.mAdTemplate, f, f2, f3, f4) || (c13501h = (c13539r = C13539r.this).f57954HC) == null) {
                        return;
                    }
                    c13501h.m62329a(1, c13539r.getContext(), 153, 1, new C13501h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.r.1.1
                        @Override // com.kwad.components.p890ad.splashscreen.C13501h.a
                        /* JADX INFO: renamed from: b */
                        public final void mo62353b(@NonNull C14554b c14554b) {
                            c14554b.m67239em(C13539r.this.f58220In.style);
                            c14554b.m67240en((int) fPx2dip);
                        }
                    });
                }

                @Override // com.kwad.components.p890ad.splashscreen.widget.KsSplashSlidePathView.InterfaceC13553a
                /* JADX INFO: renamed from: c */
                public final void mo62583c(MotionEvent motionEvent) {
                    C13539r c13539r;
                    C13501h c13501h;
                    if (!C13501h.m62326o(C13539r.this.mAdInfo) || (c13501h = (c13539r = C13539r.this).f57954HC) == null) {
                        return;
                    }
                    c13501h.m62338c(1, c13539r.getContext(), 53, 3);
                }
            });
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        if (this.f57954HC == null) {
            return;
        }
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.r.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13539r.this.f57954HC.f57907He = SystemClock.elapsedRealtime() - C13539r.this.mStartTime;
            }
        });
        this.mAdInfo = C15136e.m69168eO(this.f57954HC.mAdTemplate);
        this.f58216IP = this.f57954HC.mApkDownloadHelper;
        initView();
        if (C15132a.m68802aL(this.mAdInfo)) {
            m62779na();
        }
    }

    private void initView() {
        AdMatrixInfo.SplashSlideInfo splashSlideInfo = this.mAdInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.slideInfo;
        this.f58220In = splashSlideInfo;
        this.f58219Im = splashSlideInfo.convertDistance;
        int i = splashSlideInfo.style;
        C13561d c13561d = new C13561d(getContext(), i);
        this.f58217IU = c13561d;
        this.f58222Je.setImageDrawable(c13561d);
        this.f58222Je.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.r.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13539r.this.m62780ne();
                if (C13539r.this.f58217IU != null) {
                    C13539r.this.f58217IU.start();
                }
            }
        });
        if (!TextUtils.isEmpty(this.f58220In.title)) {
            this.f58223kO.setText(this.f58220In.title);
        } else if (i == 0) {
            this.f58223kO.setText("向上滑动");
        } else if (i == 1) {
            this.f58223kO.setText("向左滑动");
        } else if (i == 2) {
            this.f58223kO.setText("向右滑动");
        }
        if (!TextUtils.isEmpty(this.f58220In.subtitle)) {
            this.f58221Jd.setText(this.f58220In.subtitle);
        } else if (C15132a.m68802aL(this.mAdInfo)) {
            this.f58221Jd.setText(C13492d.m62289a(this.f57954HC.mAdTemplate, this.mAdInfo, this.f58216IP.m63313qn(), 0));
        } else {
            this.f58221Jd.setText("跳转详情页或者第三方应用");
        }
    }

    /* JADX INFO: renamed from: na */
    private void m62779na() {
        AbstractC13495a abstractC13495a = this.f58215HV;
        if (abstractC13495a == null) {
            AbstractC13495a abstractC13495a2 = new AbstractC13495a(getContext(), this.f57954HC.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.presenter.r.4
                {
                    super(adTemplate);
                }

                @Override // com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a
                /* JADX INFO: renamed from: k */
                public final void mo62306k(int i, String str) {
                    C13539r.this.f58221Jd.setText(str);
                }
            };
            this.f58215HV = abstractC13495a2;
            this.f58216IP.m63299b(abstractC13495a2);
            return;
        }
        abstractC13495a.setAdTemplate(this.f57954HC.mAdTemplate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ne */
    public void m62780ne() {
        if (this.f58220In != null) {
            C14552c.m67171d(this.f57954HC.mAdTemplate, (JSONObject) null, new C14554b().m67239em(this.f58220In.style).m67229ee(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME));
            C14164a.m65237zA().m65239cl(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME);
        }
    }
}
