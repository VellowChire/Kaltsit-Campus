package com.kwad.components.p890ad.p894c.p898d;

import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.p1037t.C13977t;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.request.C13941d;
import com.kwad.components.core.request.InterfaceC13947j;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.core.widget.C14202a;
import com.kwad.components.p890ad.KsAdLoadManager;
import com.kwad.components.p890ad.p894c.C13042b;
import com.kwad.components.p890ad.p894c.C13057g;
import com.kwad.components.p890ad.p894c.p896b.ViewOnClickListenerC13043a;
import com.kwad.components.p890ad.p894c.p897c.C13047c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15624l;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.c.d.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13051c extends C13049a {

    /* JADX INFO: renamed from: cT */
    private ViewOnClickListenerC13043a f55016cT;

    /* JADX INFO: renamed from: cU */
    private ViewOnClickListenerC13043a f55017cU;

    /* JADX INFO: renamed from: cV */
    private FrameLayout f55018cV;

    /* JADX INFO: renamed from: cW */
    private boolean f55019cW;

    /* JADX INFO: renamed from: cX */
    private boolean f55020cX;

    /* JADX INFO: renamed from: cY */
    private boolean f55021cY;

    /* JADX INFO: renamed from: cZ */
    private long f55022cZ;

    /* JADX INFO: renamed from: db */
    private boolean f55024db;

    /* JADX INFO: renamed from: dc */
    private boolean f55025dc;

    /* JADX INFO: renamed from: dg */
    boolean f55029dg;
    private long startTime;
    private Handler handler = new Handler();

    /* JADX INFO: renamed from: da */
    private boolean f55023da = false;

    /* JADX INFO: renamed from: dd */
    private boolean f55026dd = true;

    /* JADX INFO: renamed from: de */
    private AbstractRunnableC15583bi f55027de = new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.c.d.c.1
        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
        public final void doTask() {
            if (C13051c.this.f55026dd) {
                C13051c.this.f55022cZ = System.currentTimeMillis() - C13051c.this.startTime;
                if (!C13051c.this.f55020cX || (C13051c.this.f55022cZ >= C14969e.m68153KE() && C15132a.m68954dB(C15136e.m69168eO(C13051c.this.f55015cS.mAdTemplate)))) {
                    C13051c.this.m59154aB();
                    C13051c.this.f55021cY = true;
                    C13051c.m59136b(C13051c.this, true);
                    if (C13051c.this.f55022cZ >= C14969e.m68153KE()) {
                        C13051c.this.startTime = System.currentTimeMillis();
                    }
                }
                if (C15132a.m68954dB(C15136e.m69168eO(C13051c.this.f55015cS.mAdTemplate))) {
                    C13051c.this.handler.postDelayed(this, 1000L);
                }
            }
        }
    };

    /* JADX INFO: renamed from: df */
    private int f55028df = 0;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m59136b(C13051c c13051c, boolean z) {
        c13051c.f55020cX = true;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m59140d(C13051c c13051c, boolean z) {
        c13051c.f55023da = true;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m59142e(C13051c c13051c, boolean z) {
        c13051c.f55025dc = true;
        return true;
    }

    @Override // com.kwad.components.p890ad.p894c.p898d.C13049a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f55018cV = (FrameLayout) findViewById(C14385R.id.ksad_banner_base_content);
        this.startTime = System.currentTimeMillis();
        m59132az();
        m59135b(this.f55018cV);
    }

    /* JADX INFO: renamed from: b */
    private void m59135b(ViewGroup viewGroup) {
        if (C14969e.m68181Kg() || C14969e.m68180Kf() < 0.0f) {
            return;
        }
        C14202a c14202a = new C14202a(viewGroup.getContext(), viewGroup);
        viewGroup.addView(c14202a);
        c14202a.setViewCallback(new C14202a.a() { // from class: com.kwad.components.ad.c.d.c.2
            @Override // com.kwad.components.core.widget.C14202a.a
            /* JADX INFO: renamed from: aD */
            public final void mo59156aD() {
            }

            @Override // com.kwad.components.core.widget.C14202a.a
            /* JADX INFO: renamed from: ae */
            public final void mo59157ae() {
            }

            @Override // com.kwad.components.core.widget.C14202a.a
            /* JADX INFO: renamed from: af */
            public final void mo59158af() {
            }

            @Override // com.kwad.components.core.widget.C14202a.a
            public final void onWindowFocusChanged(boolean z) {
                if (z) {
                    C13051c.this.f55026dd = true;
                    C13051c.this.startTime = System.currentTimeMillis() - C13051c.this.f55022cZ;
                    C13051c.this.m59132az();
                    return;
                }
                C13051c.this.f55026dd = false;
                C13051c.this.m59131aA();
            }

            @Override // com.kwad.components.core.widget.C14202a.a
            /* JADX INFO: renamed from: b */
            public final void mo59159b(View view) {
                C13051c.this.m59132az();
            }
        });
        c14202a.m65458zM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: az */
    public void m59132az() {
        this.handler.removeCallbacksAndMessages(this.f55027de);
        this.handler.post(this.f55027de);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aA */
    public void m59131aA() {
        this.handler.removeCallbacksAndMessages(this.f55027de);
    }

    /* JADX INFO: renamed from: aB */
    public final void m59154aB() {
        if (this.f55021cY || this.f55015cS.f54978bT.isEmpty()) {
            return;
        }
        try {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            ViewOnClickListenerC13043a viewOnClickListenerC13043a = new ViewOnClickListenerC13043a(getContext(), this.f55015cS.f54978bT.get(this.f55028df), new ViewOnClickListenerC13043a.a() { // from class: com.kwad.components.ad.c.d.c.3
                @Override // com.kwad.components.p890ad.p894c.p896b.ViewOnClickListenerC13043a.a
                /* JADX INFO: renamed from: d */
                public final void mo59089d(AdTemplate adTemplate) {
                    if (!C13051c.this.f55023da) {
                        try {
                            C13042b c13042b = C13051c.this.f55015cS;
                            if (c13042b.f54979bU > 0) {
                                C14478d.m66875b(C15136e.m69162eI(c13042b.mAdTemplate), 1, SystemClock.elapsedRealtime() - C13051c.this.f55015cS.f54979bU);
                                C13047c.m59110a(C13051c.this.f55015cS.mAdTemplate, SystemClock.elapsedRealtime() - C13051c.this.f55015cS.f54979bU, 1, C13042b.m59054a(adTemplate) ? 2 : 1, true);
                            }
                        } catch (Throwable th) {
                            ServiceProvider.reportSdkCaughtException(th);
                        }
                        C13051c.m59140d(C13051c.this, true);
                    }
                    C13047c.m59108a(C13051c.this.f55015cS.mAdTemplate, 1, C13042b.m59054a(adTemplate) ? 2 : 1);
                    if (adTemplate.mPvReported) {
                        return;
                    }
                    C14554b c14554b = new C14554b();
                    C14543a.a aVar = new C14543a.a();
                    aVar.templateId = "101";
                    aVar.aLu = C15132a.m68954dB(C15136e.m69168eO(C13051c.this.f55015cS.mAdTemplate)) ? 1 : 2;
                    c14554b.m67223b(aVar);
                    C13959b.m64682wF().m64683a(adTemplate, null, c14554b);
                    C13051c.this.f55015cS.m59058aa();
                    C13047c.m59119b(adTemplate, 1, C13042b.m59054a(adTemplate) ? 2 : 1);
                    C13047c.m59109a(adTemplate, SystemClock.elapsedRealtime() - C13051c.this.f55015cS.f54979bU, 1, C13042b.m59054a(adTemplate) ? 2 : 1);
                }

                @Override // com.kwad.components.p890ad.p894c.p896b.ViewOnClickListenerC13043a.a
                /* JADX INFO: renamed from: a */
                public final void mo59088a(final int i, int i2, final AdTemplate adTemplate) {
                    C13606a.a aVarM63200a = new C13606a.a(C13051c.this.getContext()).m63206aJ(adTemplate).m63226ax(true).m63229b(new C13609d(adTemplate)).m63223au(false).m63210aN(i2).m63209aM(i).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.c.d.c.3.1
                        @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                        public final void onAdClicked() {
                            C14553a c14553a = new C14553a();
                            C14543a.a aVar = new C14543a.a();
                            c14553a.f59590QZ = aVar;
                            aVar.templateId = "101";
                            c14553a.f59594nm = i;
                            C14552c.m67130a(adTemplate, c14553a, (JSONObject) null);
                            if (C13051c.this.f55025dc) {
                                return;
                            }
                            C13051c.m59142e(C13051c.this, true);
                            AdTemplate adTemplate2 = adTemplate;
                            C13047c.m59120c(adTemplate2, 1, C13042b.m59054a(adTemplate2) ? 2 : 1);
                        }
                    });
                    C13606a.m63178a(aVarM63200a);
                    if (C13606a.m63183c(aVarM63200a)) {
                        return;
                    }
                    C13051c.this.f55015cS.m59059ab();
                    C13047c.m59122d(adTemplate, 1, C13042b.m59054a(adTemplate) ? 2 : 1);
                }

                @Override // com.kwad.components.p890ad.p894c.p896b.ViewOnClickListenerC13043a.a
                /* JADX INFO: renamed from: e */
                public final void mo59090e(AdTemplate adTemplate) {
                    C14552c.m67176h(adTemplate, null);
                    C13051c.this.f55015cS.m59060ac();
                    C13047c.m59125f(adTemplate, 1, C13042b.m59054a(adTemplate) ? 2 : 1);
                    C13051c.this.f55015cS.f54975bQ.removeAllViews();
                    C13051c.this.handler.removeCallbacksAndMessages(null);
                    C13047c.m59123e(adTemplate, 1, C13042b.m59054a(adTemplate) ? 2 : 1);
                    C13051c.this.onDestroy();
                }

                @Override // com.kwad.components.p890ad.p894c.p896b.ViewOnClickListenerC13043a.a
                /* JADX INFO: renamed from: o */
                public final void mo59091o(String str) {
                    C13051c.this.f55015cS.m59062c(0, "onMediaPlayError");
                    C13051c c13051c = C13051c.this;
                    C13047c.m59111a(c13051c.f55015cS.f54978bT.get(c13051c.f55028df), SystemClock.elapsedRealtime() - jElapsedRealtime, str);
                }
            });
            viewOnClickListenerC13043a.m59079a(this.f55015cS.f54977bS);
            C13042b c13042b = this.f55015cS;
            c13042b.m59061b(c13042b.f54978bT.get(this.f55028df));
            if (!this.f55019cW) {
                this.f55016cT = viewOnClickListenerC13043a;
                this.f55018cV.addView(viewOnClickListenerC13043a);
                this.f55016cT.m59083aq();
                this.handler.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.c.d.c.4
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        if (C13051c.this.f55017cU != null) {
                            C13051c.this.f55018cV.removeView(C13051c.this.f55017cU);
                        }
                        C13051c.this.f55021cY = false;
                    }
                }, 500L);
                this.f55019cW = true;
            } else {
                this.f55017cU = viewOnClickListenerC13043a;
                this.f55018cV.addView(viewOnClickListenerC13043a);
                this.f55017cU.m59083aq();
                this.handler.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.c.d.c.5
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        if (C13051c.this.f55016cT != null) {
                            C13051c.this.f55018cV.removeView(C13051c.this.f55016cT);
                        }
                        C13051c.this.f55021cY = false;
                    }
                }, 500L);
                this.f55019cW = false;
            }
            int i = this.f55028df + 1;
            this.f55028df = i;
            if (i == this.f55015cS.f54978bT.size()) {
                m59155aC();
                this.f55028df = 0;
            }
            if (!this.f55029dg) {
                this.f55029dg = true;
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewOnClickListenerC13043a, "translationX", this.f55018cV.getWidth(), 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        } catch (Exception e) {
            C13589a.reportSdkCaughtException(e);
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: aC */
    public final void m59155aC() {
        final SceneImpl sceneImplCovert = SceneImpl.covert(C13057g.f55061cf);
        sceneImplCovert.setBidResponse(null);
        sceneImplCovert.setBidResponseV2(null);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C14479e.m66883d(sceneImplCovert);
        C13047c.m59112a(sceneImplCovert, this.f55024db ? 2 : 1);
        boolean zM64747b = C13977t.m64745wU().m64747b(sceneImplCovert, "loadBannerAd");
        sceneImplCovert.setAdStyle(5);
        KsAdLoadManager.m59006O().m59009a(new C13951a.a().m64652e(new ImpInfo(sceneImplCovert)).m64651aZ(zM64747b).m64649a(new InterfaceC13947j() { // from class: com.kwad.components.ad.c.d.c.7
            @Override // com.kwad.components.core.request.InterfaceC13947j
            @WorkerThread
            /* JADX INFO: renamed from: ak */
            public final void mo59161ak() {
            }
        }).m64648a(new C13941d() { // from class: com.kwad.components.ad.c.d.c.6
            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
            public final void onError(int i, String str) {
                C13051c.this.handler.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.c.d.c.6.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        if (C13051c.this.f55024db) {
                            C13051c.this.f55021cY = true;
                        } else {
                            C13051c.this.m59155aC();
                            C13051c.this.f55024db = true;
                        }
                    }
                }, C14969e.m68153KE());
                C13047c.m59115a(sceneImplCovert, i, str, SystemClock.elapsedRealtime() - jCurrentTimeMillis, C13051c.this.f55024db ? 1 : 0);
            }

            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.AbstractC13940c
            /* JADX INFO: renamed from: a */
            public final void mo59160a(@NonNull AdResultData adResultData, boolean z) {
                C13047c.m59114a(sceneImplCovert, C13051c.this.f55015cS.f54978bT.size(), SystemClock.elapsedRealtime() - jCurrentTimeMillis, C13051c.this.f55024db ? 1 : 0);
                C13051c.this.f55024db = false;
                C13051c.this.f55015cS.f54978bT = adResultData.getAdTemplateList();
                if (C13051c.this.f55015cS.f54978bT.isEmpty()) {
                    onError(C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg);
                    C15624l.m71393at("bannerAd_", "数据为空");
                }
            }
        }).m64653wd());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacksAndMessages(null);
    }
}
