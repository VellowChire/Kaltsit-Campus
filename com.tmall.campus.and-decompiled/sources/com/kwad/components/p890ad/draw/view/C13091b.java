package com.kwad.components.p890ad.draw.view;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.p890ad.draw.C13068b;
import com.kwad.components.p890ad.draw.p901a.C13065c;
import com.kwad.components.p890ad.draw.p901a.C13066d;
import com.kwad.components.p890ad.draw.p902b.C13070b;
import com.kwad.components.p890ad.draw.p903c.C13072a;
import com.kwad.components.p890ad.draw.presenter.C13074a;
import com.kwad.components.p890ad.draw.presenter.C13076b;
import com.kwad.components.p890ad.draw.presenter.C13083d;
import com.kwad.components.p890ad.draw.presenter.ViewOnClickListenerC13080c;
import com.kwad.components.p890ad.draw.presenter.p904a.C13075a;
import com.kwad.components.p890ad.draw.presenter.p905b.C13077a;
import com.kwad.components.p890ad.draw.presenter.p905b.C13078b;
import com.kwad.components.p890ad.draw.presenter.p905b.C13079c;
import com.kwad.components.p890ad.draw.presenter.p906c.C13081a;
import com.kwad.components.p890ad.draw.presenter.p906c.C13082b;
import com.kwad.components.p890ad.p932l.C13221b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1120j.AbstractC15066b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.view.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13091b extends KSFrameLayout {

    /* JADX INFO: renamed from: dB */
    @Nullable
    private KsDrawAd.AdInteractionListener f55281dB;

    /* JADX INFO: renamed from: dH */
    private AbstractC15066b f55282dH;

    /* JADX INFO: renamed from: dQ */
    private C13070b f55283dQ;

    /* JADX INFO: renamed from: dR */
    private boolean f55284dR;

    /* JADX INFO: renamed from: dS */
    private C13072a f55285dS;

    /* JADX INFO: renamed from: eU */
    private boolean f55286eU;

    /* JADX INFO: renamed from: fY */
    private boolean f55287fY;

    /* JADX INFO: renamed from: fZ */
    private boolean f55288fZ;

    /* JADX INFO: renamed from: fx */
    private C14205c f55289fx;

    /* JADX INFO: renamed from: ga */
    private boolean f55290ga;

    /* JADX INFO: renamed from: gf */
    private ImageView f55291gf;

    /* JADX INFO: renamed from: gg */
    private long f55292gg;

    /* JADX INFO: renamed from: gh */
    private View.OnClickListener f55293gh;

    /* JADX INFO: renamed from: gi */
    private InterfaceC14011l f55294gi;
    private AdInfo mAdInfo;

    @NonNull
    private AdTemplate mAdTemplate;
    private Context mContext;
    private DetailVideoView mDetailVideoView;
    private Presenter mPresenter;
    private AdBaseFrameLayout mRootContainer;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m59449a(C13091b c13091b, boolean z) {
        c13091b.f55287fY = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m59451b(C13091b c13091b, boolean z) {
        c13091b.f55290ga = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m59459c(C13091b c13091b, boolean z) {
        c13091b.f55288fZ = true;
        return true;
    }

    public C13091b(@NonNull Context context) {
        super(context);
        this.f55284dR = false;
        this.f55287fY = false;
        this.f55288fZ = false;
        this.f55290ga = false;
        this.f55293gh = new View.OnClickListener() { // from class: com.kwad.components.ad.draw.view.b.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C13606a.m63178a(new C13606a.a(C13091b.this.f55283dQ.mRootContainer.getContext()).m63206aJ(C13091b.this.f55283dQ.mAdTemplate).m63229b(C13091b.this.f55283dQ.mApkDownloadHelper).m63221as(false).m63210aN(3).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.draw.view.b.2.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                        C13091b.this.notifyAdClick();
                    }
                }));
                C13091b.this.m59454bM();
            }
        };
        this.f55294gi = new C14012m() { // from class: com.kwad.components.ad.draw.view.b.3
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayPaused() {
                super.onMediaPlayPaused();
                C13091b.this.f55291gf.setVisibility(0);
                if (C13091b.this.f55287fY) {
                    return;
                }
                C13091b.m59449a(C13091b.this, true);
                C13065c.m59240i(C13091b.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                super.onMediaPlayCompleted();
                if (C13091b.this.f55290ga) {
                    return;
                }
                C13091b.m59451b(C13091b.this, true);
                C13065c.m59242k(C13091b.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlaying() {
                super.onMediaPlaying();
                C13091b.this.f55291gf.setVisibility(8);
                if (C13091b.this.f55288fZ) {
                    return;
                }
                C13091b.m59459c(C13091b.this, true);
                C13065c.m59241j(C13091b.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                C13091b.this.f55291gf.setVisibility(8);
                C13065c.m59237a(C13091b.this.mAdTemplate, SystemClock.elapsedRealtime() - C13091b.this.f55292gg);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                super.onMediaPlayError(i, i2);
                C13065c.m59238b(C13091b.this.mAdTemplate, SystemClock.elapsedRealtime() - C13091b.this.f55292gg, "what : " + i + " extra : " + i2);
            }
        };
        this.mContext = context;
        initView();
    }

    private void initView() {
        C15668m.inflate(this.mContext, C14385R.layout.ksad_draw_layout, this);
        AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_root_container);
        this.mRootContainer = adBaseFrameLayout;
        this.f55291gf = (ImageView) adBaseFrameLayout.findViewById(C14385R.id.ksad_video_control_button);
        DetailVideoView detailVideoView = (DetailVideoView) this.mRootContainer.findViewById(C14385R.id.ksad_video_player);
        this.mDetailVideoView = detailVideoView;
        detailVideoView.m64787g(true, C14969e.m68199Ky());
        this.mDetailVideoView.setOnClickListener(this.f55293gh);
        this.f55291gf.setOnClickListener(this.f55293gh);
        final WeakReference weakReference = new WeakReference(C15668m.getActivityFromContext(this.mContext));
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.components.ad.draw.view.b.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityDestroyed */
            public final void mo59445b(@NonNull Activity activity) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.equals(activity)) {
                    return;
                }
                C13091b.this.m59457bP();
                C14962b.m68046LW();
                C14962b.m68050b((InterfaceC14963c) this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bM */
    public void m59454bM() {
        if (C15132a.m68802aL(this.mAdInfo)) {
            if (3 == C15132a.m68849bE(C15136e.m69168eO(this.f55283dQ.mAdTemplate))) {
                m59455bN();
            }
        } else if (1 == C15132a.m68849bE(C15136e.m69168eO(this.f55283dQ.mAdTemplate))) {
            m59455bN();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdClick() {
        C14552c.m67132a(this.mAdTemplate, new C14554b().m67245f(this.f55283dQ.mRootContainer.getTouchCoords()).m67225ec(85), (JSONObject) null);
        KsDrawAd.AdInteractionListener adInteractionListener = this.f55283dQ.f55095dB;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
        if (this.f55284dR) {
            return;
        }
        AdTemplate adTemplate = this.mAdTemplate;
        C13066d.m59257h(adTemplate, 1, C15133b.m69008dF(adTemplate) ? 2 : 1);
        C13066d.m59249b(this.mAdTemplate, 1);
        this.f55284dR = true;
    }

    /* JADX INFO: renamed from: bN */
    private void m59455bN() {
        this.f55285dS.m59297g(!this.f55286eU);
        if (!this.f55286eU) {
            this.f55285dS.pause();
        } else {
            this.f55285dS.resume();
        }
        this.f55286eU = !this.f55286eU;
    }

    public final void setVideoSound(boolean z) {
        C13072a c13072a = this.f55285dS;
        if (c13072a != null) {
            c13072a.setVideoSound(z);
        }
    }

    public final void play() {
        C13072a c13072a = this.f55285dS;
        if (c13072a == null || c13072a.m59296bx()) {
            return;
        }
        C13072a c13072a2 = this.f55285dS;
        c13072a2.f55121fD = 1;
        c13072a2.m59297g(false);
        this.f55285dS.resume();
    }

    public final void pause() {
        C13072a c13072a = this.f55285dS;
        if (c13072a == null || c13072a.m59296bx()) {
            return;
        }
        C13072a c13072a2 = this.f55285dS;
        c13072a2.f55121fD = 2;
        c13072a2.m59297g(true);
        this.f55285dS.pause();
    }

    public final void setPageExitListener(AbstractC15066b abstractC15066b) {
        this.f55282dH = abstractC15066b;
    }

    public final void setAdInteractionListener(KsDrawAd.AdInteractionListener adInteractionListener) {
        this.f55281dB = adInteractionListener;
    }

    /* JADX INFO: renamed from: o */
    public final void m59468o(@NonNull AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.f55289fx = new C13068b(this);
        C13065c.m59239h(this.mAdTemplate);
        this.f55292gg = SystemClock.elapsedRealtime();
        this.f55285dS = new C13072a(this.mAdTemplate, this.f55289fx, this.mDetailVideoView);
        m59456bO();
    }

    /* JADX INFO: renamed from: bO */
    private void m59456bO() {
        this.f55283dQ = m59452bI();
        Presenter presenterM59453bJ = m59453bJ();
        this.mPresenter = presenterM59453bJ;
        presenterM59453bJ.m70398N(this.mRootContainer);
        this.mPresenter.m70404q(this.f55283dQ);
        this.f55289fx.mo65466a(this.f55282dH);
        this.f55289fx.m65462Aa();
        this.f55285dS.m59294bu();
        this.f55285dS.mo60550b(this.f55294gi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bP */
    public void m59457bP() {
        C14205c c14205c = this.f55289fx;
        if (c14205c != null) {
            c14205c.release();
        }
        C13072a c13072a = this.f55285dS;
        if (c13072a != null) {
            c13072a.m59295bw();
            this.f55285dS.mo60549a(this.f55294gi);
        }
        C13070b c13070b = this.f55283dQ;
        if (c13070b != null) {
            c13070b.release();
        }
        Presenter presenter = this.mPresenter;
        if (presenter != null) {
            presenter.destroy();
        }
    }

    /* JADX INFO: renamed from: bI */
    private C13070b m59452bI() {
        C13070b c13070b = new C13070b();
        c13070b.f55095dB = this.f55281dB;
        c13070b.mRootContainer = this.mRootContainer;
        c13070b.mAdTemplate = this.mAdTemplate;
        if (C15132a.m68802aL(this.mAdInfo)) {
            c13070b.mApkDownloadHelper = new C13609d(this.mAdTemplate);
        }
        c13070b.f55097dS = this.f55285dS;
        c13070b.f55100dV = new C13077a(this.mAdTemplate);
        if (C15133b.m69057dk(this.mAdTemplate)) {
            c13070b.f55101dW = new C13221b();
        }
        return c13070b;
    }

    /* JADX INFO: renamed from: bJ */
    private Presenter m59453bJ() {
        Presenter presenter = new Presenter();
        presenter.m70401a(new C13075a());
        presenter.m70401a(new C13076b());
        presenter.m70401a(new C13083d());
        presenter.m70401a(new ViewOnClickListenerC13080c());
        presenter.m70401a(new C13078b());
        if (C15133b.m69000cX(this.mAdTemplate)) {
            presenter.m70401a(new C13079c());
        }
        presenter.m70401a(new C13081a());
        if (C15133b.m69057dk(this.mAdTemplate)) {
            presenter.m70401a(new C13082b());
        }
        if (C15132a.m68812aV(this.mAdInfo)) {
            presenter.m70401a(new C13074a());
        }
        return presenter;
    }

    /* JADX INFO: renamed from: bQ */
    public final void m59467bQ() {
        C13072a c13072a = this.f55285dS;
        if (c13072a != null) {
            c13072a.f55120fC = false;
        }
    }
}
