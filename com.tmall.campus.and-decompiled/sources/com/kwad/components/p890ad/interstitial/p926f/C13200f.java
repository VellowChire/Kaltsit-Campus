package com.kwad.components.p890ad.interstitial.p926f;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14005f;
import com.kwad.components.core.video.C14006g;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.components.p890ad.interstitial.p926f.C13197c;
import com.kwad.components.p890ad.interstitial.report.C13209a;
import com.kwad.components.p890ad.interstitial.report.C13210b;
import com.kwad.components.p890ad.interstitial.report.C13212d;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.core.videocache.C15197f;
import com.kwad.sdk.core.videocache.p1131c.C15190a;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.KSFrameLayout;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13200f extends C13196b implements InterfaceC15645d {

    /* JADX INFO: renamed from: cB */
    private TextureViewSurfaceTextureListenerC15175a f56075cB;

    /* JADX INFO: renamed from: cK */
    private TextureViewSurfaceTextureListenerC15175a.a f56076cK;

    /* JADX INFO: renamed from: ce */
    @NonNull
    private KsAdVideoPlayConfig f56077ce;

    /* JADX INFO: renamed from: cv */
    private List<Integer> f56078cv;

    /* JADX INFO: renamed from: fT */
    private KSFrameLayout f56079fT;

    /* JADX INFO: renamed from: ik */
    private ImageView f56080ik;
    protected AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    @NonNull
    protected Context mContext;

    /* JADX INFO: renamed from: mN */
    private C13197c f56082mN;

    /* JADX INFO: renamed from: nM */
    private KSFrameLayout f56083nM;

    /* JADX INFO: renamed from: nN */
    private C14005f f56084nN;

    @Nullable
    private boolean mIsAudioEnable = false;

    /* JADX INFO: renamed from: iq */
    private final ViewOnClickListenerC13995a.a f56081iq = new ViewOnClickListenerC13995a.a() { // from class: com.kwad.components.ad.interstitial.f.f.4
        /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
        @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.a
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void mo59670a(int i, C15557al.a aVar) {
            final int i2;
            int i3;
            boolean z = false;
            if (i == 1) {
                i2 = 13;
            } else if (i == 2) {
                i2 = 82;
            } else {
                if (i == 3) {
                    i2 = 83;
                    z = true;
                    i3 = 1;
                    C13200f.this.getContext();
                    int i4 = C15564as.m71004VM() ? 2 : 1;
                    C13209a.m60492eV().m60495a(C13200f.this.mAdTemplate, 1L, i2);
                    C13606a.m63178a(new C13606a.a(C13200f.this.getContext()).m63206aJ(C13200f.this.mAdTemplate).m63229b(C13200f.this.mApkDownloadHelper).m63210aN(i3).m63221as(z).m63223au(true).m63209aM(i2).m63230d(aVar).m63211aO(i4).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.interstitial.f.f.4.1
                        @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                        public final void onAdClicked() {
                            C13200f.this.m60422o(i2);
                        }
                    }));
                }
                i2 = 108;
            }
            i3 = 2;
            C13200f.this.getContext();
            if (C15564as.m71004VM()) {
            }
            C13209a.m60492eV().m60495a(C13200f.this.mAdTemplate, 1L, i2);
            C13606a.m63178a(new C13606a.a(C13200f.this.getContext()).m63206aJ(C13200f.this.mAdTemplate).m63229b(C13200f.this.mApkDownloadHelper).m63210aN(i3).m63221as(z).m63223au(true).m63209aM(i2).m63230d(aVar).m63211aO(i4).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.interstitial.f.f.4.1
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    C13200f.this.m60422o(i2);
                }
            }));
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f56083nM = (KSFrameLayout) getRootView().findViewById(C14385R.id.ksad_container);
        this.f56079fT = (KSFrameLayout) getRootView().findViewById(C14385R.id.ksad_video_container);
        this.f56080ik = (ImageView) getRootView().findViewById(C14385R.id.ksad_video_first_frame_container);
        this.f56079fT.setVisibility(4);
        this.mContext = getContext();
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.C13196b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13197c c13197c = (C13197c) m70400SB();
        this.f56082mN = c13197c;
        this.f56077ce = c13197c.f56000ce;
        AdTemplate adTemplate = c13197c.mAdTemplate;
        this.mAdTemplate = adTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.mAdInfo = adInfoM69168eO;
        List<Integer> listM68892bv = C15132a.m68892bv(adInfoM69168eO);
        this.f56078cv = listM68892bv;
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f56082mN.f55999cB;
        this.f56075cB = textureViewSurfaceTextureListenerC15175a;
        textureViewSurfaceTextureListenerC15175a.setTag(listM68892bv);
        C14005f c14005f = new C14005f(this.mContext, this.mAdTemplate, this.f56075cB);
        this.f56084nN = c14005f;
        c14005f.setDataFlowAutoStart(this.f56077ce.isDataFlowAutoStart());
        this.f56084nN.setAdClickListener(this.f56081iq);
        this.f56084nN.m64809xl();
        this.mApkDownloadHelper = this.f56082mN.mApkDownloadHelper;
        m60420eE();
        float dimension = getContext().getResources().getDimension(C14385R.dimen.ksad_interstitial_card_radius);
        this.f56079fT.setRadius(dimension, dimension, 0.0f, 0.0f);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f56082mN.f56013mV = null;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: renamed from: eE */
    private void m60420eE() {
        String strM69384fx;
        this.mIsAudioEnable = this.f56077ce.isVideoSoundEnable();
        String url = C15132a.m68845bA(this.mAdInfo).getUrl();
        if (!TextUtils.isEmpty(url)) {
            this.f56080ik.setImageDrawable(null);
            KSImageLoader.loadImage(this.f56080ik, url, this.mAdTemplate);
            this.f56080ik.setVisibility(0);
        } else {
            this.f56080ik.setVisibility(8);
        }
        int iM68098Ga = C14969e.m68098Ga();
        String strM68775M = C15132a.m68775M(this.mAdInfo);
        if (TextUtils.isEmpty(strM68775M)) {
            return;
        }
        if (iM68098Ga < 0) {
            File fileM68332cO = C15000a.m68327Lx().m68332cO(strM68775M);
            if (fileM68332cO == null || !fileM68332cO.exists()) {
                strM68775M = null;
            } else {
                strM69384fx = fileM68332cO.getAbsolutePath();
                strM68775M = strM69384fx;
            }
        } else if (iM68098Ga != 0) {
            C15197f c15197fM69351cm = C15190a.m69351cm(this.mContext);
            if (C14969e.m68138Jp()) {
                int iM68098Ga2 = C14969e.m68098Ga();
                if (!c15197fM69351cm.m69386fz(strM68775M)) {
                    if (c15197fM69351cm.m69382a(strM68775M, iM68098Ga2 * 1024, new C15072a.a(), null)) {
                        strM69384fx = c15197fM69351cm.m69384fx(strM68775M);
                    }
                } else {
                    strM69384fx = c15197fM69351cm.m69384fx(strM68775M);
                }
                strM68775M = strM69384fx;
            } else {
                strM68775M = c15197fM69351cm.m69384fx(strM68775M);
            }
        }
        if (TextUtils.isEmpty(strM68775M)) {
            return;
        }
        this.f56075cB.m69324a(new C14531b.a(this.mAdTemplate).m67017dQ(strM68775M).m67018dR(C15139h.m69207b(C15136e.m69169eP(this.mAdTemplate))).m67014a(this.mAdTemplate.mVideoPlayerStatus).m67015b(new C14530a(this.mAdTemplate, System.currentTimeMillis())).m67013IG(), null);
        TextureViewSurfaceTextureListenerC15175a.a aVar = new TextureViewSurfaceTextureListenerC15175a.a() { // from class: com.kwad.components.ad.interstitial.f.f.1
            @Override // com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC15171c mo59087a(C14531b c14531b) {
                if (!((Boolean) C14969e.m68212b(C14967c.aQq)).booleanValue() || !((Boolean) C14969e.m68212b(C14967c.aQr)).booleanValue()) {
                    return null;
                }
                C14006g c14006g = new C14006g(c14531b, C13200f.this.mAdTemplate);
                if (C14006g.isWaynePlayerReady()) {
                    return c14006g;
                }
                return null;
            }
        };
        this.f56076cK = aVar;
        this.f56075cB.setExternalPlayerListener(aVar);
        this.f56075cB.setVideoSoundEnable(this.mIsAudioEnable);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C13212d.m60520fb().m60521I(this.mAdTemplate);
        this.f56084nN.setVideoPlayCallback(new C14005f.a() { // from class: com.kwad.components.ad.interstitial.f.f.2

            /* JADX INFO: renamed from: eV */
            private boolean f56086eV = false;

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: d */
            public final void mo59086d(long j) {
                C13200f.this.m60417c(j);
                Iterator<ViewOnClickListenerC13995a.c> it = C13200f.this.f56082mN.f56015mX.iterator();
                while (it.hasNext()) {
                    it.next().mo59086d(j);
                }
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            public final void onVideoPlayStart() {
                C14552c.m67160ct(C13200f.this.mAdTemplate);
                C13212d.m60520fb().m60523b(C13200f.this.mAdTemplate, System.currentTimeMillis() - jCurrentTimeMillis);
                C13210b.m60500eX().m60501B(C13200f.this.mAdTemplate);
                if (!C13200f.this.f56082mN.f56009mR && C13200f.this.f56082mN.f56004ls != null) {
                    C13200f.this.f56082mN.f56004ls.onVideoPlayStart();
                }
                Iterator<ViewOnClickListenerC13995a.c> it = C13200f.this.f56082mN.f56015mX.iterator();
                while (it.hasNext()) {
                    it.next().onVideoPlayStart();
                }
                C13200f.this.f56082mN.f56017mZ = false;
            }

            @Override // com.kwad.components.core.video.C14005f.a
            public final void onVideoPlayError(int i, int i2) {
                C13212d.m60520fb().m60522b(C13200f.this.mAdTemplate, i, String.valueOf(i2));
                if (C13200f.this.f56082mN.f56004ls != null) {
                    C13200f.this.f56082mN.f56004ls.onVideoPlayError(i, i2);
                }
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: as */
            public final void mo59084as() {
                if (!this.f56086eV) {
                    this.f56086eV = true;
                    C13823a.m64115vL().m64118a(C13200f.this.mAdTemplate, System.currentTimeMillis(), 0);
                }
                Iterator<ViewOnClickListenerC13995a.c> it = C13200f.this.f56082mN.f56015mX.iterator();
                while (it.hasNext()) {
                    it.next().mo59084as();
                }
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: at */
            public final void mo59085at() {
                C14552c.m67161cu(C13200f.this.mAdTemplate);
                if (!C13200f.this.f56082mN.f56009mR && C13200f.this.f56082mN.f56004ls != null) {
                    C13200f.this.f56082mN.f56004ls.onVideoPlayEnd();
                }
                Iterator<ViewOnClickListenerC13995a.c> it = C13200f.this.f56082mN.f56015mX.iterator();
                while (it.hasNext()) {
                    it.next().mo59085at();
                }
                C13200f.this.f56082mN.f56017mZ = true;
            }
        });
        this.f56075cB.setController(this.f56084nN);
        this.f56079fT.setClickable(true);
        new GestureDetectorOnGestureListenerC15649h(this.f56079fT.getContext(), this.f56079fT, this);
        this.f56079fT.addView(this.f56075cB);
        this.f56082mN.f56013mV = new C13197c.e() { // from class: com.kwad.components.ad.interstitial.f.f.3
            @Override // com.kwad.components.p890ad.interstitial.p926f.C13197c.e
            /* JADX INFO: renamed from: ej */
            public final void mo60364ej() {
                if (C13200f.this.f56075cB != null) {
                    C13200f.this.f56075cB.restart();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m60417c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f56078cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.f56078cv.iterator();
        while (it.hasNext()) {
            if (iCeil >= it.next().intValue()) {
                C14552c.m67124a(this.mAdTemplate, iCeil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m60422o(long j) {
        C13197c c13197c = this.f56082mN;
        c13197c.f56007mP = true;
        c13197c.m60345c(1L, j);
    }

    /* JADX INFO: renamed from: c */
    private C13197c.c m60415c(View view, boolean z) {
        return new C13197c.c(view.getContext()).m60361l(z).m60354a(this.f56083nM.getTouchCoords()).m60352W(3).m60353X(85);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        this.f56082mN.m60340a(m60415c(view, true));
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.f56082mN.mAdTemplate, f, f2, f3, f4)) {
            this.f56082mN.m60340a(m60415c(view, false));
        }
    }
}
