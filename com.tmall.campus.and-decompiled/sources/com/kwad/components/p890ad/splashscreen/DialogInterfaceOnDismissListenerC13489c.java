package com.kwad.components.p890ad.splashscreen;

import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1005n.AbstractC13776d;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.p983g.C13623a;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.components.p890ad.splashscreen.p969d.C13493a;
import com.kwad.components.p890ad.splashscreen.p970e.C13498d;
import com.kwad.components.p890ad.splashscreen.presenter.C13527j;
import com.kwad.components.p890ad.splashscreen.presenter.C13528k;
import com.kwad.components.p890ad.splashscreen.presenter.C13540s;
import com.kwad.components.p890ad.splashscreen.presenter.endcard.C13520f;
import com.kwad.components.p890ad.splashscreen.presenter.playcard.C13534a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.AbstractC15066b;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.p1079a.p1080a.C14391c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15598bx;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.c */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogInterfaceOnDismissListenerC13489c extends AbstractC13776d<C13501h> implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener {

    /* JADX INFO: renamed from: GB */
    private KsSplashScreenAd.SplashScreenAdInteractionListener f57857GB;

    /* JADX INFO: renamed from: GC */
    private C13498d f57858GC;

    /* JADX INFO: renamed from: dH */
    private AbstractC15066b f57859dH;
    private AdInfo mAdInfo;
    private AdResultData mAdResultData;
    private SceneImpl mAdScene;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    private DetailVideoView mDetailVideoView;
    private boolean mPageDismissCalled;
    private AdBaseFrameLayout mRootContainer;
    private long mStartRenderTime;
    private KsVideoPlayConfig mVideoPlayConfig;

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: al */
    public final boolean mo59081al() {
        return true;
    }

    private DialogInterfaceOnDismissListenerC13489c(Context context, AdResultData adResultData) {
        super(context);
        this.mStartRenderTime = -1L;
        this.mAdResultData = adResultData;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        this.mAdTemplate = adTemplateM69145r;
        this.mAdScene = adTemplateM69145r.mAdScene;
        m63965tp();
    }

    /* JADX INFO: renamed from: a */
    public static DialogInterfaceOnDismissListenerC13489c m62270a(Context context, @NonNull AdResultData adResultData, boolean z, AbstractC15066b abstractC15066b, KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) throws Throwable {
        DialogInterfaceOnDismissListenerC13489c dialogInterfaceOnDismissListenerC13489c;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        DialogInterfaceOnDismissListenerC13489c dialogInterfaceOnDismissListenerC13489c2 = null;
        try {
            adTemplateM69145r.showStartTime = SystemClock.elapsedRealtime();
            C13505b.m62406mv();
            C13505b.m62381ap(adTemplateM69145r);
            C13505b.m62406mv();
            C13505b.m62374a(adTemplateM69145r, C15472o.m70427Gs().m70450GW(), z);
            dialogInterfaceOnDismissListenerC13489c = new DialogInterfaceOnDismissListenerC13489c(C15668m.wrapContextIfNeed(context), adResultData);
        } catch (Throwable th) {
            th = th;
        }
        try {
            dialogInterfaceOnDismissListenerC13489c.setPageExitListener(abstractC15066b);
            dialogInterfaceOnDismissListenerC13489c.setSplashScreenAdListener(splashScreenAdInteractionListener);
            return dialogInterfaceOnDismissListenerC13489c;
        } catch (Throwable th2) {
            th = th2;
            dialogInterfaceOnDismissListenerC13489c2 = dialogInterfaceOnDismissListenerC13489c;
            C13505b.m62406mv();
            C13505b.m62378a(adTemplateM69145r, th.toString(), z);
            if (C15472o.m70427Gs().m70445Fu()) {
                C13589a.reportSdkCaughtException(th);
                return dialogInterfaceOnDismissListenerC13489c2;
            }
            throw th;
        }
    }

    public final void setPageExitListener(AbstractC15066b abstractC15066b) {
        this.f57859dH = abstractC15066b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: lU, reason: merged with bridge method [inline-methods] */
    public C13501h mo59082an() {
        C13498d c13498d = new C13498d(this.f59332oC, C15132a.m68913cN(this.mAdInfo));
        this.f57858GC = c13498d;
        c13498d.mo65466a(this.f57859dH);
        this.f57858GC.m65462Aa();
        if (this.mVideoPlayConfig == null) {
            this.mVideoPlayConfig = new KsVideoPlayConfig.Builder().videoSoundEnable(this.mAdInfo.adSplashInfo.mute != 1).build();
        }
        C13501h c13501h = new C13501h();
        c13501h.m62332a(this.mAdResultData);
        c13501h.setSplashScreenAdListener(this.f57857GB);
        c13501h.mRootContainer = this.mRootContainer;
        c13501h.mAdScene = this.mAdScene;
        c13501h.mVideoPlayConfig = this.mVideoPlayConfig;
        c13501h.f57892GP = this.f57858GC;
        c13501h.mApkDownloadHelper = this.mApkDownloadHelper;
        c13501h.f57891GO = m62276c(this.mAdTemplate);
        c13501h.mTimerHelper = new C15598bx();
        c13501h.mStartRenderTime = this.mStartRenderTime;
        if (C15132a.m68879bi(this.mAdInfo)) {
            C13493a c13493a = new C13493a(this.mAdTemplate, this.mDetailVideoView, this.mVideoPlayConfig);
            c13501h.f57890GN = c13493a;
            c13501h.f57892GP.mo65466a(c13493a);
        }
        c13501h.f57892GP.mo65466a(m62271a(c13501h));
        return c13501h;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC15067c m62271a(final C13501h c13501h) {
        return new InterfaceC15067c() { // from class: com.kwad.components.ad.splashscreen.c.1
            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bz */
            public final void mo59300bz() {
                C15598bx c15598bx = c13501h.mTimerHelper;
                if (c15598bx != null) {
                    c15598bx.m71272Xe();
                }
            }

            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bA */
            public final void mo59299bA() {
                C15598bx c15598bx = c13501h.mTimerHelper;
                if (c15598bx != null) {
                    c15598bx.m71273Xf();
                }
            }
        };
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    public final void setSplashScreenAdListener(KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        this.f57857GB = splashScreenAdInteractionListener;
        T t = this.abm;
        if (t != 0) {
            ((C13501h) t).setSplashScreenAdListener(splashScreenAdInteractionListener);
        }
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    public final void initData() {
        this.mAdInfo = C15136e.m69168eO(this.mAdTemplate);
        KsVideoPlayConfig ksVideoPlayConfigBuild = new KsVideoPlayConfig.Builder().videoSoundEnable(this.mAdInfo.adSplashInfo.mute != 1).build();
        this.mVideoPlayConfig = ksVideoPlayConfigBuild;
        this.mAdTemplate.mInitVoiceStatus = ksVideoPlayConfigBuild.isVideoSoundEnable() ? 2 : 1;
        C13609d c13609d = new C13609d(this.mAdTemplate);
        this.mApkDownloadHelper = c13609d;
        c13609d.setOnDismissListener(this);
        this.mApkDownloadHelper.setOnShowListener(this);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: a */
    public final void mo59078a(@NonNull ViewGroup viewGroup) {
        this.mRootContainer = (AdBaseFrameLayout) this.f59332oC.findViewById(C14385R.id.ksad_splash_root_container);
        DetailVideoView detailVideoView = (DetailVideoView) this.f59332oC.findViewById(C14385R.id.ksad_splash_video_player);
        this.mDetailVideoView = detailVideoView;
        detailVideoView.setAd(true);
        this.mDetailVideoView.setVisibility(8);
        this.mRootContainer.findViewById(C14385R.id.splash_play_card_view).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.c.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (C14445a.m66629HW() || !DialogInterfaceOnDismissListenerC13489c.m62283o(DialogInterfaceOnDismissListenerC13489c.this.mAdInfo) || DialogInterfaceOnDismissListenerC13489c.this.abm == null) {
                    return;
                }
                ((C13501h) DialogInterfaceOnDismissListenerC13489c.this.abm).m62338c(1, view.getContext(), 53, 3);
            }
        });
    }

    private int getSplashLayoutId() {
        return C14385R.layout.ksad_splash_screen_layout;
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    @NonNull
    public final Presenter onCreatePresenter() {
        getContext();
        return m62274ai(this.mAdTemplate);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        this.mStartRenderTime = SystemClock.elapsedRealtime();
        super.mo59080ae();
        post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.c.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdTemplate adTemplate = DialogInterfaceOnDismissListenerC13489c.this.mAdTemplate;
                AdInfo unused = DialogInterfaceOnDismissListenerC13489c.this.mAdInfo;
                if (C13501h.m62321aj(adTemplate) || ((C13501h) DialogInterfaceOnDismissListenerC13489c.this.abm).f57890GN == null) {
                    return;
                }
                ((C13501h) DialogInterfaceOnDismissListenerC13489c.this.abm).f57890GN.m62303nQ();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // com.kwad.components.core.p1005n.AbstractC13776d, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo59666af() {
        boolean z;
        super.mo59666af();
        boolean z2 = false;
        try {
            if (getRootView() != null) {
                z = getRootView().getVisibility() == 0;
                try {
                    if (getRootView() != null && getRootView().getParent() != null && (getRootView().getParent() instanceof View)) {
                        if (((View) getRootView().getParent()).getVisibility() == 0) {
                            z2 = true;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            z = false;
        }
        C13505b.m62406mv();
        C13505b.m62375a(this.mAdTemplate, C15472o.m70427Gs().m70450GW(), z, z2);
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.setOnDismissListener(null);
            this.mApkDownloadHelper.setOnShowListener(null);
        }
        this.f57858GC.m65463Ab();
        m62282lV();
        C13623a.m63383a(C14484e.m66910bA(this.mAdTemplate));
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    public final int getLayoutId() {
        return getSplashLayoutId();
    }

    /* JADX INFO: renamed from: lV */
    private void m62282lV() {
        C14391c.m66332Hl().m66354Ho();
        if (this.mPageDismissCalled) {
            return;
        }
        this.mPageDismissCalled = true;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        boolean zM63146pI = dialogInterface instanceof AlertDialogC13602b ? ((AlertDialogC13602b) dialogInterface).m63146pI() : false;
        try {
            KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57857GB;
            if (splashScreenAdInteractionListener != null) {
                if (zM63146pI) {
                    splashScreenAdInteractionListener.onDownloadTipsDialogDismiss();
                } else {
                    splashScreenAdInteractionListener.onDownloadTipsDialogCancel();
                }
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        try {
            KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57857GB;
            if (splashScreenAdInteractionListener != null) {
                splashScreenAdInteractionListener.onDownloadTipsDialogShow();
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    /* JADX INFO: renamed from: c */
    private static StyleTemplate m62276c(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = C15133b.m69139t(adTemplate, C15133b.m69110em(adTemplate));
        StyleTemplate styleTemplate = new StyleTemplate();
        if (matrixTemplateM69139t != null) {
            styleTemplate.templateId = matrixTemplateM69139t.templateId;
            styleTemplate.templateMd5 = matrixTemplateM69139t.templateMd5;
            styleTemplate.templateUrl = matrixTemplateM69139t.templateUrl;
            styleTemplate.templateVersionCode = (int) matrixTemplateM69139t.templateVersionCode;
        }
        return styleTemplate;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m62283o(@NonNull AdInfo adInfo) {
        AdInfo.AdSplashInfo adSplashInfo = adInfo.adSplashInfo;
        return adSplashInfo != null && adSplashInfo.fullScreenClickSwitch == 1;
    }

    /* JADX INFO: renamed from: ai */
    private static Presenter m62274ai(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        Presenter presenter = new Presenter();
        m62273a(presenter, adInfoM69168eO);
        if (C13501h.m62321aj(adTemplate)) {
            presenter.m70401a(new C13534a());
        } else {
            presenter.m70401a(new C13527j());
        }
        return presenter;
    }

    /* JADX INFO: renamed from: a */
    private static void m62273a(Presenter presenter, AdInfo adInfo) {
        presenter.m70401a(new C13528k());
        presenter.m70401a(new C13540s());
        if (C13501h.m62327s(adInfo)) {
            presenter.m70401a(new C13520f());
        }
    }
}
