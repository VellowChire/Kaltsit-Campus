package com.kwad.components.p890ad.splashscreen.presenter;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.p890ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.components.p890ad.splashscreen.monitor.C13504a;
import com.kwad.components.p890ad.splashscreen.p969d.C13493a;
import com.kwad.components.p890ad.splashscreen.p970e.C13497c;
import com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b;
import com.kwad.components.p890ad.splashscreen.widget.SkipView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15598bx;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13512c extends C13514e implements InterfaceC15067c {

    /* JADX INFO: renamed from: Hu */
    private TextView f57940Hu;

    /* JADX INFO: renamed from: Hv */
    private InterfaceC13559b f57941Hv;

    /* JADX INFO: renamed from: Hw */
    private AdInfo.AdPreloadInfo f57942Hw;

    /* JADX INFO: renamed from: Hx */
    private boolean f57943Hx = false;

    /* JADX INFO: renamed from: Hy */
    private View f57944Hy;

    /* JADX INFO: renamed from: wx */
    private AdInfo f57945wx;

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14994c.m68247d("SkipAdPresenter", "onBind");
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57954HC.mAdTemplate);
        this.f57945wx = adInfoM69168eO;
        m62446u(adInfoM69168eO);
        m62448w(this.f57945wx);
        if (m62447v(this.f57945wx)) {
            this.f57941Hv = (InterfaceC13559b) findViewById(C13497c.m62315A(this.f57945wx) ? C14385R.id.ksad_splash_skip_right_view : C14385R.id.ksad_splash_skip_left_view);
        } else {
            this.f57941Hv = (InterfaceC13559b) findViewById(C13497c.m62315A(this.f57945wx) ? C14385R.id.ksad_splash_circle_skip_right_view : C14385R.id.ksad_splash_circle_skip_left_view);
        }
        this.f57941Hv.mo62847a(m62443mw(), this.f57945wx);
        this.f57941Hv.setOnViewListener(new SkipView.InterfaceC13556a() { // from class: com.kwad.components.ad.splashscreen.presenter.c.1
            @Override // com.kwad.components.p890ad.splashscreen.widget.SkipView.InterfaceC13556a
            /* JADX INFO: renamed from: mA */
            public final void mo62452mA() {
                C13512c.this.m62444mx();
            }

            @Override // com.kwad.components.p890ad.splashscreen.widget.SkipView.InterfaceC13556a
            /* JADX INFO: renamed from: mB */
            public final void mo62453mB() {
                C13512c.this.m62450my();
            }

            @Override // com.kwad.components.p890ad.splashscreen.widget.SkipView.InterfaceC13556a
            /* JADX INFO: renamed from: ay */
            public final void mo62451ay(int i) {
                C13512c.this.f57954HC.m62335ax(i);
            }
        });
        m62449x(this.f57945wx);
        this.f57954HC.f57892GP.mo65466a(this);
    }

    /* JADX INFO: renamed from: u */
    private void m62446u(AdInfo adInfo) {
        findViewById(C13497c.m62315A(adInfo) ? C14385R.id.ksad_splash_right_top_root : C14385R.id.ksad_splash_left_top_root).setVisibility(0);
    }

    /* JADX INFO: renamed from: mw */
    private SplashSkipViewModel m62443mw() {
        SplashSkipViewModel splashSkipViewModel = new SplashSkipViewModel();
        AdInfo adInfo = this.f57945wx;
        AdInfo.AdSplashInfo adSplashInfo = adInfo.adSplashInfo;
        int i = adSplashInfo.imageDisplaySecond;
        if (i <= 0) {
            i = 5;
        }
        int iMin = Math.min(adSplashInfo.videoDisplaySecond, C15132a.m68776N(adInfo));
        if (C15132a.m68879bi(this.f57945wx)) {
            i = iMin;
        }
        splashSkipViewModel.skipSecond = i;
        return splashSkipViewModel;
    }

    /* JADX INFO: renamed from: v */
    private static boolean m62447v(AdInfo adInfo) {
        return !C15132a.m68905cI(adInfo);
    }

    /* JADX INFO: renamed from: w */
    private void m62448w(AdInfo adInfo) {
        int i;
        if (C13497c.m62315A(adInfo)) {
            i = C14385R.id.ksad_splash_preload_right_tips;
        } else {
            i = C14385R.id.ksad_splash_preload_left_tips;
        }
        this.f57940Hu = (TextView) findViewById(i);
        AdInfo.AdPreloadInfo adPreloadInfo = adInfo.adPreloadInfo;
        this.f57942Hw = adPreloadInfo;
        if (adPreloadInfo != null && !C15592br.isNullString(adPreloadInfo.preloadTips)) {
            this.f57940Hu.setVisibility(0);
            this.f57940Hu.setText(this.f57942Hw.preloadTips);
        } else {
            this.f57940Hu.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: x */
    private void m62449x(AdInfo adInfo) {
        this.f57944Hy = findViewById(C14385R.id.ksad_skip_view_area);
        if (C15132a.m68906cJ(adInfo) && adInfo.adSplashInfo.skipButtonPosition == 0) {
            this.f57944Hy.setVisibility(0);
            this.f57944Hy.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.presenter.c.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C13512c.this.m62444mx();
                }
            });
            this.f57944Hy.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.c.3
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ((View) C13512c.this.f57941Hv).post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.c.3.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            int iMo62848aA = C13512c.this.f57941Hv.mo62848aA(35);
                            ViewGroup.LayoutParams layoutParams = C13512c.this.f57944Hy.getLayoutParams();
                            layoutParams.width = iMo62848aA + C14445a.m66635a(C13512c.this.f57954HC.mRootContainer.getContext(), 66.0f);
                            C13512c.this.f57944Hy.setLayoutParams(layoutParams);
                        }
                    });
                }
            });
            return;
        }
        this.f57944Hy.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mx */
    public void m62444mx() {
        C13504a.m62360mt().m62365ao(this.f57954HC.mAdTemplate);
        this.f57954HC.m62351mo();
        JSONObject jSONObject = new JSONObject();
        C13493a c13493a = this.f57954HC.f57890GN;
        if (c13493a != null) {
            try {
                jSONObject.put("duration", c13493a.getCurrentPosition());
            } catch (JSONException e) {
                C14994c.printStackTrace(e);
            }
        }
        C14543a.a aVar = new C14543a.a();
        C15598bx c15598bx = this.f57954HC.mTimerHelper;
        if (c15598bx != null) {
            aVar.duration = c15598bx.getTime();
        }
        C14552c.m67143b(this.f57954HC.mAdTemplate, new C14554b().m67227ed(1).m67238el(22).m67223b(aVar), jSONObject);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57954HC.f57892GP.mo65467b(this);
        C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.c.4
            @Override // java.lang.Runnable
            public final void run() {
                if (C13512c.this.f57941Hv != null) {
                    C13512c.this.f57941Hv.mo62849cw();
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        C14994c.m68247d("SkipAdPresenter", "onPageVisible");
        this.f57941Hv.mo62846C(this.f57945wx);
        m62445mz();
    }

    /* JADX INFO: renamed from: my */
    public final void m62450my() {
        this.f57954HC.mRootContainer.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.c.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (AlertDialogC13602b.m63143pG()) {
                    C13512c.this.f57954HC.mRootContainer.postDelayed(this, 1000L);
                } else {
                    C13512c.this.f57954HC.m62349mm();
                }
            }
        });
    }

    /* JADX INFO: renamed from: mz */
    private synchronized void m62445mz() {
        if (!this.f57943Hx && this.f57941Hv != null) {
            if (C15132a.m68908cK(this.f57945wx) && C15132a.m68909cL(this.f57945wx)) {
                C14552c.m67139b(this.f57954HC.mAdTemplate, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, (JSONObject) null);
                this.f57943Hx = true;
            }
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        C14994c.m68247d("SkipAdPresenter", "onPageInvisible");
        this.f57941Hv.mo62845B(this.f57945wx);
    }
}
