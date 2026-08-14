package com.kwad.components.p890ad.splashscreen.presenter;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.components.p890ad.splashscreen.p967b.C13488a;
import com.kwad.components.p890ad.splashscreen.p969d.C13493a;
import com.kwad.components.p890ad.splashscreen.p970e.C13497c;
import com.kwad.components.p890ad.splashscreen.widget.SkipView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15622j;
import com.kwad.sdk.utils.C15626n;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C13542u extends C13514e implements InterfaceC15067c {

    /* JADX INFO: renamed from: Jw */
    private SkipView f58262Jw;

    /* JADX INFO: renamed from: kE */
    private ImageView f58264kE;
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: Jt */
    private volatile boolean f58259Jt = false;

    /* JADX INFO: renamed from: Ju */
    private boolean f58260Ju = false;

    /* JADX INFO: renamed from: Jv */
    private boolean f58261Jv = false;

    /* JADX INFO: renamed from: kF */
    private C15622j.a f58265kF = new C15622j.a() { // from class: com.kwad.components.ad.splashscreen.presenter.u.1
        @Override // com.kwad.sdk.utils.C15622j.a
        public final void onAudioBeReleased() {
        }

        @Override // com.kwad.sdk.utils.C15622j.a
        public final void onAudioBeOccupied() {
            C13542u.this.f58259Jt = false;
            if (C13542u.this.f58264kE != null) {
                C13542u.this.f58264kE.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.u.1.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13542u c13542u = C13542u.this;
                        C13493a c13493a = c13542u.f57954HC.f57890GN;
                        if (c13493a != null) {
                            c13493a.setAudioEnabled(c13542u.f58259Jt, false);
                        }
                        C13501h c13501h = C13542u.this.f57954HC;
                        if (c13501h != null) {
                            AdInfo adInfoM69168eO = C15136e.m69168eO(c13501h.mAdTemplate);
                            String str = C13542u.this.f58259Jt ? adInfoM69168eO.adSplashInfo.speakerIconUrl : adInfoM69168eO.adSplashInfo.speakerMuteIconUrl;
                            if (!TextUtils.isEmpty(str)) {
                                KSImageLoader.loadImage(C13542u.this.f58264kE, str, C13542u.this.f57954HC.mAdTemplate);
                            } else {
                                C13542u.this.f58264kE.setImageDrawable(C13542u.this.getContext().getResources().getDrawable(C14385R.drawable.ksad_splash_sound_selector));
                            }
                            C13542u.this.f58264kE.setSelected(false);
                        }
                    }
                });
            }
        }
    };

    /* JADX INFO: renamed from: Jx */
    private InterfaceC14011l f58263Jx = new C14012m() { // from class: com.kwad.components.ad.splashscreen.presenter.u.2

        /* JADX INFO: renamed from: JA */
        private boolean f58268JA = false;

        /* JADX INFO: renamed from: JB */
        private String f58269JB = C14969e.m68207a(C13488a.f57852Hk);

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayPaused() {
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14011l
        public final void onVideoPlayBufferingPaused() {
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14011l
        public final void onVideoPlayBufferingPlaying() {
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, final long j2) {
            C13542u.this.f57954HC.m62335ax(((int) j2) / 1000);
            final int iMin = Math.min(C13542u.this.mAdInfo.adSplashInfo.videoDisplaySecond, ((int) j) / 1000);
            final String str = this.f58269JB;
            C13542u c13542u = C13542u.this;
            if (C13542u.m62819a(c13542u, c13542u.mAdInfo)) {
                C13542u.this.f58262Jw.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.u.2.1
                    @Override // java.lang.Runnable
                    @SuppressLint({"SetTextI18n"})
                    public final void run() {
                        int i = (int) ((((long) (iMin * 1000)) - j2) / 1000);
                        if (i <= 0) {
                            i = 1;
                        }
                        C13542u.this.f58262Jw.m62896ag(str + i);
                    }
                });
            }
            float f = j2 / 1000.0f;
            if (iMin <= 0 || ((double) f) + 0.5d <= iMin - 1 || this.f58268JA) {
                return;
            }
            C13542u c13542u2 = C13542u.this;
            if (C13542u.m62819a(c13542u2, c13542u2.mAdInfo)) {
                C13542u.this.f57954HC.m62349mm();
                this.f58268JA = true;
            }
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            C13542u c13542u = C13542u.this;
            C13493a c13493a = c13542u.f57954HC.f57890GN;
            if (c13493a != null) {
                c13493a.setAudioEnabled(c13542u.f58259Jt, false);
            }
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlaying() {
            if (C13542u.this.f58260Ju) {
                return;
            }
            C13542u.this.f57954HC.m62334ag(false);
            C13493a c13493a = C13542u.this.f57954HC.f57890GN;
            if (c13493a != null) {
                c13493a.m62301ah(true);
                C13542u c13542u = C13542u.this;
                c13542u.f57954HC.f57890GN.setAudioEnabled(c13542u.f58259Jt, true);
            }
            C13542u.m62822b(C13542u.this, true);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            if (this.f58268JA) {
                return;
            }
            C13542u.this.f57954HC.m62349mm();
            this.f58268JA = true;
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayError(int i, int i2) {
            C13501h c13501h;
            C13501h c13501h2 = C13542u.this.f57954HC;
            if (c13501h2 != null && c13501h2.f57890GN != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C13505b.m62406mv();
                C13501h c13501h3 = C13542u.this.f57954HC;
                AdTemplate adTemplate = c13501h3.mAdTemplate;
                C13493a c13493a = c13501h3.f57890GN;
                C13505b.m62390b(adTemplate, 1, c13493a.f57872HI, 2, jElapsedRealtime - c13493a.f57874KO, jElapsedRealtime - adTemplate.showTime);
            }
            if (C13542u.this.f58261Jv || (c13501h = C13542u.this.f57954HC) == null) {
                return;
            }
            c13501h.m62339c(0, "onMediaPlayError");
        }
    };

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62819a(C13542u c13542u, AdInfo adInfo) {
        return m62829v(adInfo);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m62822b(C13542u c13542u, boolean z) {
        c13542u.f58260Ju = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m62818a(final DetailVideoView detailVideoView) {
        final View viewFindViewById = findViewById(C14385R.id.splash_play_card_view);
        viewFindViewById.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.u.3
            @Override // java.lang.Runnable
            public final void run() {
                float width = viewFindViewById.getWidth();
                float height = viewFindViewById.getHeight();
                if (width <= 0.0f || height <= 0.0f) {
                    return;
                }
                if (C15132a.m68872bb(C13542u.this.mAdInfo).videoWidth > 0) {
                    C14445a.m66641b(detailVideoView, r0.width, r0.height);
                }
            }
        });
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        int i;
        super.mo59127ay();
        this.mAdInfo = C15136e.m69168eO(this.f57954HC.mAdTemplate);
        DetailVideoView detailVideoView = (DetailVideoView) this.f57954HC.mRootContainer.findViewById(C14385R.id.ksad_splash_video_player);
        detailVideoView.setVisibility(0);
        if (C15132a.m68982dv(this.mAdInfo)) {
            m62818a(detailVideoView);
        }
        C13493a c13493a = this.f57954HC.f57890GN;
        if (c13493a != null) {
            c13493a.mo60550b(this.f58263Jx);
        }
        this.f57954HC.f57892GP.mo65466a(this);
        AdBaseFrameLayout adBaseFrameLayout = this.f57954HC.mRootContainer;
        if (C13497c.m62315A(this.mAdInfo)) {
            i = C14385R.id.ksad_splash_skip_right_view;
        } else {
            i = C14385R.id.ksad_splash_skip_left_view;
        }
        this.f58262Jw = (SkipView) adBaseFrameLayout.findViewById(i);
        if (m62829v(this.mAdInfo)) {
            m62817a(this.f58262Jw, this.mAdInfo);
        }
        int i2 = this.mAdInfo.adSplashInfo.mute;
        if (i2 == 2) {
            this.f58259Jt = true;
        } else if (i2 == 3) {
            this.f58259Jt = C15626n.m71402dc(this.f57954HC.mRootContainer.getContext()) > 0;
        } else {
            this.f58259Jt = false;
        }
        if (C13958a.m64675aO(getContext()).m64679wD()) {
            this.f58259Jt = false;
        }
        C13493a c13493a2 = this.f57954HC.f57890GN;
        if (c13493a2 != null) {
            c13493a2.setAudioEnabled(this.f58259Jt, false);
            this.f57954HC.f57890GN.m62300a(this.f58265kF);
        }
        this.f58264kE = (ImageView) this.f57954HC.mRootContainer.findViewById(C14385R.id.ksad_splash_sound);
        if (C13497c.m62315A(this.mAdInfo)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f58264kE.getLayoutParams();
            layoutParams.gravity = 51;
            this.f58264kE.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.f58264kE.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams.topMargin = C14445a.m66635a(this.f58264kE.getContext(), 32.0f);
                marginLayoutParams.leftMargin = C14445a.m66635a(this.f58264kE.getContext(), 16.0f);
            }
        }
        this.f58264kE.setVisibility(0);
        String str = this.f58259Jt ? this.mAdInfo.adSplashInfo.speakerIconUrl : this.mAdInfo.adSplashInfo.speakerMuteIconUrl;
        if (!TextUtils.isEmpty(str)) {
            KSImageLoader.loadImage(this.f58264kE, str, this.f57954HC.mAdTemplate);
        } else {
            this.f58264kE.setImageDrawable(getContext().getResources().getDrawable(C14385R.drawable.ksad_splash_sound_selector));
        }
        this.f58264kE.setSelected(this.f58259Jt);
        this.f58264kE.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.presenter.u.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C13542u.this.f58259Jt = !r4.f58259Jt;
                String str2 = C13542u.this.f58259Jt ? C13542u.this.mAdInfo.adSplashInfo.speakerIconUrl : C13542u.this.mAdInfo.adSplashInfo.speakerMuteIconUrl;
                if (!TextUtils.isEmpty(str2)) {
                    KSImageLoader.loadImage(C13542u.this.f58264kE, str2, C13542u.this.f57954HC.mAdTemplate);
                } else {
                    C13542u.this.f58264kE.setImageDrawable(C13542u.this.getContext().getResources().getDrawable(C14385R.drawable.ksad_splash_sound_selector));
                }
                C13542u.this.f58264kE.setSelected(C13542u.this.f58259Jt);
                C13542u c13542u = C13542u.this;
                c13542u.f57954HC.f57890GN.setAudioEnabled(c13542u.f58259Jt, true);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    private static boolean m62829v(AdInfo adInfo) {
        return !C15132a.m68905cI(adInfo);
    }

    /* JADX INFO: renamed from: a */
    private static void m62817a(SkipView skipView, AdInfo adInfo) {
        skipView.setTimerBtnVisible(C15132a.m68909cL(adInfo));
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13493a c13493a = this.f57954HC.f57890GN;
        if (c13493a != null) {
            c13493a.mo60549a(this.f58263Jx);
            this.f57954HC.f57890GN.m62302b(this.f58265kF);
        }
        if (this.f58262Jw.getHandler() != null) {
            this.f58262Jw.getHandler().removeCallbacksAndMessages(null);
        }
        this.f57954HC.f57892GP.mo65467b(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.f58261Jv = true;
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        C13493a c13493a = this.f57954HC.f57890GN;
        if (c13493a != null) {
            c13493a.pause();
        }
    }
}
