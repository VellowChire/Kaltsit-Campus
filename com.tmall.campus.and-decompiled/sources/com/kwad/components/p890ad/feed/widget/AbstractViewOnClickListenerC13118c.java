package com.kwad.components.p890ad.feed.widget;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.core.p1003l.C13767a;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14004e;
import com.kwad.components.core.video.C14006g;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.model.FeedType;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.components.p890ad.feed.C13112f;
import com.kwad.components.p890ad.feed.monitor.C13115b;
import com.kwad.components.p890ad.feed.p909a.C13107b;
import com.kwad.components.p890ad.p930j.C13216c;
import com.kwad.components.p890ad.widget.DownloadProgressView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.core.video.videoview.AdVideoPlayerViewCache;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.core.videocache.C15197f;
import com.kwad.sdk.core.videocache.p1131c.C15190a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15627o;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.InterfaceC15653l;
import com.kwad.sdk.widget.KSRelativeLayout;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractViewOnClickListenerC13118c extends AbstractC13116a implements View.OnClickListener, InterfaceC15645d {

    /* JADX INFO: renamed from: cA */
    private boolean f55455cA;

    /* JADX INFO: renamed from: cB */
    private TextureViewSurfaceTextureListenerC15175a f55456cB;

    /* JADX INFO: renamed from: cK */
    private TextureViewSurfaceTextureListenerC15175a.a f55457cK;

    /* JADX INFO: renamed from: cL */
    private ViewOnClickListenerC13995a.b f55458cL;

    /* JADX INFO: renamed from: cM */
    private OfflineOnAudioConflictListener f55459cM;

    /* JADX INFO: renamed from: ce */
    private KsAdVideoPlayConfig f55460ce;

    /* JADX INFO: renamed from: cv */
    private List<Integer> f55461cv;

    /* JADX INFO: renamed from: eV */
    private volatile boolean f55462eV;

    /* JADX INFO: renamed from: eW */
    private InterfaceC15653l f55463eW;

    /* JADX INFO: renamed from: ev */
    private TextView f55464ev;

    /* JADX INFO: renamed from: ey */
    private final AdLivePlayStateListener f55465ey;

    /* JADX INFO: renamed from: fH */
    private IAdLiveOfflineView f55466fH;

    /* JADX INFO: renamed from: fI */
    private InterfaceC13780a f55467fI;

    /* JADX INFO: renamed from: fU */
    private C13767a.b f55468fU;

    /* JADX INFO: renamed from: fW */
    private View f55469fW;

    /* JADX INFO: renamed from: gQ */
    private ImageView f55470gQ;

    /* JADX INFO: renamed from: gX */
    private TextView f55471gX;

    /* JADX INFO: renamed from: hW */
    private TextView f55472hW;

    /* JADX INFO: renamed from: hY */
    private ImageView f55473hY;

    /* JADX INFO: renamed from: ia */
    private TextView f55474ia;

    /* JADX INFO: renamed from: ib */
    private TextView f55475ib;

    /* JADX INFO: renamed from: ic */
    private View f55476ic;

    /* JADX INFO: renamed from: ie */
    private DownloadProgressView f55477ie;

    /* JADX INFO: renamed from: if */
    private boolean f55478if;

    /* JADX INFO: renamed from: ig */
    private int f55479ig;

    /* JADX INFO: renamed from: ij */
    protected KSRelativeLayout f55480ij;

    /* JADX INFO: renamed from: ik */
    private ImageView f55481ik;

    /* JADX INFO: renamed from: il */
    private C14004e f55482il;

    /* JADX INFO: renamed from: im */
    private C13119d f55483im;

    /* JADX INFO: renamed from: io */
    private TextView f55484io;

    /* JADX INFO: renamed from: iq */
    private final ViewOnClickListenerC13995a.a f55485iq;

    /* JADX INFO: renamed from: ir */
    private IAdLivePlayModule f55486ir;

    /* JADX INFO: renamed from: is */
    private boolean f55487is;
    protected C13609d mApkDownloadHelper;
    private boolean mIsAudioEnable;
    private KsLogoView mLogoView;

    public int getDefaultClickArea() {
        return 2;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m59638b(AbstractViewOnClickListenerC13118c abstractViewOnClickListenerC13118c, boolean z) {
        abstractViewOnClickListenerC13118c.f55455cA = false;
        return false;
    }

    public void setVideoPlayConfig(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        C14004e c14004e;
        IAdLivePlayModule iAdLivePlayModule;
        this.f55460ce = ksAdVideoPlayConfig;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoSoundValue() != 0) {
                this.mIsAudioEnable = kSAdVideoPlayConfigImpl.isVideoSoundEnable();
            } else {
                this.mIsAudioEnable = C15132a.m68934ch(this.mAdInfo);
            }
            this.mAdTemplate.mIsAudioEnable = this.mIsAudioEnable;
            IAdLiveOfflineView iAdLiveOfflineView = this.f55466fH;
            if (iAdLiveOfflineView != null && iAdLiveOfflineView.getView() != null && (iAdLivePlayModule = this.f55486ir) != null) {
                iAdLivePlayModule.setAudioEnabled(m59654h(this.mIsAudioEnable), false);
            } else {
                TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f55456cB;
                if (textureViewSurfaceTextureListenerC15175a != null) {
                    textureViewSurfaceTextureListenerC15175a.setVideoSoundEnable(m59654h(this.mIsAudioEnable));
                }
            }
            if (this.mIsAudioEnable) {
                C13958a.m64675aO(this.mContext).m64676a(this.f55459cM);
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() == 0 || (c14004e = this.f55482il) == null) {
                return;
            }
            c14004e.setDataAutoStart(kSAdVideoPlayConfigImpl.isDataFlowAutoStart());
        }
    }

    public AbstractViewOnClickListenerC13118c(@NonNull Context context) {
        super(context);
        this.mIsAudioEnable = false;
        this.f55462eV = false;
        this.f55478if = true;
        this.f55479ig = 8;
        this.f55463eW = new InterfaceC15653l() { // from class: com.kwad.components.ad.feed.widget.c.1
            @Override // com.kwad.sdk.widget.InterfaceC15653l
            /* JADX INFO: renamed from: aZ */
            public final void mo59322aZ() {
                C15627o.m71408fr(AbstractViewOnClickListenerC13118c.this.mAdTemplate);
            }
        };
        this.f55485iq = new ViewOnClickListenerC13995a.a() { // from class: com.kwad.components.ad.feed.widget.c.4
            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.a
            /* JADX INFO: renamed from: a */
            public final void mo59670a(int i, C15557al.a aVar) {
                int i2;
                int i3 = 2;
                boolean z = false;
                if (i == 1) {
                    i2 = 15;
                } else if (i == 2) {
                    i2 = 16;
                } else if (i != 3) {
                    i2 = 35;
                } else {
                    i2 = 39;
                    i3 = 1;
                    z = true;
                }
                AbstractViewOnClickListenerC13118c.this.m59614cp();
                C13606a.m63178a(new C13606a.a(AbstractViewOnClickListenerC13118c.this.getContext()).m63206aJ(AbstractViewOnClickListenerC13118c.this.mAdTemplate).m63229b(AbstractViewOnClickListenerC13118c.this.mApkDownloadHelper).m63210aN(i3).m63221as(z).m63223au(true).m63208aL(5).m63209aM(i2).m63230d(aVar).m63225aw(true).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.c.4.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                        AbstractViewOnClickListenerC13118c.this.m65477zN();
                    }
                }));
            }
        };
        this.f55465ey = new AdLivePlayStateListenerAdapter() { // from class: com.kwad.components.ad.feed.widget.c.8
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayProgress(long j) {
                super.onLivePlayProgress(j);
                AbstractViewOnClickListenerC13118c.this.m59640c(j);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayEnd() {
                super.onLivePlayEnd();
                AbstractViewOnClickListenerC13118c.this.f55484io.setVisibility(0);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayStart() {
                super.onLivePlayStart();
                if (AbstractViewOnClickListenerC13118c.this.f55486ir != null) {
                    C13767a.m63956tm().m63957a(AbstractViewOnClickListenerC13118c.this.getCurrentVoiceItem());
                    IAdLivePlayModule iAdLivePlayModule = AbstractViewOnClickListenerC13118c.this.f55486ir;
                    AbstractViewOnClickListenerC13118c abstractViewOnClickListenerC13118c = AbstractViewOnClickListenerC13118c.this;
                    iAdLivePlayModule.setAudioEnabled(abstractViewOnClickListenerC13118c.m59654h(abstractViewOnClickListenerC13118c.mIsAudioEnable), false);
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayResume() {
                super.onLivePlayResume();
                if (AbstractViewOnClickListenerC13118c.this.f55486ir != null) {
                    C13767a.m63956tm().m63957a(AbstractViewOnClickListenerC13118c.this.getCurrentVoiceItem());
                    IAdLivePlayModule iAdLivePlayModule = AbstractViewOnClickListenerC13118c.this.f55486ir;
                    AbstractViewOnClickListenerC13118c abstractViewOnClickListenerC13118c = AbstractViewOnClickListenerC13118c.this;
                    iAdLivePlayModule.setAudioEnabled(abstractViewOnClickListenerC13118c.m59654h(abstractViewOnClickListenerC13118c.mIsAudioEnable), false);
                }
            }
        };
        this.f55459cM = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.feed.widget.c.10
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                AbstractViewOnClickListenerC13118c.m59638b(AbstractViewOnClickListenerC13118c.this, false);
                if (AbstractViewOnClickListenerC13118c.this.f55456cB != null) {
                    AbstractViewOnClickListenerC13118c.this.f55456cB.setVideoSoundEnable(false);
                }
                if (AbstractViewOnClickListenerC13118c.this.f55486ir != null) {
                    AbstractViewOnClickListenerC13118c.this.f55486ir.setAudioEnabled(false, false);
                }
            }
        };
        this.f55458cL = new ViewOnClickListenerC13995a.b() { // from class: com.kwad.components.ad.feed.widget.c.2
            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: d */
            public final void mo59086d(long j) {
                AbstractViewOnClickListenerC13118c.this.m59640c(j);
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            public final void onVideoPlayStart() {
                C13767a.m63956tm().m63957a(AbstractViewOnClickListenerC13118c.this.getCurrentVoiceItem());
                if (AbstractViewOnClickListenerC13118c.this.f55483im != null && (AbstractViewOnClickListenerC13118c.this.f55483im.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) AbstractViewOnClickListenerC13118c.this.f55483im.getParent()).removeView(AbstractViewOnClickListenerC13118c.this.f55483im);
                    AbstractViewOnClickListenerC13118c.this.f55483im.m59685cF();
                    AbstractViewOnClickListenerC13118c.this.f55483im = null;
                }
                C13115b.m59593a(AbstractViewOnClickListenerC13118c.this.mAdTemplate, 1, 1, C15132a.m68775M(AbstractViewOnClickListenerC13118c.this.mAdInfo), null, SystemClock.elapsedRealtime() - AbstractViewOnClickListenerC13118c.this.f55432hP);
                C14552c.m67160ct(AbstractViewOnClickListenerC13118c.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: as */
            public final void mo59084as() {
                TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = AbstractViewOnClickListenerC13118c.this.f55456cB;
                AbstractViewOnClickListenerC13118c abstractViewOnClickListenerC13118c = AbstractViewOnClickListenerC13118c.this;
                textureViewSurfaceTextureListenerC15175a.setVideoSoundEnable(abstractViewOnClickListenerC13118c.m59654h(abstractViewOnClickListenerC13118c.mIsAudioEnable));
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: at */
            public final void mo59085at() {
                if (C13107b.m59531cl() && AbstractViewOnClickListenerC13118c.this.f55483im == null) {
                    AbstractViewOnClickListenerC13118c.this.f55483im = new C13119d(AbstractViewOnClickListenerC13118c.this.getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    AbstractViewOnClickListenerC13118c abstractViewOnClickListenerC13118c = AbstractViewOnClickListenerC13118c.this;
                    abstractViewOnClickListenerC13118c.addView(abstractViewOnClickListenerC13118c.f55483im, layoutParams);
                    AbstractViewOnClickListenerC13118c.this.f55483im.m59684cE();
                }
                if (AbstractViewOnClickListenerC13118c.this.f55482il.amo != null && AbstractViewOnClickListenerC13118c.this.m59668cC()) {
                    ((ViewGroup) AbstractViewOnClickListenerC13118c.this.f55482il.amo.getParent()).removeView(AbstractViewOnClickListenerC13118c.this.f55482il.amo);
                    AbstractViewOnClickListenerC13118c abstractViewOnClickListenerC13118c2 = AbstractViewOnClickListenerC13118c.this;
                    abstractViewOnClickListenerC13118c2.f55480ij.addView(abstractViewOnClickListenerC13118c2.f55482il.amo);
                }
                C14552c.m67161cu(AbstractViewOnClickListenerC13118c.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.b
            public final void onVideoPlayError(int i, int i2) {
                C13115b.m59593a(AbstractViewOnClickListenerC13118c.this.mAdTemplate, 2, 1, C15132a.m68775M(AbstractViewOnClickListenerC13118c.this.mAdInfo), i + TextNode.PADDING_TEXT + i2, SystemClock.elapsedRealtime() - AbstractViewOnClickListenerC13118c.this.f55432hP);
            }
        };
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: bC */
    public void mo59625bC() {
        this.f55472hW = (TextView) findViewById(C14385R.id.ksad_ad_desc);
        this.f55480ij = (KSRelativeLayout) findViewById(C14385R.id.ksad_feed_ad_video_container);
        mo59669cx();
        this.f55473hY = (ImageView) findViewById(C14385R.id.ksad_ad_dislike);
        this.f55481ik = (ImageView) findViewById(C14385R.id.ksad_video_first_frame_container);
        this.mLogoView = (KsLogoView) findViewById(C14385R.id.ksad_ad_dislike_logo);
        this.f55477ie = (DownloadProgressView) findViewById(C14385R.id.ksad_app_download_btn);
        this.f55484io = (TextView) findViewById(C14385R.id.ksad_live_end_text);
        this.f55469fW = findViewById(C14385R.id.ksad_live_end_bg_mantle);
    }

    /* JADX INFO: renamed from: cx */
    public void mo59669cx() {
        this.f55480ij.setRatio(0.56f);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        super.mo59300bz();
        C14004e c14004e = this.f55482il;
        if (c14004e != null) {
            c14004e.setVideoPlayCallback(this.f55458cL);
        }
        C13767a.m63956tm().m63957a(getCurrentVoiceItem());
        if (this.f55487is) {
            IAdLivePlayModule iAdLivePlayModule = this.f55486ir;
            if (iAdLivePlayModule == null) {
                this.f55486ir = m59642cA();
            } else {
                iAdLivePlayModule.onResume();
            }
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        super.mo59299bA();
        IAdLivePlayModule iAdLivePlayModule = this.f55486ir;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.onPause();
        }
        C13767a.m63956tm().m63958c(this.f55468fU);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: cw */
    public final void mo59627cw() {
        super.mo59627cw();
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.m63302c(this.f55477ie.getAppDownloadListener());
        }
        if (this.mIsAudioEnable) {
            C13958a.m64675aO(this.mContext).m64677b(this.f55459cM);
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: d */
    public final void mo59628d(@NonNull AdResultData adResultData) {
        super.mo59628d(adResultData);
        this.f55472hW.setText(C13112f.m59579p(this.mAdTemplate));
        this.mLogoView.m65454bl(this.mAdTemplate);
        m59647cy();
        if (C15132a.m68802aL(this.mAdInfo)) {
            findViewById(C14385R.id.ksad_ad_download_container).setVisibility(0);
            findViewById(C14385R.id.ksad_ad_h5_container).setVisibility(8);
            m59646ct();
            m59644cD();
        } else {
            findViewById(C14385R.id.ksad_ad_h5_container).setVisibility(0);
            findViewById(C14385R.id.ksad_ad_download_container).setVisibility(8);
            if (m59668cC()) {
                m59646ct();
            }
            m59645cs();
        }
        this.f55472hW.setOnClickListener(this);
        this.f55480ij.setOnClickListener(this);
        this.f55473hY.setOnClickListener(this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55472hW, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55480ij, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55473hY, this);
        setOnClickListener(this);
    }

    /* JADX INFO: renamed from: cy */
    private void m59647cy() {
        InterfaceC13780a interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
        this.f55467fI = interfaceC13780a;
        if (interfaceC13780a != null && interfaceC13780a.mo63972tu() && C15132a.m68925cY(this.mAdInfo)) {
            this.f55487is = true;
            m59643cB();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.View
    public void onWindowFocusChanged(boolean z) {
        IAdLivePlayModule iAdLivePlayModule;
        try {
            if (this.mAdInfo == null) {
                return;
            }
            super.onWindowFocusChanged(z);
            if (z) {
                if (m59648cz()) {
                    return;
                }
                TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f55456cB;
                if (textureViewSurfaceTextureListenerC15175a != null && this.f55482il != null) {
                    ViewGroup viewGroup = (ViewGroup) textureViewSurfaceTextureListenerC15175a.getParent();
                    if (this.f55456cB.getParent() != this.f55480ij) {
                        viewGroup.removeView(this.f55456cB);
                        if (this.f55480ij.getTag() != null) {
                            KSRelativeLayout kSRelativeLayout = this.f55480ij;
                            kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
                            this.f55480ij.setTag(null);
                        }
                        this.f55480ij.addView(this.f55456cB);
                        this.f55480ij.setTag(this.f55456cB);
                        this.f55456cB.setVideoSoundEnable(this.mIsAudioEnable);
                        this.mAdTemplate.mIsAudioEnable = this.mIsAudioEnable;
                        this.f55482il.setAdClickListener(getVideoAdClickListener());
                        this.f55482il.getAdTemplate().mAdWebVideoPageShowing = false;
                        this.f55482il.m64886xH();
                        this.f55482il.setAutoRelease(true);
                    }
                }
                AdInfo adInfo = this.mAdInfo;
                if (adInfo != null) {
                    AdVideoPlayerViewCache.getInstance().remove(C15132a.m68775M(adInfo));
                    return;
                }
                return;
            }
            IAdLiveOfflineView iAdLiveOfflineView = this.f55466fH;
            if (iAdLiveOfflineView == null || iAdLiveOfflineView.getView() == null || (iAdLivePlayModule = this.f55486ir) == null) {
                return;
            }
            iAdLivePlayModule.onPause();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public ViewOnClickListenerC13995a.a getVideoAdClickListener() {
        return this.f55485iq;
    }

    /* JADX INFO: renamed from: cz */
    private boolean m59648cz() {
        IAdLiveOfflineView iAdLiveOfflineView = this.f55466fH;
        if (iAdLiveOfflineView == null || iAdLiveOfflineView.getView() == null || !this.f55487is) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) this.f55466fH.getView().getParent();
        if (viewGroup != this.f55480ij) {
            viewGroup.removeView(this.f55466fH.getView());
            if (this.f55480ij.getTag() != null) {
                KSRelativeLayout kSRelativeLayout = this.f55480ij;
                kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
                this.f55480ij.setTag(null);
            }
            this.f55480ij.addView(this.f55466fH.getView());
            this.f55480ij.setTag(this.f55466fH.getView());
            IAdLivePlayModule adLivePlayModule = this.f55467fI.getAdLivePlayModule(this.f55466fH, ServiceProvider.getAppId(), String.valueOf(C15132a.m68949cw(this.mAdInfo)), C15132a.m68950cx(this.mAdInfo), C15132a.m68951cy(this.mAdInfo), C15136e.m69162eI(this.mAdTemplate));
            this.f55486ir = adLivePlayModule;
            adLivePlayModule.setAudioEnabled(this.mIsAudioEnable, false);
            this.f55486ir.registerAdLivePlayStateListener(this.f55465ey);
        }
        IAdLivePlayModule iAdLivePlayModule = this.f55486ir;
        if (iAdLivePlayModule == null) {
            return true;
        }
        iAdLivePlayModule.onResume();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cA */
    public IAdLivePlayModule m59642cA() {
        IAdLiveOfflineView iAdLiveOfflineViewM60546a = C13216c.m60546a(this.f55467fI, this.mContext, 3);
        this.f55466fH = iAdLiveOfflineViewM60546a;
        if (iAdLiveOfflineViewM60546a == null) {
            return null;
        }
        IAdLivePlayModule adLivePlayModule = this.f55467fI.getAdLivePlayModule(iAdLiveOfflineViewM60546a, ServiceProvider.getSDKConfig().appId, String.valueOf(C15132a.m68949cw(this.mAdInfo)), C15132a.m68950cx(this.mAdInfo), C15132a.m68951cy(this.mAdInfo), C15136e.m69162eI(this.mAdTemplate));
        adLivePlayModule.setAudioEnabled(m59654h(this.mIsAudioEnable), false);
        adLivePlayModule.registerAdLivePlayStateListener(this.f55465ey);
        final View view = this.f55466fH.getView();
        if (this.f55480ij.getTag() != null) {
            KSRelativeLayout kSRelativeLayout = this.f55480ij;
            kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
            this.f55480ij.setTag(null);
        }
        this.f55480ij.addView(view);
        this.f55480ij.setTag(view);
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.c.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AbstractViewOnClickListenerC13118c.this.m59641c(view);
            }
        });
        if (this.mIsAudioEnable) {
            C13958a.m64675aO(this.mContext).m64676a(this.f55459cM);
        }
        return adLivePlayModule;
    }

    /* JADX INFO: renamed from: cB */
    private void m59643cB() {
        String url = C15132a.m68845bA(this.mAdInfo).getUrl();
        this.f55481ik.setVisibility(0);
        this.f55469fW.setVisibility(0);
        if (!TextUtils.isEmpty(url)) {
            this.f55481ik.setImageDrawable(null);
            KSImageLoader.loadImage(this.f55481ik, url, this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.feed.widget.c.6
                @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                    decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                    return true;
                }
            });
        } else {
            this.f55481ik.setImageResource(C14385R.drawable.ksad_ad_live_end);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m59641c(final View view) {
        view.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.c.7
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                int width = AbstractViewOnClickListenerC13118c.this.f55480ij.getWidth();
                int height = AbstractViewOnClickListenerC13118c.this.f55480ij.getHeight();
                if (width == 0 || height == 0) {
                    return;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (height * 0.5625f), height);
                layoutParams.addRule(13, -1);
                view.setLayoutParams(layoutParams);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m59667b(@NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        String strM69384fx;
        this.f55460ce = ksAdVideoPlayConfig;
        if ((ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) && ((KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig).getVideoSoundValue() != 0) {
            this.mIsAudioEnable = ksAdVideoPlayConfig.isVideoSoundEnable();
        } else {
            this.mIsAudioEnable = C15132a.m68934ch(this.mAdInfo);
        }
        this.mAdTemplate.mIsAudioEnable = this.mIsAudioEnable;
        this.f55461cv = C15132a.m68892bv(this.mAdInfo);
        if (this.f55487is) {
            return;
        }
        String url = C15132a.m68845bA(this.mAdInfo).getUrl();
        if (!TextUtils.isEmpty(url)) {
            this.f55481ik.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.f55481ik.setImageDrawable(null);
            KSImageLoader.loadImage(this.f55481ik, url, this.mAdTemplate);
            this.f55481ik.setVisibility(0);
        } else {
            this.f55481ik.setVisibility(8);
        }
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = new TextureViewSurfaceTextureListenerC15175a(this.mContext);
        this.f55456cB = textureViewSurfaceTextureListenerC15175a;
        textureViewSurfaceTextureListenerC15175a.setVisibleListener(this.f55463eW);
        this.f55456cB.setOnClickListener(this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55456cB, this);
        this.f55456cB.setTag(this.f55461cv);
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
            if (C14969e.m68136Jn()) {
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
        this.f55456cB.m69324a(new C14531b.a(this.mAdTemplate).m67017dQ(strM68775M).m67018dR(C15139h.m69207b(C15136e.m69169eP(this.mAdTemplate))).m67014a(this.mAdTemplate.mVideoPlayerStatus).m67015b(C14530a.m67005cm(this.mAdTemplate)).m67013IG(), null);
        TextureViewSurfaceTextureListenerC15175a.a aVar = new TextureViewSurfaceTextureListenerC15175a.a() { // from class: com.kwad.components.ad.feed.widget.c.9
            @Override // com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC15171c mo59087a(C14531b c14531b) {
                if (!((Boolean) C14969e.m68212b(C14967c.aQq)).booleanValue() || !((Boolean) C14969e.m68212b(C14967c.aQr)).booleanValue()) {
                    return null;
                }
                C14006g c14006g = new C14006g(c14531b, AbstractViewOnClickListenerC13118c.this.mAdTemplate);
                if (C14006g.isWaynePlayerReady()) {
                    return c14006g;
                }
                return null;
            }
        };
        this.f55457cK = aVar;
        this.f55456cB.setExternalPlayerListener(aVar);
        this.f55456cB.setVideoSoundEnable(m59654h(this.mIsAudioEnable));
        C14004e c14004e = new C14004e(this.mContext, this.mAdTemplate, this.f55456cB, ksAdVideoPlayConfig);
        this.f55482il = c14004e;
        c14004e.setAdClickListener(getVideoAdClickListener());
        this.f55432hP = SystemClock.elapsedRealtime();
        this.f55482il.setVideoPlayCallback(this.f55458cL);
        this.f55456cB.setController(this.f55482il);
        if (this.f55480ij.getTag() != null) {
            KSRelativeLayout kSRelativeLayout = this.f55480ij;
            kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
            this.f55480ij.setTag(null);
        }
        this.f55480ij.addView(this.f55456cB);
        this.f55480ij.setTag(this.f55456cB);
        if (m59668cC()) {
            ViewGroup viewGroup = (ViewGroup) findViewById(C14385R.id.ksad_feed_bottombar_container);
            ((ViewGroup) viewGroup.getParent()).removeView(viewGroup);
            this.f55480ij.addView(viewGroup);
        }
        this.f55480ij.setClickable(true);
        this.f55480ij.setOnClickListener(this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55480ij, this);
        if (this.mIsAudioEnable) {
            C13958a.m64675aO(this.mContext).m64676a(this.f55459cM);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m59654h(boolean z) {
        if (!z) {
            return false;
        }
        if (!C14969e.m68219hO()) {
            if (C13958a.m64675aO(this.mContext).m64680wE()) {
                return !C13958a.m64675aO(this.mContext).m64679wD();
            }
            return C13958a.m64675aO(this.mContext).m64678bd(false);
        }
        if (!this.f55455cA) {
            this.f55455cA = C13958a.m64675aO(this.mContext).m64678bd(true);
        }
        return this.f55455cA;
    }

    /* JADX INFO: renamed from: cC */
    public final boolean m59668cC() {
        if (FeedType.isNewVerticalType(C15136e.m69189fj(this.mAdTemplate))) {
            return C15136e.m69190fk(this.mAdTemplate) == FeedType.FeedDefaultType.FEED_VERTICAL_NOVEL_DEFAULT.getDefaultType() || C15136e.m69190fk(this.mAdTemplate) == FeedType.FeedDefaultType.FEED_VERTICAL_BISERIAL_DEFAULT.getDefaultType();
        }
        return false;
    }

    /* JADX INFO: renamed from: cs */
    private void m59645cs() {
        this.f55475ib = (TextView) findViewById(C14385R.id.ksad_h5_desc);
        this.f55471gX = (TextView) findViewById(C14385R.id.ksad_h5_open_btn);
        this.f55476ic = findViewById(C14385R.id.ksad_h5_open_cover);
        this.f55475ib.setText(C13112f.m59579p(this.mAdTemplate));
        this.f55471gX.setText(C15132a.m68801aK(this.mAdInfo));
        this.f55476ic.setOnClickListener(this);
        this.f55475ib.setOnClickListener(this);
        this.f55471gX.setOnClickListener(this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55476ic, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55475ib, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55471gX, this);
    }

    /* JADX INFO: renamed from: ct */
    private void m59646ct() {
        this.f55470gQ = (ImageView) findViewById(C14385R.id.ksad_app_icon);
        this.f55464ev = (TextView) findViewById(C14385R.id.ksad_app_title);
        TextView textView = (TextView) findViewById(C14385R.id.ksad_app_desc);
        this.f55474ia = textView;
        C14445a.m66637a(this, this.f55470gQ, this.f55464ev, textView);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55470gQ, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55464ev, this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55474ia, this);
        if (m59668cC()) {
            this.f55464ev.setText(C15132a.m68945cs(this.mAdInfo));
        } else {
            this.f55464ev.setText(C15132a.m68792aB(this.mAdInfo));
        }
        this.f55470gQ.setImageResource(C14385R.drawable.ksad_default_app_icon);
        KSImageLoader.loadAppIcon(this.f55470gQ, C15132a.m68948cv(this.mAdInfo), this.mAdTemplate, this.f55479ig);
        this.f55474ia.setText(C13112f.m59579p(this.mAdTemplate));
        if (this.f55478if) {
            m59615cq();
        }
    }

    /* JADX INFO: renamed from: cD */
    private void m59644cD() {
        this.f55477ie.m62935aA(this.mAdTemplate);
        this.f55477ie.setOnClickListener(this);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55477ie, this);
        C13609d c13609d = new C13609d(this.mAdTemplate, null, this.f55477ie.getAppDownloadListener());
        this.mApkDownloadHelper = c13609d;
        c13609d.m63304d(this.f55477ie.getAppDownloadListener());
        this.mApkDownloadHelper.setOnShowListener(this);
        this.mApkDownloadHelper.setOnDismissListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m59640c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f55461cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.f55461cv.iterator();
        while (it.hasNext()) {
            if (iCeil >= it.next().intValue()) {
                C14552c.m67124a((AdTemplate) this.mAdTemplate, iCeil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        onClick(view);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (C15135d.m69152eD(this.mAdTemplate)) {
            m59635a(this.f55456cB, view == this.f55477ie, view, 153);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        int i;
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a;
        if (view == this.f55473hY) {
            m65478zO();
            return;
        }
        if (view == this.f55480ij && (textureViewSurfaceTextureListenerC15175a = this.f55456cB) != null && textureViewSurfaceTextureListenerC15175a.isIdle()) {
            C15627o.m71407fq(this.mAdTemplate);
            this.f55456cB.setKsPlayLogParam(C14530a.m67005cm(this.mAdTemplate));
            this.f55456cB.start();
            return;
        }
        if (view == this.f55472hW) {
            i = 25;
        } else if (view != this.f55480ij) {
            if (view == this.f55477ie || view == this.f55471gX || view == this.f55476ic) {
                i = 1;
            } else if (view == this.f55470gQ) {
                i = 13;
            } else if (view == this.f55464ev) {
                i = 14;
            } else if (view == this.f55474ia || view == this.f55475ib) {
                i = 101;
            } else {
                i = view == this.f55456cB ? 100 : 35;
            }
        }
        m59635a(this.f55456cB, view == this.f55477ie, view, i);
    }

    /* JADX INFO: renamed from: a */
    private void m59635a(TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a, boolean z, View view, final int i) {
        C14004e c14004e;
        if (textureViewSurfaceTextureListenerC15175a != null || this.f55487is) {
            String strM68775M = C15132a.m68775M(this.mAdInfo);
            if (!this.f55487is && (c14004e = this.f55482il) != null) {
                c14004e.setAutoRelease(false);
            }
            int defaultClickArea = getDefaultClickArea();
            if (z || view == this.f55477ie || view == this.f55471gX || view == this.f55476ic) {
                defaultClickArea = 1;
            }
            if (!this.f55487is) {
                AdVideoPlayerViewCache.getInstance().m69299a(strM68775M, this.f55456cB);
            }
            m59614cp();
            C13606a.a aVarM63221as = new C13606a.a(getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63221as(z);
            IAdLivePlayModule iAdLivePlayModule = this.f55486ir;
            C13606a.m63178a(aVarM63221as.m63198D(iAdLivePlayModule == null ? 0L : iAdLivePlayModule.getPlayDuration()).m63210aN(defaultClickArea).m63225aw(true).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.c.11
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    AbstractViewOnClickListenerC13118c.this.m65474bY(i);
                }
            }));
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        DownloadProgressView downloadProgressView;
        super.mo59080ae();
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d == null || (downloadProgressView = this.f55477ie) == null) {
            return;
        }
        c13609d.m63299b(downloadProgressView.getAppDownloadListener());
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        C15627o.m71406fp(this.mAdTemplate);
        IAdLivePlayModule iAdLivePlayModule = this.f55486ir;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.onDestroy();
            this.f55486ir = null;
        }
        IAdLiveOfflineView iAdLiveOfflineView = this.f55466fH;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.onDestroy();
            this.f55466fH = null;
        }
        C13767a.m63956tm().m63958c(this.f55468fU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C13767a.b getCurrentVoiceItem() {
        if (this.f55468fU == null) {
            this.f55468fU = new C13767a.b(new C13767a.c() { // from class: com.kwad.components.ad.feed.widget.c.3
                @Override // com.kwad.components.core.p1003l.C13767a.c
                /* JADX INFO: renamed from: bL */
                public final void mo59447bL() {
                    if (AbstractViewOnClickListenerC13118c.this.f55487is) {
                        if (AbstractViewOnClickListenerC13118c.this.f55486ir == null) {
                            AbstractViewOnClickListenerC13118c abstractViewOnClickListenerC13118c = AbstractViewOnClickListenerC13118c.this;
                            abstractViewOnClickListenerC13118c.f55486ir = abstractViewOnClickListenerC13118c.m59642cA();
                        }
                        if (AbstractViewOnClickListenerC13118c.this.f55486ir != null) {
                            IAdLivePlayModule iAdLivePlayModule = AbstractViewOnClickListenerC13118c.this.f55486ir;
                            AbstractViewOnClickListenerC13118c abstractViewOnClickListenerC13118c2 = AbstractViewOnClickListenerC13118c.this;
                            iAdLivePlayModule.setAudioEnabled(abstractViewOnClickListenerC13118c2.m59654h(abstractViewOnClickListenerC13118c2.mIsAudioEnable), false);
                            return;
                        }
                        return;
                    }
                    if (AbstractViewOnClickListenerC13118c.this.f55456cB != null) {
                        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = AbstractViewOnClickListenerC13118c.this.f55456cB;
                        AbstractViewOnClickListenerC13118c abstractViewOnClickListenerC13118c3 = AbstractViewOnClickListenerC13118c.this;
                        textureViewSurfaceTextureListenerC15175a.setVideoSoundEnable(abstractViewOnClickListenerC13118c3.m59654h(abstractViewOnClickListenerC13118c3.mIsAudioEnable));
                    }
                }
            });
        }
        return this.f55468fU;
    }

    public void setmIsShowComplianceView(boolean z) {
        this.f55478if = z;
    }

    public void setRadiusDp(int i) {
        this.f55479ig = i;
    }
}
