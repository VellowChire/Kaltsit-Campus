package com.kwad.components.core.widget;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.RunnableC13982y;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14004e;
import com.kwad.components.core.video.C14006g;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.C15142b;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.core.video.videoview.AdVideoPlayerViewCache;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.core.view.ScaleAnimSeekBar;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15597bw;
import com.kwad.sdk.widget.RatioFrameLayout;
import com.kwad.sdk.wrapper.C15668m;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class FeedVideoView extends AbstractDialogInterfaceOnDismissListenerC14206b<AdResultData, AdTemplate> implements NestedScrollingChild {
    private C14004e afG;
    private NestedScrollingChildHelper afp;
    private ViewGroup ahK;
    private RatioFrameLayout avH;
    private TextView avI;
    private TextView avJ;
    private TextView avK;
    private View avL;
    private KSCornerImageView avM;
    private TextView avN;
    private ScaleAnimSeekBar avO;
    private ImageView avP;
    private ImageView avQ;
    private ImageView avR;
    private ViewGroup avS;
    private ViewGroup avT;
    private TextView avU;
    private ViewGroup avV;
    private int avW;
    private boolean avX;
    private boolean avY;
    private long avZ;
    private boolean awa;
    private KsAdVideoPlayConfig awb;
    private InterfaceC14196a awc;
    private View awd;
    private boolean awe;
    private Runnable awf;
    private RunnableC13982y awg;

    /* JADX INFO: renamed from: cB */
    private TextureViewSurfaceTextureListenerC15175a f59515cB;

    /* JADX INFO: renamed from: cK */
    private TextureViewSurfaceTextureListenerC15175a.a f59516cK;

    /* JADX INFO: renamed from: cv */
    private List<Integer> f59517cv;

    /* JADX INFO: renamed from: en */
    private KsAppDownloadListener f59518en;

    /* JADX INFO: renamed from: gh */
    private View.OnClickListener f59519gh;

    /* JADX INFO: renamed from: hW */
    private TextView f59520hW;

    /* JADX INFO: renamed from: ik */
    private ImageView f59521ik;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: com.kwad.components.core.widget.FeedVideoView$a */
    public interface InterfaceC14196a {
        /* JADX INFO: renamed from: uh */
        void mo64285uh();

        /* JADX INFO: renamed from: ui */
        void mo64286ui();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m65402a(FeedVideoView feedVideoView, boolean z) {
        feedVideoView.awe = true;
        return true;
    }

    public FeedVideoView(@NonNull Context context) {
        super(context);
        this.avW = 100;
        Runnable runnable = new Runnable() { // from class: com.kwad.components.core.widget.FeedVideoView.7
            @Override // java.lang.Runnable
            public final void run() {
                FeedVideoView.this.avS.setVisibility(8);
                FeedVideoView.this.avR.setVisibility(8);
                if (FeedVideoView.this.afG != null) {
                    FeedVideoView.this.afG.m64798be(true);
                }
            }
        };
        this.awf = runnable;
        this.awg = new RunnableC13982y(runnable);
    }

    public FeedVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.avW = 100;
        Runnable runnable = new Runnable() { // from class: com.kwad.components.core.widget.FeedVideoView.7
            @Override // java.lang.Runnable
            public final void run() {
                FeedVideoView.this.avS.setVisibility(8);
                FeedVideoView.this.avR.setVisibility(8);
                if (FeedVideoView.this.afG != null) {
                    FeedVideoView.this.afG.m64798be(true);
                }
            }
        };
        this.awf = runnable;
        this.awg = new RunnableC13982y(runnable);
    }

    public FeedVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.avW = 100;
        Runnable runnable = new Runnable() { // from class: com.kwad.components.core.widget.FeedVideoView.7
            @Override // java.lang.Runnable
            public final void run() {
                FeedVideoView.this.avS.setVisibility(8);
                FeedVideoView.this.avR.setVisibility(8);
                if (FeedVideoView.this.afG != null) {
                    FeedVideoView.this.afG.m64798be(true);
                }
            }
        };
        this.awf = runnable;
        this.awg = new RunnableC13982y(runnable);
    }

    public void setWindowFullScreenListener(InterfaceC14196a interfaceC14196a) {
        this.awc = interfaceC14196a;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: bC */
    public final void mo59625bC() {
        this.afp = new NestedScrollingChildHelper(this);
        RatioFrameLayout ratioFrameLayout = (RatioFrameLayout) findViewById(C14385R.id.ksad_video_container);
        this.avH = ratioFrameLayout;
        ratioFrameLayout.setRatio(0.5600000023841858d);
        this.f59521ik = (ImageView) findViewById(C14385R.id.ksad_video_first_frame_container);
        this.f59520hW = (TextView) findViewById(C14385R.id.ksad_video_text_below);
        ScaleAnimSeekBar scaleAnimSeekBar = (ScaleAnimSeekBar) findViewById(C14385R.id.ksad_web_video_seek_bar);
        this.avO = scaleAnimSeekBar;
        scaleAnimSeekBar.setMaxProgress(100);
        this.avO.setMinProgress(0);
        this.avK = (TextView) findViewById(C14385R.id.ksad_video_text_below_action_bar);
        this.avL = findViewById(C14385R.id.ksad_video_text_below_action_icon_layout);
        this.avN = (TextView) findViewById(C14385R.id.ksad_video_text_below_action_title);
        this.avM = (KSCornerImageView) findViewById(C14385R.id.ksad_video_text_below_action_icon);
        this.avI = (TextView) findViewById(C14385R.id.ksad_video_control_play_total);
        this.avJ = (TextView) findViewById(C14385R.id.ksad_video_control_play_duration);
        this.avP = (ImageView) findViewById(C14385R.id.ksad_video_control_play_button);
        this.avR = (ImageView) findViewById(C14385R.id.ksad_video_control_play_status);
        this.avQ = (ImageView) findViewById(C14385R.id.ksad_video_control_fullscreen);
        this.avS = (ViewGroup) findViewById(C14385R.id.ksad_video_control_container);
        this.avV = (ViewGroup) findViewById(C14385R.id.ksad_feed_video_container);
        this.avT = (ViewGroup) findViewById(C14385R.id.ksad_video_control_fullscreen_container);
        this.avU = (TextView) findViewById(C14385R.id.ksad_video_control_fullscreen_title);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public int getLayoutId() {
        return C14385R.layout.ksad_feed_video;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: d */
    public final void mo59628d(@NonNull AdResultData adResultData) {
        super.mo59628d(adResultData);
    }

    private KsAppDownloadListener getAppDownloadListener() {
        if (this.f59518en == null) {
            this.f59518en = new AbstractC15004a() { // from class: com.kwad.components.core.widget.FeedVideoView.1
                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    FeedVideoView.this.avK.setText(C15132a.m68801aK(FeedVideoView.this.mAdInfo));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    FeedVideoView.this.avK.setText(C15132a.m68987eF(i));
                }

                @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
                public final void onPaused(int i) {
                    FeedVideoView.this.avK.setText(C15132a.m68988eG(i));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    FeedVideoView.this.avK.setText(C15132a.m68907cK(FeedVideoView.this.mAdTemplate));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    FeedVideoView.this.avK.setText(C15132a.m68801aK(FeedVideoView.this.mAdInfo));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    FeedVideoView.this.avK.setText(C15132a.m68822af(FeedVideoView.this.mAdInfo));
                }
            };
        }
        return this.f59518en;
    }

    /* JADX INFO: renamed from: a */
    public final void m65426a(@NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig, C13609d c13609d) {
        this.mApkDownloadHelper = c13609d;
        this.awe = false;
        C15142b c15142bM68845bA = C15132a.m68845bA(this.mAdInfo);
        this.awb = ksAdVideoPlayConfig;
        String url = c15142bM68845bA.getUrl();
        if (!TextUtils.isEmpty(url)) {
            this.f59521ik.setImageDrawable(null);
            KSImageLoader.loadImage(this.f59521ik, url, this.mAdTemplate);
            this.f59521ik.setVisibility(0);
        } else {
            this.f59521ik.setVisibility(8);
        }
        this.f59517cv = C15132a.m68892bv(this.mAdInfo);
        String strM68775M = C15132a.m68775M(this.mAdInfo);
        if (TextUtils.isEmpty(strM68775M)) {
            return;
        }
        this.f59515cB = AdVideoPlayerViewCache.getInstance().m69300ft(strM68775M);
        if (C15132a.m68839aw(this.mAdInfo)) {
            this.f59520hW.setVisibility(8);
            View view = this.avL;
            if (view != null) {
                view.setVisibility(0);
                this.avK.setText(C15132a.m68801aK(this.mAdInfo));
                this.avN.setText(C15132a.m68945cs(this.mAdInfo));
                KSImageLoader.loadAppIcon(this.avM, C15132a.m68948cv(this.mAdInfo), this.mAdTemplate, 4);
                C13609d c13609d2 = this.mApkDownloadHelper;
                if (c13609d2 != null) {
                    c13609d2.m63299b(getAppDownloadListener());
                }
                this.avK.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        if (FeedVideoView.this.f59519gh != null) {
                            FeedVideoView.this.f59519gh.onClick(view2);
                        }
                    }
                });
            }
        } else {
            View view2 = this.avL;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            this.f59520hW.setVisibility(0);
        }
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f59515cB;
        if (textureViewSurfaceTextureListenerC15175a == null) {
            this.f59515cB = new TextureViewSurfaceTextureListenerC15175a(getContext());
            C15132a.m68821ae(this.mAdInfo);
            this.f59515cB.m69324a(new C14531b.a(this.mAdTemplate).m67014a(this.mAdTemplate.mVideoPlayerStatus).m67017dQ(C15136e.m69170eQ(this.mAdTemplate)).m67018dR(C15139h.m69207b(C15136e.m69169eP(this.mAdTemplate))).m67015b(new C14530a(this.mAdTemplate, System.currentTimeMillis())).m67013IG(), null);
            TextureViewSurfaceTextureListenerC15175a.a aVar = new TextureViewSurfaceTextureListenerC15175a.a() { // from class: com.kwad.components.core.widget.FeedVideoView.6
                @Override // com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a.a
                /* JADX INFO: renamed from: a */
                public final InterfaceC15171c mo59087a(C14531b c14531b) {
                    if (!((Boolean) C14969e.m68212b(C14967c.aQq)).booleanValue() || !((Boolean) C14969e.m68212b(C14967c.aQr)).booleanValue()) {
                        return null;
                    }
                    C14006g c14006g = new C14006g(c14531b, FeedVideoView.this.mAdTemplate);
                    if (C14006g.isWaynePlayerReady()) {
                        return c14006g;
                    }
                    return null;
                }
            };
            this.f59516cK = aVar;
            this.f59515cB.setExternalPlayerListener(aVar);
            C14004e c14004e = new C14004e(this.mContext, this.mAdTemplate, this.f59515cB, ksAdVideoPlayConfig);
            this.afG = c14004e;
            c14004e.setDataFlowAutoStart(ksAdVideoPlayConfig.isDataFlowAutoStart());
            this.f59515cB.setController(this.afG);
            this.afG.setAutoRelease(false);
            if (C14969e.m68133Jk() == 2) {
                AdVideoPlayerViewCache.getInstance().m69299a(strM68775M, this.f59515cB);
            }
        } else {
            if (textureViewSurfaceTextureListenerC15175a.getTag() != null) {
                try {
                    this.f59517cv = (List) this.f59515cB.getTag();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C14004e c14004e2 = (C14004e) this.f59515cB.getController();
            this.afG = c14004e2;
            c14004e2.setAutoRelease(false);
            this.afG.getAdTemplate().mAdWebVideoPageShowing = true;
        }
        this.f59515cB.setVideoSoundEnable(ksAdVideoPlayConfig.isVideoSoundEnable());
        if (this.f59515cB.getParent() != null) {
            ((ViewGroup) this.f59515cB.getParent()).removeView(this.f59515cB);
            this.afG.m64883xD();
        }
        if (this.avH.getTag() != null) {
            RatioFrameLayout ratioFrameLayout = this.avH;
            ratioFrameLayout.removeView((View) ratioFrameLayout.getTag());
            this.avH.setTag(null);
        }
        this.avH.addView(this.f59515cB);
        this.avH.setTag(this.f59515cB);
        this.avS.setVisibility(8);
        this.avR.setVisibility(8);
        if (this.mAdInfo.adConversionInfo.h5Type == 1) {
            this.f59520hW.setVisibility(8);
        } else {
            this.f59520hW.setVisibility(0);
            this.f59520hW.setText(this.mAdInfo.adBaseInfo.adDescription);
        }
        m65400a(this.afG, this.f59515cB);
    }

    /* JADX INFO: renamed from: a */
    private void m65400a(ViewOnClickListenerC13995a viewOnClickListenerC13995a, final TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a) {
        this.avV.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (FeedVideoView.this.avS.getVisibility() == 8) {
                    if (!FeedVideoView.this.f59515cB.isCompleted()) {
                        FeedVideoView.this.avS.setVisibility(0);
                        FeedVideoView.this.avR.setVisibility(0);
                        if (FeedVideoView.this.afG != null) {
                            FeedVideoView.this.afG.m64798be(false);
                        }
                        if (FeedVideoView.this.getHandler() != null) {
                            FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.awf);
                            FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.awg, 5000L);
                            return;
                        }
                        return;
                    }
                    if (FeedVideoView.this.avW == 101) {
                        FeedVideoView.this.avS.setVisibility(0);
                        FeedVideoView.this.avR.setVisibility(8);
                        if (FeedVideoView.this.afG != null) {
                            FeedVideoView.this.afG.m64798be(false);
                        }
                        if (FeedVideoView.this.getHandler() != null) {
                            FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.awf);
                            FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.awg, 5000L);
                            return;
                        }
                        return;
                    }
                    if (FeedVideoView.this.f59519gh != null) {
                        FeedVideoView.this.f59519gh.onClick(view);
                        return;
                    }
                    return;
                }
                if (FeedVideoView.this.getHandler() != null) {
                    FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.awf);
                    if (FeedVideoView.this.awa) {
                        return;
                    }
                    FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.awg, 1000L);
                }
            }
        });
        viewOnClickListenerC13995a.setVideoPlayCallback(new ViewOnClickListenerC13995a.c() { // from class: com.kwad.components.core.widget.FeedVideoView.9

            /* JADX INFO: renamed from: eV */
            private boolean f59522eV = false;

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: d */
            public final void mo59086d(long j) {
                FeedVideoView.this.m65406c(j);
                float duration = (j * 100.0f) / textureViewSurfaceTextureListenerC15175a.getDuration();
                if (!FeedVideoView.this.awa) {
                    FeedVideoView.this.avO.setProgress((int) duration);
                    FeedVideoView.this.avJ.setText(C15597bw.m71271aw(j));
                }
                FeedVideoView.this.avI.setText(C15597bw.m71271aw(textureViewSurfaceTextureListenerC15175a.getDuration()));
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            public final void onVideoPlayStart() {
                if (!FeedVideoView.this.awe) {
                    FeedVideoView.m65402a(FeedVideoView.this, true);
                    if (C15132a.m68836at(FeedVideoView.this.mAdInfo) != 0) {
                        FeedVideoView.this.f59515cB.setVideoSoundEnable(true ^ C15132a.m68838av(FeedVideoView.this.mAdInfo));
                    }
                    if (C15132a.m68836at(FeedVideoView.this.mAdInfo) != 0) {
                        FeedVideoView.this.f59515cB.setLooping(C15132a.m68837au(FeedVideoView.this.mAdInfo));
                    }
                }
                C14552c.m67160ct(FeedVideoView.this.mAdTemplate);
                FeedVideoView.this.avI.setText(C15597bw.m71271aw(textureViewSurfaceTextureListenerC15175a.getDuration()));
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: as */
            public final void mo59084as() {
                if (!FeedVideoView.this.awe) {
                    FeedVideoView.m65402a(FeedVideoView.this, true);
                    if (C15132a.m68836at(FeedVideoView.this.mAdInfo) != 0) {
                        FeedVideoView.this.f59515cB.setVideoSoundEnable(!C15132a.m68838av(FeedVideoView.this.mAdInfo));
                    }
                    if (C15132a.m68836at(FeedVideoView.this.mAdInfo) != 0) {
                        FeedVideoView.this.f59515cB.setLooping(C15132a.m68837au(FeedVideoView.this.mAdInfo));
                    }
                }
                if (this.f59522eV) {
                    return;
                }
                this.f59522eV = true;
                C13823a.m64115vL().m64118a(FeedVideoView.this.mAdTemplate, System.currentTimeMillis(), 1);
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: at */
            public final void mo59085at() {
                C14552c.m67161cu(FeedVideoView.this.mAdTemplate);
                FeedVideoView.this.avS.setVisibility(8);
                FeedVideoView.this.avR.setVisibility(8);
                FeedVideoView.this.avO.setProgress(100);
                FeedVideoView.this.avJ.setText(C15597bw.m71271aw(textureViewSurfaceTextureListenerC15175a.getDuration()));
            }
        });
        this.afG.setAdClickListener(new ViewOnClickListenerC13995a.a() { // from class: com.kwad.components.core.widget.FeedVideoView.10
            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.a
            /* JADX INFO: renamed from: a */
            public final void mo59670a(int i, C15557al.a aVar) {
                int i2 = MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE;
                int i3 = 2;
                boolean z = false;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            i2 = C15132a.m68836at(FeedVideoView.this.mAdInfo) != 0 ? 50 : 83;
                            i3 = 1;
                            z = true;
                        } else if (C15132a.m68836at(FeedVideoView.this.mAdInfo) == 0) {
                            i2 = 108;
                        }
                    } else if (C15132a.m68836at(FeedVideoView.this.mAdInfo) == 0) {
                        i2 = 82;
                    }
                } else if (C15132a.m68836at(FeedVideoView.this.mAdInfo) == 0) {
                    i2 = 13;
                }
                C13606a.m63178a(new C13606a.a(FeedVideoView.this.getContext()).m63206aJ(FeedVideoView.this.mAdTemplate).m63226ax(true).m63229b(FeedVideoView.this.mApkDownloadHelper).m63210aN(i3).m63221as(z).m63223au(true).m63209aM(i2).m63230d(aVar).m63200a(new C13606a.b() { // from class: com.kwad.components.core.widget.FeedVideoView.10.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                        FeedVideoView.this.m65477zN();
                    }
                }));
            }
        });
        this.avO.setOnSeekBarChangeListener(new ScaleAnimSeekBar.InterfaceC15213a() { // from class: com.kwad.components.core.widget.FeedVideoView.11
            @Override // com.kwad.sdk.core.view.ScaleAnimSeekBar.InterfaceC15213a
            /* JADX INFO: renamed from: a */
            public final void mo65432a(ScaleAnimSeekBar scaleAnimSeekBar, boolean z) {
                if (z) {
                    FeedVideoView.this.avO.m69455bL(true);
                    FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.awg);
                    FeedVideoView.this.awa = true;
                    FeedVideoView.this.avJ.setText(C15597bw.m71271aw((int) ((textureViewSurfaceTextureListenerC15175a.getDuration() * ((long) scaleAnimSeekBar.getProgress())) / ((long) scaleAnimSeekBar.getMaxProgress()))));
                }
            }

            @Override // com.kwad.sdk.core.view.ScaleAnimSeekBar.InterfaceC15213a
            /* JADX INFO: renamed from: zV */
            public final void mo65433zV() {
                FeedVideoView.this.avO.m69455bL(true);
                FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.awg);
                FeedVideoView.this.awa = true;
            }

            @Override // com.kwad.sdk.core.view.ScaleAnimSeekBar.InterfaceC15213a
            /* JADX INFO: renamed from: a */
            public final void mo65431a(ScaleAnimSeekBar scaleAnimSeekBar) {
                FeedVideoView.this.avO.m69455bL(false);
                textureViewSurfaceTextureListenerC15175a.seekTo((int) ((textureViewSurfaceTextureListenerC15175a.getDuration() * ((long) scaleAnimSeekBar.getProgress())) / ((long) scaleAnimSeekBar.getMaxProgress())));
                if (FeedVideoView.this.getHandler() != null) {
                    FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.awg);
                    FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.awg, 5000L);
                }
                FeedVideoView.this.awa = false;
            }
        });
        this.avP.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (textureViewSurfaceTextureListenerC15175a.isPaused() || textureViewSurfaceTextureListenerC15175a.isIdle()) {
                    FeedVideoView.this.afG.m64885xG();
                    FeedVideoView.this.avP.setImageDrawable(FeedVideoView.this.getResources().getDrawable(C14385R.drawable.ksad_video_player_pause_btn));
                    FeedVideoView.this.avR.setImageDrawable(FeedVideoView.this.getResources().getDrawable(C14385R.drawable.ksad_video_player_pause_center));
                } else if (textureViewSurfaceTextureListenerC15175a.isPlaying()) {
                    FeedVideoView.this.afG.m64884xF();
                    FeedVideoView.this.avR.setVisibility(0);
                    FeedVideoView.this.avR.setImageDrawable(FeedVideoView.this.getContext().getResources().getDrawable(C14385R.drawable.ksad_video_play_176));
                    FeedVideoView.this.avP.setImageDrawable(FeedVideoView.this.getContext().getResources().getDrawable(C14385R.drawable.ksad_video_player_play_btn));
                }
                if (FeedVideoView.this.getHandler() != null) {
                    FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.awg);
                    FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.awg, 5000L);
                }
            }
        });
        this.avR.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (!FeedVideoView.this.f59515cB.isPaused() && !FeedVideoView.this.f59515cB.isIdle()) {
                    if (FeedVideoView.this.f59515cB.isPlaying()) {
                        FeedVideoView.this.m65429xj();
                    }
                } else {
                    FeedVideoView.this.m65428uT();
                }
                if (FeedVideoView.this.getHandler() != null) {
                    FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.awg);
                    FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.awg, 5000L);
                }
            }
        });
        this.avT.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedVideoView.this.m65424zT();
            }
        });
        this.avQ.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (FeedVideoView.this.avW == 100) {
                    FeedVideoView.this.m65423zS();
                } else if (FeedVideoView.this.avW == 101) {
                    FeedVideoView.this.m65424zT();
                }
            }
        });
    }

    /* JADX INFO: renamed from: uT */
    public final void m65428uT() {
        this.afG.m64885xG();
        this.afG.setVisibility(0);
        this.afG.setAlpha(1.0f);
        this.avP.setImageDrawable(getContext().getResources().getDrawable(C14385R.drawable.ksad_video_player_pause_btn));
        this.avR.setImageDrawable(getContext().getResources().getDrawable(C14385R.drawable.ksad_video_player_pause_center));
    }

    /* JADX INFO: renamed from: xj */
    public final void m65429xj() {
        this.afG.m64884xF();
        this.avR.setVisibility(0);
        this.avR.setImageDrawable(getContext().getResources().getDrawable(C14385R.drawable.ksad_video_play_176));
        this.avP.setImageDrawable(getContext().getResources().getDrawable(C14385R.drawable.ksad_video_player_play_btn));
    }

    /* JADX INFO: renamed from: uP */
    public final void m65427uP() {
        this.afG.m64883xD();
    }

    public final boolean isComplete() {
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f59515cB;
        if (textureViewSurfaceTextureListenerC15175a != null) {
            return textureViewSurfaceTextureListenerC15175a.isCompleted();
        }
        return true;
    }

    /* JADX INFO: renamed from: zR */
    private boolean m65422zR() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.avZ;
        if (j > 888) {
            this.avZ = jElapsedRealtime;
        }
        return j > 888;
    }

    public void setUIWithStateAndMode(int i) {
        if (i == 101) {
            this.avQ.setImageDrawable(getContext().getResources().getDrawable(C14385R.drawable.ksad_video_player_exit_fullscreen_btn));
        } else {
            this.avQ.setImageDrawable(getContext().getResources().getDrawable(C14385R.drawable.ksad_video_player_fullscreen_btn));
        }
        this.avW = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zS */
    public void m65423zS() {
        InterfaceC14196a interfaceC14196a = this.awc;
        if (interfaceC14196a != null) {
            interfaceC14196a.mo64285uh();
        }
        if ((this.avW == 100) && m65422zR()) {
            this.avT.setVisibility(0);
            this.avU.setText(this.mAdInfo.adBaseInfo.adDescription);
            boolean z = C15132a.m68783T(this.mAdInfo) > C15132a.m68782S(this.mAdInfo);
            this.avX = C15564as.m71005dC(getContext());
            getContext();
            this.avY = C15564as.m71004VM();
            if (!z) {
                C15564as.m71007dE(getContext());
            } else {
                C15564as.m71008dF(getContext());
            }
            ViewGroup viewGroup = (ViewGroup) this.avV.getParent();
            this.ahK = viewGroup;
            if (viewGroup != null) {
                viewGroup.removeView(this.avV);
                View view = new View(this.avV.getContext());
                this.awd = view;
                view.setLayoutParams(new ViewGroup.LayoutParams(this.avV.getWidth(), this.avV.getHeight()));
                viewGroup.addView(this.awd);
            }
            C15564as.m71009i(getContext(), false);
            Activity activityFromContext = C15668m.getActivityFromContext(getContext());
            if (activityFromContext != null) {
                ViewGroup viewGroup2 = (ViewGroup) activityFromContext.getWindow().getDecorView();
                this.avV.setLayoutParams(new ViewGroup.LayoutParams(viewGroup2.getWidth(), viewGroup2.getHeight()));
                if (z && viewGroup2.getWidth() != 0) {
                    this.avH.setRatio(viewGroup2.getHeight() / viewGroup2.getWidth());
                }
                viewGroup2.addView(this.avV, new FrameLayout.LayoutParams(-1, -1));
                setUIWithStateAndMode(101);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zT */
    public void m65424zT() {
        if ((this.avW == 101) & m65422zR()) {
            this.avT.setVisibility(8);
            if (this.avX) {
                C15564as.m71005dC(getContext());
            } else {
                C15564as.m71006dD(getContext());
            }
            if (this.avY) {
                C15564as.m71008dF(getContext());
            } else {
                C15564as.m71007dE(getContext());
            }
            C15564as.m71009i(getContext(), true);
            ViewGroup viewGroup = (ViewGroup) this.avV.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.avV);
            }
            this.avV.setLayoutParams(new ViewGroup.LayoutParams(this.ahK.getWidth(), this.ahK.getHeight()));
            this.avH.setRatio(0.5600000023841858d);
            View view = this.awd;
            if (view != null) {
                this.ahK.removeView(view);
                this.awd = null;
            }
            this.ahK.addView(this.avV, new FrameLayout.LayoutParams(-1, -2));
            this.avV.requestLayout();
            setUIWithStateAndMode(100);
        }
        InterfaceC14196a interfaceC14196a = this.awc;
        if (interfaceC14196a != null) {
            interfaceC14196a.mo64286ui();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m65406c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f59517cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.f59517cv.iterator();
        while (it.hasNext()) {
            if (iCeil >= it.next().intValue()) {
                C14552c.m67124a((AdTemplate) this.mAdTemplate, iCeil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    public final void release() {
        C14004e c14004e = this.afG;
        if (c14004e != null) {
            c14004e.release();
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.afp.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.afp.isNestedScrollingEnabled();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i) {
        return this.afp.startNestedScroll(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.afp.stopNestedScroll();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return this.afp.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.afp.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.afp.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.afp.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.afp.dispatchNestedPreFling(f, f2);
    }

    /* JADX INFO: renamed from: zU */
    public final boolean m65430zU() {
        if (this.avW != 101) {
            return false;
        }
        m65424zT();
        return true;
    }

    public void setOnEndBtnClickListener(View.OnClickListener onClickListener) {
        this.f59519gh = onClickListener;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, com.kwad.sdk.widget.InterfaceC15652k
    /* JADX INFO: renamed from: H */
    public final void mo65425H(View view) {
        super.mo65425H(view);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        super.mo59299bA();
        if (this.f59515cB != null) {
            m65429xj();
            if (getHandler() != null) {
                getHandler().removeCallbacks(this.awg);
                getHandler().postDelayed(this.awg, 5000L);
            }
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        super.mo59300bz();
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f59515cB;
        if (textureViewSurfaceTextureListenerC15175a == null || textureViewSurfaceTextureListenerC15175a.isPlaying()) {
            return;
        }
        m65428uT();
        if (getHandler() != null) {
            getHandler().removeCallbacks(this.awg);
            getHandler().postDelayed(this.awg, 5000L);
        }
    }
}
