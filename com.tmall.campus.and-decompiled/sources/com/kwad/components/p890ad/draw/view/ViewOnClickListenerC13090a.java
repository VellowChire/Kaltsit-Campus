package com.kwad.components.p890ad.draw.view;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.core.p1003l.C13767a;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.widget.C14209e;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter;
import com.kwad.components.p890ad.draw.C13068b;
import com.kwad.components.p890ad.draw.p901a.C13065c;
import com.kwad.components.p890ad.draw.p901a.C13066d;
import com.kwad.components.p890ad.draw.p902b.C13070b;
import com.kwad.components.p890ad.draw.presenter.C13076b;
import com.kwad.components.p890ad.draw.presenter.livecard.C13087a;
import com.kwad.components.p890ad.draw.presenter.livecard.KsLiveAuthorView;
import com.kwad.components.p890ad.draw.presenter.livecard.ViewOnClickListenerC13088b;
import com.kwad.components.p890ad.draw.presenter.p905b.C13077a;
import com.kwad.components.p890ad.p930j.C13216c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.AbstractC15066b;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15598bx;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.view.a */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13090a extends KSFrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: cv */
    private List<Integer> f55243cv;

    /* JADX INFO: renamed from: dB */
    private KsDrawAd.AdInteractionListener f55244dB;

    /* JADX INFO: renamed from: dH */
    private AbstractC15066b f55245dH;

    /* JADX INFO: renamed from: dQ */
    private C13070b f55246dQ;

    /* JADX INFO: renamed from: dT */
    private IAdLivePlayModule f55247dT;

    /* JADX INFO: renamed from: ey */
    private final AdLivePlayStateListener f55248ey;

    /* JADX INFO: renamed from: fA */
    private boolean f55249fA;

    /* JADX INFO: renamed from: fF */
    private final InterfaceC15067c f55250fF;

    /* JADX INFO: renamed from: fH */
    private IAdLiveOfflineView f55251fH;

    /* JADX INFO: renamed from: fI */
    private InterfaceC13780a f55252fI;

    /* JADX INFO: renamed from: fJ */
    private boolean f55253fJ;

    /* JADX INFO: renamed from: fK */
    private KsLiveAuthorView f55254fK;

    /* JADX INFO: renamed from: fL */
    private TextView f55255fL;

    /* JADX INFO: renamed from: fM */
    private TextView f55256fM;

    /* JADX INFO: renamed from: fN */
    private TextView f55257fN;

    /* JADX INFO: renamed from: fO */
    private KsLogoView f55258fO;

    /* JADX INFO: renamed from: fP */
    private View f55259fP;

    /* JADX INFO: renamed from: fQ */
    private ViewGroup f55260fQ;

    /* JADX INFO: renamed from: fR */
    private String f55261fR;

    /* JADX INFO: renamed from: fS */
    private KsLogoView f55262fS;

    /* JADX INFO: renamed from: fT */
    private KSFrameLayout f55263fT;

    /* JADX INFO: renamed from: fU */
    private C13767a.b f55264fU;

    /* JADX INFO: renamed from: fV */
    private int f55265fV;

    /* JADX INFO: renamed from: fW */
    private View f55266fW;

    /* JADX INFO: renamed from: fX */
    private long f55267fX;

    /* JADX INFO: renamed from: fY */
    private boolean f55268fY;

    /* JADX INFO: renamed from: fZ */
    private boolean f55269fZ;

    /* JADX INFO: renamed from: fx */
    private C14205c f55270fx;

    /* JADX INFO: renamed from: ga */
    private boolean f55271ga;

    /* JADX INFO: renamed from: gb */
    private boolean f55272gb;

    /* JADX INFO: renamed from: gc */
    private Runnable f55273gc;
    private AdInfo mAdInfo;

    @NonNull
    private AdTemplate mAdTemplate;
    private Context mContext;
    private Presenter mPresenter;
    private AdBaseFrameLayout mRootContainer;
    private C15598bx mTimerHelper;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m59413b(ViewOnClickListenerC13090a viewOnClickListenerC13090a, boolean z) {
        viewOnClickListenerC13090a.f55271ga = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m59424c(ViewOnClickListenerC13090a viewOnClickListenerC13090a, boolean z) {
        viewOnClickListenerC13090a.f55268fY = true;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m59426d(ViewOnClickListenerC13090a viewOnClickListenerC13090a, boolean z) {
        viewOnClickListenerC13090a.f55269fZ = true;
        return true;
    }

    public ViewOnClickListenerC13090a(@NonNull Context context, @NonNull AdTemplate adTemplate) {
        super(context);
        this.f55265fV = -1;
        this.f55250fF = new InterfaceC15067c() { // from class: com.kwad.components.ad.draw.view.a.2
            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bz */
            public final void mo59300bz() {
                try {
                    ViewOnClickListenerC13090a.this.f55272gb = true;
                    if (ViewOnClickListenerC13090a.this.f55247dT == null) {
                        ViewOnClickListenerC13090a viewOnClickListenerC13090a = ViewOnClickListenerC13090a.this;
                        viewOnClickListenerC13090a.f55247dT = viewOnClickListenerC13090a.m59418bG();
                    }
                    C13767a.m63956tm().m63957a(ViewOnClickListenerC13090a.this.getCurrentVoiceItem());
                    ViewOnClickListenerC13090a.this.f55247dT.onResume();
                    ViewOnClickListenerC13090a.this.getTimerHelper().startTiming();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }

            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bA */
            public final void mo59299bA() {
                if (ViewOnClickListenerC13090a.this.f55272gb) {
                    if (ViewOnClickListenerC13090a.this.f55247dT != null) {
                        ViewOnClickListenerC13090a.this.f55247dT.onPause();
                    }
                    C13767a.m63956tm().m63958c(ViewOnClickListenerC13090a.this.f55264fU);
                    ViewOnClickListenerC13090a.this.f55272gb = false;
                }
            }
        };
        this.f55273gc = new Runnable() { // from class: com.kwad.components.ad.draw.view.a.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C14445a.m66638a(ViewOnClickListenerC13090a.this.f55256fM, ViewOnClickListenerC13090a.this.f55261fR, KsLogoView.m65450a(ViewOnClickListenerC13090a.this.f55262fS));
                } catch (Exception e) {
                    C14994c.printStackTraceOnly(e);
                    ViewOnClickListenerC13090a.this.f55256fM.setText(ViewOnClickListenerC13090a.this.f55261fR);
                    ViewOnClickListenerC13090a.this.f55256fM.setVisibility(0);
                }
            }
        };
        this.f55248ey = new AdLivePlayStateListenerAdapter() { // from class: com.kwad.components.ad.draw.view.a.5
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayProgress(long j) {
                super.onLivePlayProgress(j);
                ViewOnClickListenerC13090a.this.m59423c(j);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayEnd() {
                super.onLivePlayEnd();
                C14554b c14554b = new C14554b();
                C14543a.a aVar = new C14543a.a();
                c14554b.m67238el(24);
                c14554b.m67223b(aVar);
                C13959b.m64682wF().m64683a(ViewOnClickListenerC13090a.this.mAdTemplate, null, c14554b);
                ViewOnClickListenerC13090a.this.f55260fQ.setVisibility(8);
                ViewOnClickListenerC13090a.this.f55266fW.setVisibility(0);
                if (ViewOnClickListenerC13090a.this.f55271ga) {
                    return;
                }
                ViewOnClickListenerC13090a.m59413b(ViewOnClickListenerC13090a.this, true);
                C13065c.m59242k(ViewOnClickListenerC13090a.this.mAdTemplate);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayPause() {
                super.onLivePlayPause();
                if (C15132a.m68926cZ(ViewOnClickListenerC13090a.this.mAdInfo)) {
                    C14552c.m67196q(ViewOnClickListenerC13090a.this.mAdTemplate, (int) Math.ceil(ViewOnClickListenerC13090a.this.getTimerHelper().getTime() / 1000.0f));
                }
                if (ViewOnClickListenerC13090a.this.f55268fY) {
                    return;
                }
                ViewOnClickListenerC13090a.m59424c(ViewOnClickListenerC13090a.this, true);
                C13065c.m59240i(ViewOnClickListenerC13090a.this.mAdTemplate);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayStart() {
                super.onLivePlayStart();
                if (!ViewOnClickListenerC13090a.this.mAdTemplate.mPvReported && ViewOnClickListenerC13090a.this.f55246dQ != null && ViewOnClickListenerC13090a.this.f55246dQ.f55095dB != null) {
                    ViewOnClickListenerC13090a.this.f55246dQ.f55095dB.onAdShow();
                    C13066d.m59256g(ViewOnClickListenerC13090a.this.mAdTemplate, 1, C15133b.m69008dF(ViewOnClickListenerC13090a.this.mAdTemplate) ? 2 : 1);
                    C13066d.m59244a(ViewOnClickListenerC13090a.this.mAdTemplate, 1);
                    C13065c.m59237a(ViewOnClickListenerC13090a.this.mAdTemplate, SystemClock.elapsedRealtime() - ViewOnClickListenerC13090a.this.f55267fX);
                }
                C14554b c14554b = new C14554b();
                c14554b.m67223b(new C14543a.a());
                C13959b.m64682wF().m64683a(ViewOnClickListenerC13090a.this.mAdTemplate, null, c14554b);
                C14552c.m67174f(ViewOnClickListenerC13090a.this.mAdTemplate, null);
                C13767a.m63956tm().m63957a(ViewOnClickListenerC13090a.this.getCurrentVoiceItem());
                ViewOnClickListenerC13090a.this.f55247dT.setAudioEnabled(ViewOnClickListenerC13090a.this.isVideoSoundEnable(), false);
                ViewOnClickListenerC13090a.this.f55260fQ.setVisibility(0);
                ViewOnClickListenerC13090a.this.f55266fW.setVisibility(8);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayResume() {
                super.onLivePlayResume();
                C13767a.m63956tm().m63957a(ViewOnClickListenerC13090a.this.getCurrentVoiceItem());
                ViewOnClickListenerC13090a.this.f55247dT.setAudioEnabled(ViewOnClickListenerC13090a.this.isVideoSoundEnable(), false);
                if (ViewOnClickListenerC13090a.this.f55269fZ) {
                    return;
                }
                ViewOnClickListenerC13090a.m59426d(ViewOnClickListenerC13090a.this, true);
                C13065c.m59241j(ViewOnClickListenerC13090a.this.mAdTemplate);
            }
        };
        this.mContext = context;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.f55252fI = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
        final WeakReference weakReference = new WeakReference(C15668m.getActivityFromContext(this.mContext));
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.components.ad.draw.view.a.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityDestroyed */
            public final void mo59445b(@NonNull Activity activity) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.equals(activity)) {
                    return;
                }
                ViewOnClickListenerC13090a.this.m59419bH();
                C14962b.m68046LW();
                C14962b.m68050b((InterfaceC14963c) this);
            }
        });
        initView();
        m59416bD();
        m59415bC();
        m59414bB();
    }

    /* JADX INFO: renamed from: bB */
    private void m59414bB() {
        this.f55260fQ.setOnClickListener(this);
        this.f55257fN.setOnClickListener(this);
        this.f55254fK.setOnClickListener(this);
        this.f55256fM.setOnClickListener(this);
        this.f55255fL.setOnClickListener(this);
        this.mRootContainer.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: bC */
    private void m59415bC() {
        try {
            ViewGroup viewGroup = this.f55260fQ;
            if (viewGroup == null) {
                return;
            }
            this.f55254fK = (KsLiveAuthorView) viewGroup.findViewById(C14385R.id.ksad_live_author_icon);
            this.f55255fL = (TextView) this.f55260fQ.findViewById(C14385R.id.kwad_actionbar_title);
            this.f55256fM = (TextView) this.f55260fQ.findViewById(C14385R.id.kwad_actionbar_des_text);
            this.f55257fN = (TextView) this.f55260fQ.findViewById(C14385R.id.ksad_live_actionbar_btn);
            this.f55258fO = (KsLogoView) this.f55260fQ.findViewById(C14385R.id.ksad_draw_live_kwai_logo);
            if (this.f55253fJ) {
                return;
            }
            this.f55259fP = this.f55260fQ.findViewById(C14385R.id.ksad_draw_origin_live_relative);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bD */
    private void m59416bD() {
        if (this.mRootContainer == null) {
            return;
        }
        if (8 == C15132a.m68883bm(this.mAdInfo)) {
            this.f55260fQ = (ViewGroup) ((ViewStub) this.mRootContainer.findViewById(C14385R.id.ksad_draw_live_shop_stub)).inflate();
            this.f55253fJ = true;
        } else {
            this.f55260fQ = (ViewGroup) ((ViewStub) this.mRootContainer.findViewById(C14385R.id.ksad_draw_live_base_stub)).inflate();
            this.f55253fJ = false;
        }
        this.f55260fQ.setVisibility(4);
    }

    private void initView() {
        C15668m.m71590a(this.mContext, C14385R.layout.ksad_draw_ad_live_layout, this, true);
        AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_root_live_container);
        this.mRootContainer = adBaseFrameLayout;
        this.f55263fT = (KSFrameLayout) adBaseFrameLayout.findViewById(C14385R.id.ksad_draw_video_container);
        this.f55266fW = this.mRootContainer.findViewById(C14385R.id.ksad_draw_live_frame_bg);
    }

    /* JADX INFO: renamed from: bE */
    public final void m59444bE() {
        this.f55270fx = new C13068b(this);
        this.f55243cv = C15132a.m68892bv(this.mAdInfo);
        m59417bF();
    }

    /* JADX INFO: renamed from: bF */
    private void m59417bF() {
        this.f55255fL.setText(C15132a.m68945cs(this.mAdInfo));
        C14209e c14209e = new C14209e();
        this.f55254fK.setVisibility(0);
        this.f55254fK.mo59399n(this.mAdTemplate);
        this.f55254fK.m59398a(c14209e);
        this.f55257fN.setText(C15132a.m68801aK(this.mAdInfo));
        if (C15132a.m68883bm(this.mAdInfo) == 8) {
            this.f55258fO.setVisibility(0);
            this.f55258fO.m65454bl(this.mAdTemplate);
            this.f55256fM.setText(C15132a.m68791aA(this.mAdInfo));
        } else {
            this.f55261fR = C15132a.m68791aA(this.mAdInfo);
            KsLogoView ksLogoView = new KsLogoView(this.f55260fQ.getContext(), false);
            this.f55262fS = ksLogoView;
            ksLogoView.setLogoLoadFinishListener(new KsLogoView.InterfaceC14201a() { // from class: com.kwad.components.ad.draw.view.a.3
                @Override // com.kwad.components.core.widget.KsLogoView.InterfaceC14201a
                /* JADX INFO: renamed from: bK */
                public final void mo59446bK() {
                    ViewOnClickListenerC13090a.this.f55256fM.post(ViewOnClickListenerC13090a.this.f55273gc);
                }
            });
            this.f55262fS.m65454bl(this.mAdTemplate);
            this.f55258fO.setVisibility(8);
        }
        C13065c.m59239h(this.mAdTemplate);
        this.f55267fX = SystemClock.elapsedRealtime();
        this.f55246dQ = m59420bI();
        Presenter presenterM59421bJ = m59421bJ();
        this.mPresenter = presenterM59421bJ;
        presenterM59421bJ.m70398N(this.mRootContainer);
        this.mPresenter.m70404q(this.f55246dQ);
        this.f55270fx.mo65466a(this.f55245dH);
        this.f55270fx.mo65466a(this.f55250fF);
        this.f55270fx.m65462Aa();
    }

    public final void setPageExitListener(AbstractC15066b abstractC15066b) {
        this.f55245dH = abstractC15066b;
    }

    public final void setAdInteractionListener(KsDrawAd.AdInteractionListener adInteractionListener) {
        this.f55244dB = adInteractionListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bG */
    public IAdLivePlayModule m59418bG() {
        try {
            IAdLivePlayModule iAdLivePlayModule = this.f55247dT;
            if (iAdLivePlayModule != null) {
                return iAdLivePlayModule;
            }
            InterfaceC13780a interfaceC13780a = this.f55252fI;
            if (interfaceC13780a != null && interfaceC13780a.mo63972tu() && C15132a.m68925cY(C15136e.m69168eO(this.mAdTemplate))) {
                IAdLiveOfflineView iAdLiveOfflineViewM60546a = C13216c.m60546a(this.f55252fI, this.mContext, C15132a.m68883bm(this.mAdInfo) == 8 ? 1 : 0);
                this.f55251fH = iAdLiveOfflineViewM60546a;
                if (iAdLiveOfflineViewM60546a == null) {
                    return null;
                }
                IAdLivePlayModule adLivePlayModule = this.f55252fI.getAdLivePlayModule(iAdLiveOfflineViewM60546a, ServiceProvider.getSDKConfig().appId, String.valueOf(C15132a.m68949cw(this.mAdInfo)), C15132a.m68950cx(this.mAdInfo), C15132a.m68951cy(this.mAdInfo), C15136e.m69162eI(this.mAdTemplate));
                adLivePlayModule.setAudioEnabled(isVideoSoundEnable(), false);
                adLivePlayModule.registerAdLivePlayStateListener(this.f55248ey);
                View view = this.f55251fH.getView();
                if (this.f55263fT.getTag() != null) {
                    KSFrameLayout kSFrameLayout = this.f55263fT;
                    kSFrameLayout.removeView((View) kSFrameLayout.getTag());
                    this.f55263fT.setTag(null);
                }
                this.f55263fT.addView(view);
                this.f55263fT.setTag(view);
                return adLivePlayModule;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.f55257fN)) {
            this.f55246dQ.m59268a(1, view.getContext(), 29, 1);
            return;
        }
        if (view.equals(this.f55254fK)) {
            this.f55246dQ.m59268a(1, view.getContext(), 30, 2);
            return;
        }
        if (view.equals(this.f55256fM)) {
            this.f55246dQ.m59268a(1, view.getContext(), 32, 2);
            return;
        }
        if (view.equals(this.f55255fL)) {
            this.f55246dQ.m59268a(1, view.getContext(), 31, 2);
            return;
        }
        if (view.equals(this.f55260fQ)) {
            this.f55246dQ.m59268a(1, view.getContext(), 53, 2);
        } else if (view.equals(this.mRootContainer) || view.equals(this.f55263fT)) {
            this.f55246dQ.m59268a(1, view.getContext(), 85, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C13767a.b getCurrentVoiceItem() {
        if (this.f55264fU == null) {
            this.f55264fU = new C13767a.b(new C13767a.c() { // from class: com.kwad.components.ad.draw.view.a.6
                @Override // com.kwad.components.core.p1003l.C13767a.c
                /* JADX INFO: renamed from: bL */
                public final void mo59447bL() {
                    if (ViewOnClickListenerC13090a.this.f55247dT == null) {
                        ViewOnClickListenerC13090a viewOnClickListenerC13090a = ViewOnClickListenerC13090a.this;
                        viewOnClickListenerC13090a.f55247dT = viewOnClickListenerC13090a.m59418bG();
                    }
                    if (ViewOnClickListenerC13090a.this.f55247dT != null) {
                        ViewOnClickListenerC13090a.this.f55247dT.setAudioEnabled(ViewOnClickListenerC13090a.this.isVideoSoundEnable(), false);
                    }
                }
            });
        }
        return this.f55264fU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m59423c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f55243cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.f55243cv.iterator();
        while (it.hasNext()) {
            if (iCeil >= it.next().intValue()) {
                C14552c.m67124a(this.mAdTemplate, iCeil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isVideoSoundEnable() {
        return this.f55265fV == 1 ? !this.f55249fA : !C15132a.m68935ci(C15136e.m69168eO(this.mAdTemplate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bH */
    public void m59419bH() {
        C14205c c14205c = this.f55270fx;
        if (c14205c != null) {
            c14205c.release();
        }
        C13070b c13070b = this.f55246dQ;
        if (c13070b != null) {
            c13070b.release();
        }
        if (this.f55247dT != null) {
            this.f55247dT = null;
        }
        if (this.f55251fH != null) {
            this.f55251fH = null;
        }
        Presenter presenter = this.mPresenter;
        if (presenter != null) {
            presenter.destroy();
        }
        C13767a.m63956tm().m63958c(this.f55264fU);
    }

    /* JADX INFO: renamed from: bI */
    private C13070b m59420bI() {
        C13070b c13070b = new C13070b();
        c13070b.f55095dB = this.f55244dB;
        c13070b.mRootContainer = this.mRootContainer;
        c13070b.mAdTemplate = this.mAdTemplate;
        if (C15132a.m68802aL(this.mAdInfo) && c13070b.mApkDownloadHelper == null) {
            c13070b.mApkDownloadHelper = new C13609d(this.mAdTemplate);
        }
        if (this.f55247dT == null) {
            this.f55247dT = m59418bG();
        }
        c13070b.f55098dT = this.f55247dT;
        c13070b.f55099dU = this.f55251fH;
        c13070b.f55100dV = new C13077a(this.mAdTemplate);
        return c13070b;
    }

    public final void setVideoSound(boolean z) {
        IAdLivePlayModule iAdLivePlayModule = this.f55247dT;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.setAudioEnabled(z, false);
        }
        this.f55249fA = !z;
        this.f55265fV = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C15598bx getTimerHelper() {
        if (this.mTimerHelper == null) {
            C15598bx c15598bx = new C15598bx();
            this.mTimerHelper = c15598bx;
            c15598bx.startTiming();
        }
        return this.mTimerHelper;
    }

    /* JADX INFO: renamed from: bJ */
    private static Presenter m59421bJ() {
        Presenter presenter = new Presenter();
        presenter.m70401a(new C13076b());
        presenter.m70401a(new ViewOnClickListenerC13088b());
        presenter.m70401a(new C13087a());
        return presenter;
    }
}
