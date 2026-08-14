package com.kwad.components.p890ad.reward.presenter.p963g;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.reward.C13257b;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13284l;
import com.kwad.components.p890ad.reward.p950l.C13336d;
import com.kwad.components.p890ad.reward.p950l.p952b.C13334a;
import com.kwad.components.p890ad.reward.p954n.C13355c;
import com.kwad.components.p890ad.reward.p954n.C13357e;
import com.kwad.components.p890ad.reward.p954n.C13369q;
import com.kwad.components.p890ad.reward.p954n.InterfaceC13358f;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.app.C14440b;
import com.kwad.sdk.app.InterfaceC14439a;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.g.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13414b extends C13385b implements C13355c.a, InterfaceC14439a, InterfaceC15249a, InterfaceC15645d {

    /* JADX INFO: renamed from: Bm */
    private static float f57326Bm = 0.4548105f;

    /* JADX INFO: renamed from: Bf */
    @Nullable
    private ViewGroup f57327Bf;

    /* JADX INFO: renamed from: Bg */
    @Nullable
    private C13369q f57328Bg;

    /* JADX INFO: renamed from: Bh */
    private ViewGroup f57329Bh;

    /* JADX INFO: renamed from: Bi */
    private C13357e f57330Bi;

    /* JADX INFO: renamed from: Bj */
    private C13355c f57331Bj;

    /* JADX INFO: renamed from: Bk */
    @Nullable
    private C13355c f57332Bk;
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: ti */
    private C13334a f57337ti;

    /* JADX INFO: renamed from: Bn */
    private int f57333Bn = 15;

    /* JADX INFO: renamed from: Bo */
    private long f57334Bo = -1;

    /* JADX INFO: renamed from: Bp */
    private boolean f57335Bp = false;
    private final InterfaceC13284l mRewardVerifyListener = new InterfaceC13284l() { // from class: com.kwad.components.ad.reward.presenter.g.b.3
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13284l
        public final void onRewardVerify() {
            if (C13414b.this.f57331Bj != null && C13290g.m61016T(C13414b.this.f57143uj.mAdTemplate)) {
                C13414b.this.f57331Bj.m61403lw();
            }
            if (C13414b.this.f57332Bk != null) {
                C13414b.this.f57332Bk.m61403lw();
            }
        }
    };

    /* JADX INFO: renamed from: Bq */
    private InterfaceC14963c f57336Bq = new AbstractC14964d() { // from class: com.kwad.components.ad.reward.presenter.g.b.4
        @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
        public final void onBackToForeground() {
            super.onBackToForeground();
            C13414b.this.m61843Y(true);
        }

        @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
        public final void onBackToBackground() {
            super.onBackToBackground();
            C13414b.this.m61843Y(false);
        }
    };

    @Override // com.kwad.sdk.app.InterfaceC14439a
    /* JADX INFO: renamed from: W */
    public final void mo61854W(String str) {
    }

    @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
    /* JADX INFO: renamed from: a */
    public final void mo59194a(@Nullable C15252a c15252a) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14994c.m68247d("LaunchAppTaskPresenter", "onBind");
        if (C13290g.m61014R(this.f57143uj.mAdTemplate)) {
            this.mAdInfo = C15136e.m69168eO(this.f57143uj.mAdTemplate);
            this.f57333Bn = C13256b.m60897hN();
            C14962b.m68046LW();
            C14962b.m68049a(this.f57336Bq);
            C13257b.m60914gw().m60916a(this.mRewardVerifyListener);
            C13334a c13334aM61249le = C13336d.m61249le();
            this.f57337ti = c13334aM61249le;
            this.f57143uj.f56642ti = c13334aM61249le;
            C13334a.m61241a(c13334aM61249le, getContext(), this.f57143uj.mAdTemplate);
            AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_root_container);
            ViewGroup viewGroup = (ViewGroup) findViewById(C14385R.id.ksad_activity_apk_info_area_native);
            this.f57327Bf = viewGroup;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                C13355c c13355c = new C13355c(this.f57327Bf);
                this.f57332Bk = c13355c;
                c13355c.m61399a(this.f57143uj.mApkDownloadHelper);
                this.f57332Bk.m61398a(this);
                this.f57332Bk.m61400c(this.f57143uj.mAdTemplate, false);
                ((KSFrameLayout) findViewById(C14385R.id.ksad_right_area_webview_container)).setWidthBasedRatio(false);
                C13369q c13369q = new C13369q((KsAdWebView) findViewById(C14385R.id.ksad_right_area_webview), this.f57327Bf, this.f57143uj.mApkDownloadHelper, this);
                this.f57328Bg = c13369q;
                c13369q.m61424a(this.f57143uj.mAdTemplate, adBaseFrameLayout);
            }
            C14440b.m66581HO().m66607a(this);
            m61847a(adBaseFrameLayout);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m61847a(AdBaseFrameLayout adBaseFrameLayout) {
        getContext();
        if (!C15564as.m71004VM()) {
            C14994c.m68247d("LaunchAppTaskPresenter", "initBottomActionBar screen is horizontal");
            return;
        }
        ((ViewStub) findViewById(C14385R.id.ksad_reward_apk_info_stub)).inflate();
        ViewGroup viewGroup = (ViewGroup) findViewById(C14385R.id.ksad_reward_apk_info_card_native_container);
        this.f57329Bh = viewGroup;
        viewGroup.setClickable(true);
        new GestureDetectorOnGestureListenerC15649h(this.f57329Bh, this);
        final KSFrameLayout kSFrameLayout = (KSFrameLayout) findViewById(C14385R.id.ksad_reward_apk_info_card_root);
        kSFrameLayout.setRadius(getContext().getResources().getDimension(C14385R.dimen.ksad_reward_apk_info_card_step_icon_radius));
        final float dimension = getContext().getResources().getDimension(C14385R.dimen.ksad_reward_apk_info_card_height);
        kSFrameLayout.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.g.b.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                kSFrameLayout.getHeight();
            }
        });
        ViewGroup viewGroup2 = (ViewGroup) findViewById(C14385R.id.ksad_reward_apk_info_card_native_container);
        this.f57329Bh = viewGroup2;
        C13355c c13355c = new C13355c(viewGroup2);
        this.f57331Bj = c13355c;
        c13355c.m61399a(this.f57143uj.mApkDownloadHelper);
        this.f57331Bj.m61398a(this);
        this.f57331Bj.m61400c(this.f57143uj.mAdTemplate, false);
        C13357e c13357e = new C13357e((KsAdWebView) findViewById(C14385R.id.ksad_reward_apk_info_card_h5), this.f57329Bh, this.f57143uj.mApkDownloadHelper, this);
        this.f57330Bi = c13357e;
        c13357e.m61423a(new InterfaceC13358f() { // from class: com.kwad.components.ad.reward.presenter.g.b.2
            @Override // com.kwad.components.p890ad.reward.p954n.InterfaceC13358f
            /* JADX INFO: renamed from: i */
            public final void mo61426i(String str, int i) {
                C14994c.m68247d("LaunchAppTaskPresenter", "onUpdateDownloadProgress downloadStatus: " + C15136e.m69168eO(C13414b.this.f57143uj.mAdTemplate).status);
                C13414b.this.f57331Bj.m61401j(str, i);
            }
        });
        this.f57330Bi.m61424a(this.f57143uj.mAdTemplate, adBaseFrameLayout);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14994c.m68247d("LaunchAppTaskPresenter", "onUnbind");
        C14962b.m68046LW();
        C14962b.m68050b(this.f57336Bq);
        C13257b.m60914gw().m60917b(this.mRewardVerifyListener);
        C14440b.m66581HO().m66608b(this);
        C13357e c13357e = this.f57330Bi;
        if (c13357e != null) {
            c13357e.m61425ly();
            this.f57330Bi = null;
        }
        C13355c c13355c = this.f57332Bk;
        if (c13355c != null) {
            c13355c.m61402lv();
        }
        this.f57143uj.f56642ti = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public void m61843Y(boolean z) {
        C13334a c13334a;
        C13334a.m61241a(this.f57337ti, getContext(), this.f57143uj.mAdTemplate);
        if (!this.f57337ti.m61248lm()) {
            if (z) {
                m61844Z(false);
            }
        } else {
            if (z) {
                boolean zM61852kz = m61852kz();
                if (zM61852kz && (c13334a = this.f57337ti) != null) {
                    c13334a.m61247ll();
                    C13257b.m60914gw().notifyRewardVerify();
                    this.f57143uj.f56632sy.onRewardVerify();
                }
                m61844Z(zM61852kz);
                return;
            }
            this.f57334Bo = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m61844Z(boolean z) {
        C14994c.m68247d("LaunchAppTaskPresenter", "showTaskToast hasShowCompletedToast: " + this.f57335Bp + " completed: " + z);
        if (this.f57335Bp) {
            return;
        }
        C15550ae.m70829c(getContext(), z ? "恭喜！任务达标啦，成功获取奖励~" : "哎呀，差一点就达标啦，再试一次~", 0);
        if (z) {
            this.f57335Bp = true;
        }
    }

    /* JADX INFO: renamed from: kz */
    private boolean m61852kz() {
        C14994c.m68247d("LaunchAppTaskPresenter", "checkUseAppTime appBackgroundTimestamp: " + this.f57334Bo);
        return this.f57334Bo >= 0 && System.currentTimeMillis() - this.f57334Bo > ((long) (this.f57333Bn * 1000));
    }

    @Override // com.kwad.components.p890ad.reward.p954n.C13355c.a
    /* JADX INFO: renamed from: d */
    public final void mo61404d(boolean z, int i) {
        this.f57143uj.m61065b(1, getContext(), z ? 1 : 153, 1);
    }

    @Override // com.kwad.sdk.app.InterfaceC14439a
    /* JADX INFO: renamed from: V */
    public final void mo61853V(String str) {
        if (TextUtils.equals(C15132a.m68795aE(this.mAdInfo), str)) {
            C13290g c13290g = this.f57143uj;
            if (c13290g.f56642ti == null || !C13290g.m61014R(c13290g.mAdTemplate)) {
                return;
            }
            this.f57143uj.f56642ti.m61246lj();
            C14962b.m68046LW();
            if (C14962b.isAppOnForeground()) {
                return;
            }
            this.f57334Bo = System.currentTimeMillis();
        }
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m61848aa(true);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.f57143uj.mAdTemplate, f, f2, f3, f4)) {
            m61848aa(false);
        }
    }

    /* JADX INFO: renamed from: aa */
    private void m61848aa(boolean z) {
        this.f57143uj.m61046a(1, getContext(), z ? 1 : 153, 1);
    }
}
