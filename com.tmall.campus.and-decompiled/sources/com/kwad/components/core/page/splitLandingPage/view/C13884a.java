package com.kwad.components.core.page.splitLandingPage.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.page.splitLandingPage.p1028a.C13882a;
import com.kwad.components.core.video.C14004e;
import com.kwad.components.core.video.C14006g;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.core.video.videoview.AdVideoPlayerViewCache;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.kwad.components.core.page.splitLandingPage.view.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13884a {

    /* JADX INFO: renamed from: Dy */
    private ViewGroup f59371Dy;

    /* JADX INFO: renamed from: Pa */
    private ImageView f59372Pa;

    @Nullable
    private WindowManager afC;
    private C13882a afD;
    private FrameLayout afE;
    private FrameLayout afF;
    private C14004e afG;
    private final WindowManager.LayoutParams afH = new WindowManager.LayoutParams();
    private a afI;

    /* JADX INFO: renamed from: cB */
    private TextureViewSurfaceTextureListenerC15175a f59373cB;

    /* JADX INFO: renamed from: cK */
    private TextureViewSurfaceTextureListenerC15175a.a f59374cK;

    /* JADX INFO: renamed from: ik */
    private ImageView f59375ik;
    private Context mContext;

    /* JADX INFO: renamed from: com.kwad.components.core.page.splitLandingPage.view.a$a */
    public interface a {
        /* JADX INFO: renamed from: uQ */
        boolean mo64349uQ();
    }

    /* JADX INFO: renamed from: a */
    public final void m64359a(a aVar) {
        this.afI = aVar;
    }

    @SuppressLint({"ClickableViewAccessibility", "InflateParams"})
    public C13884a(Context context, C13882a c13882a) {
        if (context == null) {
            return;
        }
        Context contextWrapContextIfNeed = C15668m.wrapContextIfNeed(context);
        this.mContext = contextWrapContextIfNeed;
        this.afD = c13882a;
        WindowManager windowManager = (WindowManager) contextWrapContextIfNeed.getSystemService(AtomString.ATOM_EXT_window);
        this.afC = windowManager;
        if (windowManager == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.mContext).inflate(C14385R.layout.ksad_split_mini_video, (ViewGroup) null);
        this.f59371Dy = viewGroup;
        this.afE = (FrameLayout) viewGroup.findViewById(C14385R.id.ksad_split_texture);
        this.afF = (FrameLayout) this.f59371Dy.findViewById(C14385R.id.ksad_video_container);
        this.f59375ik = (ImageView) this.f59371Dy.findViewById(C14385R.id.ksad_video_first_frame_container);
        this.f59372Pa = (ImageView) this.f59371Dy.findViewById(C14385R.id.ksad_split_mini_close_btn);
        this.afE.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.core.page.splitLandingPage.view.a.1
            float afJ = 0.0f;
            float afK = 0.0f;

            /* JADX INFO: renamed from: top, reason: collision with root package name */
            float f79110top = 0.0f;
            float left = 0.0f;
            long afL = 0;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (C13884a.this.afH == null) {
                    return false;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.afJ = motionEvent.getRawX();
                    this.afK = motionEvent.getRawY();
                    this.left = C13884a.this.afH.x;
                    this.f79110top = C13884a.this.afH.y;
                    this.afL = SystemClock.elapsedRealtime();
                    System.out.println(" actionDownX " + this.afJ + " actionDownX " + this.afJ);
                } else {
                    if (motionEvent.getActionMasked() == 2) {
                        float rawX = motionEvent.getRawX() - this.afJ;
                        float rawY = motionEvent.getRawY() - this.afK;
                        if (Math.sqrt((rawX * rawX) + (rawY * rawY)) > 15.0d) {
                            C13884a.this.afH.x = (int) (this.left + rawX);
                            C13884a.this.afH.y = (int) (this.f79110top + rawY);
                            if (C13884a.this.afC != null) {
                                try {
                                    C13884a.this.afC.updateViewLayout(C13884a.this.f59371Dy, C13884a.this.afH);
                                } catch (Exception e) {
                                    C13589a.reportSdkCaughtException(e);
                                    C14994c.printStackTraceOnly(e);
                                }
                            }
                        }
                        return true;
                    }
                    if (motionEvent.getActionMasked() == 1) {
                        float rawX2 = motionEvent.getRawX() - this.afJ;
                        float rawY2 = motionEvent.getRawY() - this.afK;
                        float fElapsedRealtime = SystemClock.elapsedRealtime() - this.afL;
                        if (Math.sqrt((rawX2 * rawX2) + (rawY2 * rawY2)) < 15.0d && fElapsedRealtime > 30.0f && fElapsedRealtime < 300.0f && C13884a.this.afI != null && C13884a.this.afD != null && C15132a.m68802aL(C15136e.m69168eO(C13884a.this.afD.getAdTemplate()))) {
                            C13884a.this.afI.mo64349uQ();
                        }
                    }
                }
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: uP */
    public final void m64361uP() {
        this.afG.m64882af();
    }

    public final boolean isVisible() {
        return this.f59371Dy.getAlpha() > 0.0f;
    }

    /* JADX INFO: renamed from: uS */
    public final boolean m64362uS() {
        if (this.afD == null || this.afC == null) {
            return false;
        }
        m64356c(new KsAdVideoPlayConfig.Builder().videoSoundEnable(this.afD.getAdTemplate().mIsAudioEnable).build());
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.afD.getAdTemplate());
        int iM68783T = C15132a.m68783T(adInfoM69168eO);
        int iM68782S = C15132a.m68782S(adInfoM69168eO);
        Rect rect = new Rect();
        DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
        if (iM68783T > iM68782S) {
            int i = displayMetrics.widthPixels;
            rect.right = i;
            rect.left = i - C14445a.m66635a(this.mContext, 86.0f);
            int iM66635a = displayMetrics.heightPixels - C14445a.m66635a(this.mContext, 252.0f);
            rect.bottom = iM66635a;
            rect.top = iM66635a - C14445a.m66635a(this.mContext, 154.0f);
        } else {
            int i2 = displayMetrics.widthPixels;
            rect.right = i2;
            rect.left = i2 - C14445a.m66635a(this.mContext, 154.0f);
            int iM66635a2 = displayMetrics.heightPixels - C14445a.m66635a(this.mContext, 252.0f);
            rect.bottom = iM66635a2;
            rect.top = iM66635a2 - C14445a.m66635a(this.mContext, 86.0f);
        }
        rect.left -= C14445a.m66635a(this.mContext, 12.0f);
        int iM66635a3 = rect.right - C14445a.m66635a(this.mContext, 12.0f);
        rect.right = iM66635a3;
        WindowManager.LayoutParams layoutParams = this.afH;
        layoutParams.type = 1003;
        layoutParams.flags = 8;
        layoutParams.gravity = 51;
        layoutParams.format = 1;
        layoutParams.width = displayMetrics.widthPixels;
        layoutParams.height = displayMetrics.heightPixels;
        int i3 = rect.left;
        layoutParams.x = i3;
        layoutParams.y = rect.top;
        layoutParams.width = (iM66635a3 - i3) + C14445a.m66635a(this.mContext, 12.0f);
        this.afH.height = (rect.bottom - rect.top) + C14445a.m66635a(this.mContext, 12.0f);
        float f = (rect.left * displayMetrics.widthPixels) / ((r0 + r4) - rect.right);
        float f2 = (rect.top * displayMetrics.heightPixels) / ((r0 + r3) - rect.bottom);
        this.f59371Dy.setPivotX(f);
        this.f59371Dy.setPivotY(f2);
        this.f59371Dy.setAlpha(0.0f);
        if (this.afC != null) {
            try {
                if (this.f59371Dy.getWindowToken() == null) {
                    this.afC.addView(this.f59371Dy, this.afH);
                }
            } catch (Exception e) {
                C13589a.reportSdkCaughtException(e);
                C14994c.printStackTraceOnly(e);
            }
        }
        this.f59372Pa.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.splitLandingPage.view.a.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C13884a.this.m64361uP();
                C13884a.this.m64360aV(false).start();
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m64356c(@NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        final AdTemplate adTemplate = this.afD.getAdTemplate();
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        String url = C15132a.m68845bA(adInfoM69168eO).getUrl();
        if (!TextUtils.isEmpty(url)) {
            this.f59375ik.setImageDrawable(null);
            KSImageLoader.loadImage(this.f59375ik, url, adTemplate);
            this.f59375ik.setVisibility(0);
        } else {
            this.f59375ik.setVisibility(8);
        }
        String strM68775M = C15132a.m68775M(adInfoM69168eO);
        if (TextUtils.isEmpty(strM68775M)) {
            return;
        }
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175aM69300ft = AdVideoPlayerViewCache.getInstance().m69300ft(strM68775M);
        this.f59373cB = textureViewSurfaceTextureListenerC15175aM69300ft;
        if (textureViewSurfaceTextureListenerC15175aM69300ft == null) {
            this.f59373cB = new TextureViewSurfaceTextureListenerC15175a(this.mContext);
            C15132a.m68821ae(adInfoM69168eO);
            this.f59373cB.m69324a(new C14531b.a(adTemplate).m67014a(adTemplate.mVideoPlayerStatus).m67017dQ(C15136e.m69170eQ(adTemplate)).m67018dR(C15139h.m69207b(C15136e.m69169eP(adTemplate))).m67015b(new C14530a(adTemplate, System.currentTimeMillis())).m67013IG(), null);
            TextureViewSurfaceTextureListenerC15175a.a aVar = new TextureViewSurfaceTextureListenerC15175a.a() { // from class: com.kwad.components.core.page.splitLandingPage.view.a.3
                @Override // com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a.a
                /* JADX INFO: renamed from: a */
                public final InterfaceC15171c mo59087a(C14531b c14531b) {
                    if (!((Boolean) C14969e.m68212b(C14967c.aQq)).booleanValue() || !((Boolean) C14969e.m68212b(C14967c.aQr)).booleanValue()) {
                        return null;
                    }
                    C14006g c14006g = new C14006g(c14531b, adTemplate);
                    if (C14006g.isWaynePlayerReady()) {
                        return c14006g;
                    }
                    return null;
                }
            };
            this.f59374cK = aVar;
            this.f59373cB.setExternalPlayerListener(aVar);
            this.f59373cB.setVideoSoundEnable(ksAdVideoPlayConfig.isVideoSoundEnable());
            C14004e c14004e = new C14004e(this.mContext, adTemplate, this.f59373cB, ksAdVideoPlayConfig);
            this.afG = c14004e;
            c14004e.setDataFlowAutoStart(ksAdVideoPlayConfig.isDataFlowAutoStart());
            this.f59373cB.setController(this.afG);
            this.afG.setAutoRelease(false);
        } else {
            C14004e c14004e2 = (C14004e) textureViewSurfaceTextureListenerC15175aM69300ft.getController();
            this.afG = c14004e2;
            c14004e2.setAutoRelease(false);
            this.afG.getAdTemplate().mAdWebVideoPageShowing = true;
        }
        this.f59373cB.setVideoSoundEnable(ksAdVideoPlayConfig.isVideoSoundEnable());
        if (this.f59373cB.getParent() != null) {
            ((ViewGroup) this.f59373cB.getParent()).removeView(this.f59373cB);
        }
        if (this.afF.getTag() != null) {
            FrameLayout frameLayout = this.afF;
            frameLayout.removeView((View) frameLayout.getTag());
            this.afF.setTag(null);
        }
        this.afF.addView(this.f59373cB);
        this.afF.setTag(this.f59373cB);
        this.afG.setAlpha(0.01f);
        this.afG.setVideoPlayCallback(new ViewOnClickListenerC13995a.c() { // from class: com.kwad.components.core.page.splitLandingPage.view.a.4
            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: as */
            public final void mo59084as() {
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: d */
            public final void mo59086d(long j) {
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            public final void onVideoPlayStart() {
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: at */
            public final void mo59085at() {
                C13884a.this.m64361uP();
                C13884a.this.m64360aV(false).start();
            }
        });
    }

    /* JADX INFO: renamed from: uT */
    public final void m64363uT() {
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f59373cB;
        if (textureViewSurfaceTextureListenerC15175a == null || textureViewSurfaceTextureListenerC15175a.isPlaying()) {
            return;
        }
        this.afG.m64885xG();
    }

    /* JADX INFO: renamed from: aV */
    public final Animator m64360aV(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(C13981x.m64767h(this.f59371Dy, z), C13981x.m64767h(this.f59375ik, z));
        return animatorSet;
    }
}
