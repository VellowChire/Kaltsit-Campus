package com.kwad.components.p890ad.reward;

import android.content.Context;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1005n.AbstractC13774b;
import com.kwad.components.core.p976e.p981e.C13618g;
import com.kwad.components.core.p976e.p981e.InterfaceC13617f;
import com.kwad.components.core.webview.tachikoma.p1046e.C14166c;
import com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g;
import com.kwad.components.p890ad.reward.model.C13345c;
import com.kwad.components.p890ad.reward.p940c.C13262a;
import com.kwad.components.p890ad.reward.p941d.C13270a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.page.BackPressHandleResult;
import com.kwad.components.p890ad.reward.presenter.C13383a;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.C13389c;
import com.kwad.components.p890ad.reward.presenter.C13391d;
import com.kwad.components.p890ad.reward.presenter.C13401e;
import com.kwad.components.p890ad.reward.presenter.C13412g;
import com.kwad.components.p890ad.reward.presenter.C13415h;
import com.kwad.components.p890ad.reward.presenter.C13418j;
import com.kwad.components.p890ad.reward.presenter.C13419k;
import com.kwad.components.p890ad.reward.presenter.C13420l;
import com.kwad.components.p890ad.reward.presenter.C13421m;
import com.kwad.components.p890ad.reward.presenter.C13422n;
import com.kwad.components.p890ad.reward.presenter.C13446r;
import com.kwad.components.p890ad.reward.presenter.C13449u;
import com.kwad.components.p890ad.reward.presenter.C13450v;
import com.kwad.components.p890ad.reward.presenter.ViewOnClickListenerC13448t;
import com.kwad.components.p890ad.reward.presenter.p955a.C13384a;
import com.kwad.components.p890ad.reward.presenter.p956b.C13386a;
import com.kwad.components.p890ad.reward.presenter.p956b.C13387b;
import com.kwad.components.p890ad.reward.presenter.p956b.C13388c;
import com.kwad.components.p890ad.reward.presenter.p957c.C13390a;
import com.kwad.components.p890ad.reward.presenter.p958d.C13396b;
import com.kwad.components.p890ad.reward.presenter.p961e.C13402a;
import com.kwad.components.p890ad.reward.presenter.p962f.C13405b;
import com.kwad.components.p890ad.reward.presenter.p962f.C13406c;
import com.kwad.components.p890ad.reward.presenter.p962f.C13409f;
import com.kwad.components.p890ad.reward.presenter.p962f.C13411h;
import com.kwad.components.p890ad.reward.presenter.p964h.C13416a;
import com.kwad.components.p890ad.reward.presenter.platdetail.C13443b;
import com.kwad.components.p890ad.reward.presenter.platdetail.C13444c;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.C13439c;
import com.kwad.components.p890ad.reward.presenter.platdetail.p965a.C13430e;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C13352n extends C13385b implements InterfaceC13279g, InterfaceC13617f {

    /* JADX INFO: renamed from: kj */
    private AbstractC13774b f56946kj;

    /* JADX INFO: renamed from: kk */
    @Nullable
    private C13446r f56947kk;

    /* JADX INFO: renamed from: kl */
    private FrameLayout f56948kl;

    /* JADX INFO: renamed from: km */
    private C13405b f56949km;

    /* JADX INFO: renamed from: ko */
    @Nullable
    private C13402a f56950ko;

    /* JADX INFO: renamed from: kp */
    private C13409f f56951kp;
    private Context mContext;
    private C13345c mModel;
    private ViewGroup mRootContainer;

    /* JADX INFO: renamed from: uj */
    private C13290g f56954uj;

    /* JADX INFO: renamed from: uk */
    @Nullable
    private a f56955uk;

    /* JADX INFO: renamed from: kq */
    private boolean f56952kq = false;

    /* JADX INFO: renamed from: mU */
    private AbstractC14174g f56953mU = new AbstractC14174g() { // from class: com.kwad.components.ad.reward.n.1
        @Override // com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g
        /* JADX INFO: renamed from: a */
        public final void mo60053a(String str, long j, long j2, long j3) {
            try {
                if (C13352n.this.f56954uj.mStartRenderTime > 0) {
                    C14478d.m66875b(C15136e.m69162eI(C13352n.this.f56954uj.mAdTemplate), 2, SystemClock.elapsedRealtime() - C13352n.this.f56954uj.mStartRenderTime);
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
            C13352n.this.f56954uj.f56604na = true;
        }

        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14169b
        /* JADX INFO: renamed from: x */
        public final void mo60054x(String str) {
            if ("tk_reward".equals(str) || "tk_live_video".equals(str)) {
                C13352n c13352n = C13352n.this;
                c13352n.m61375a(c13352n);
                C13290g.m61020a(C13352n.this.getContext(), C13352n.this.f56954uj, C13352n.this.m61385do());
                C13352n.this.f56954uj.m61051a(RewardRenderResult.DEFAULT);
                C13352n c13352n2 = C13352n.this;
                c13352n2.m61378a(c13352n2.f56946kj, C13352n.this.mModel);
                return;
            }
            if ("tk_image_video".equals(str)) {
                C13352n c13352n3 = C13352n.this;
                c13352n3.m61375a(c13352n3);
                C13352n.this.f56954uj.m61051a(RewardRenderResult.DEFAULT);
                C13352n c13352n4 = C13352n.this;
                c13352n4.m61378a(c13352n4.f56946kj, C13352n.this.mModel);
            }
        }
    };

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.n$a */
    public interface a {
        void onUnbind();
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    public final int getPriority() {
        return 0;
    }

    public C13352n(AbstractC13774b abstractC13774b, Context context, ViewGroup viewGroup, C13345c c13345c, C13290g c13290g) {
        boolean z = false;
        this.mContext = context;
        this.mRootContainer = viewGroup;
        this.mModel = c13345c;
        this.f56954uj = c13290g;
        this.f56946kj = abstractC13774b;
        m61374a(c13345c);
        AdInfo adInfoM61315da = c13345c.m61315da();
        boolean zM69085eM = C15133b.m69085eM(adInfoM61315da);
        boolean z2 = (C15132a.m68925cY(adInfoM61315da) && m61379a(this.f56954uj.mAdResultData.adGlobalConfigInfo)) || C15132a.m68880bj(adInfoM61315da) || C13290g.m61016T(c13345c.getAdTemplate());
        if (C15132a.m68970dj(adInfoM61315da) && m61379a(this.f56954uj.mAdResultData.adGlobalConfigInfo)) {
            z = true;
        }
        C14994c.m68247d("RewardPresenter", "notFullTk: " + z2 + ", mLoadStrategy: " + this.f56954uj.f56653tt);
        if (z) {
            C14166c.m65255zG().m65256a(this.f56953mU);
            c13290g.m61051a(RewardRenderResult.LIVE_TK);
            m61383dj();
        } else if (zM69085eM) {
            C14166c.m65255zG().m65256a(this.f56953mU);
            c13290g.m61051a(RewardRenderResult.TK_IMAGE);
            m61384dk();
        } else if (!z2 && this.f56954uj.f56653tt.equals(LoadStrategy.FULL_TK)) {
            C14166c.m65255zG().m65256a(this.f56953mU);
            c13290g.m61051a(RewardRenderResult.NEO_TK);
            m61388hI();
        } else {
            c13290g.m61051a(RewardRenderResult.DEFAULT);
            m61378a(abstractC13774b, c13345c);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m61379a(AdGlobalConfigInfo adGlobalConfigInfo) {
        return adGlobalConfigInfo == null || adGlobalConfigInfo.neoPageType != 1;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f56948kl = (FrameLayout) this.mRootContainer.findViewById(C14385R.id.ksad_reward_play_layout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: do */
    public FrameLayout m61385do() {
        if (this.f56948kl == null) {
            this.f56948kl = (FrameLayout) this.mRootContainer.findViewById(C14385R.id.ksad_reward_play_layout);
        }
        return this.f56948kl;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f56954uj.m61068b(this);
        C13262a.m60954ih().setCallerContext(this.f56954uj);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f56954uj.m61077c(this);
        a aVar = this.f56955uk;
        if (aVar != null) {
            aVar.onUnbind();
        }
        C13618g.m63360qK().m63362b(this);
        C13262a.m60954ih().reset();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.f56946kj = null;
        C14166c.m65255zG().m65257b(this.f56953mU);
    }

    /* JADX INFO: renamed from: hI */
    private void m61388hI() {
        C13409f c13409f = new C13409f();
        this.f56951kp = c13409f;
        m70401a(c13409f);
    }

    /* JADX INFO: renamed from: dk */
    private void m61384dk() {
        C13406c c13406c = new C13406c();
        this.f56951kp = c13406c;
        m70401a(c13406c);
    }

    /* JADX INFO: renamed from: dj */
    private void m61383dj() {
        C13405b c13405b = new C13405b();
        this.f56949km = c13405b;
        m70401a(c13405b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61375a(C13352n c13352n) {
        if (this.f56952kq) {
            return;
        }
        c13352n.m70402a((Presenter) new C13383a(this.f56954uj), true);
        this.f56952kq = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61378a(AbstractC13774b abstractC13774b, C13345c c13345c) {
        if (this.mModel == null) {
            return;
        }
        C13618g.m63360qK().m63361a(this);
        AdInfo adInfoM61315da = this.mModel.m61315da();
        AdTemplate adTemplate = this.mModel.getAdTemplate();
        if (c13345c.f56848jM) {
            m61375a(this);
        }
        m70402a(new C13450v(), true);
        if (C15132a.m68812aV(adInfoM61315da)) {
            m70402a(new C13391d(), true);
        }
        m70402a(new C13421m(), true);
        m70402a(new C13415h(), true);
        m70402a(new C13444c(), true);
        m70402a(new C13430e(), true);
        boolean zM61317iF = c13345c.m61317iF();
        boolean zM61318iG = c13345c.m61318iG();
        boolean z = c13345c.m61316db() && !C15564as.isOrientationPortrait();
        if (!zM61317iF && !zM61318iG && !z) {
            m70402a(new C13439c(), true);
        }
        m70402a(new C13422n(), true);
        m70402a(new C13389c(adInfoM61315da), true);
        m70402a(new C13396b(adTemplate, true), true);
        m70402a(new C13390a(), true);
        m70402a(new C13449u(), true);
        m70402a(new C13401e(adInfoM61315da, this.mRootContainer), true);
        C13446r c13446r = new C13446r(adTemplate);
        this.f56947kk = c13446r;
        m70402a((Presenter) c13446r, true);
        m70402a(new C13420l(), true);
        C13290g c13290g = this.f56954uj;
        if (c13290g.f56619sO && C13270a.m60974b(c13290g.mContext, C15136e.m69168eO(adTemplate))) {
            m70402a(new C13384a(), true);
        }
        if (C15133b.m69089eb(adTemplate)) {
            m70402a(new ViewOnClickListenerC13448t(), true);
        }
        if (C15132a.m68880bj(adInfoM61315da)) {
            m70402a(new C13443b(), true);
        }
        if (C15132a.m68925cY(adInfoM61315da)) {
            m70402a(new C13388c(), true);
            m70402a(new C13386a(), true);
            m70402a(new C13387b(), true);
            m70402a(new C13419k(), true);
        }
        m70402a(new C13418j(), true);
        try {
            C13290g c13290g2 = this.f56954uj;
            if (c13290g2.mStartRenderTime > 0) {
                C14478d.m66875b(C15136e.m69162eI(c13290g2.mAdTemplate), 1, SystemClock.elapsedRealtime() - this.f56954uj.mStartRenderTime);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m61374a(C13345c c13345c) {
        AdInfo adInfoM61315da = c13345c.m61315da();
        if (!c13345c.f56848jM) {
            m61375a(this);
        }
        if (C13290g.m61032g(adInfoM61315da)) {
            m70401a(new C13412g());
        }
        if (C15132a.m68811aU(adInfoM61315da) && C15564as.m71004VM()) {
            m70401a(new C13416a());
        }
        if (C15133b.m69022dN(adInfoM61315da)) {
            m70401a(new C13411h());
        }
        if (C15133b.m69082eJ(adInfoM61315da) && C15564as.isOrientationPortrait()) {
            C13402a c13402a = new C13402a();
            this.f56950ko = c13402a;
            m70401a(c13402a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m61389a(@Nullable a aVar) {
        this.f56955uk = aVar;
    }

    /* JADX INFO: renamed from: hJ */
    public final BackPressHandleResult m61390hJ() {
        C13446r c13446r = this.f56947kk;
        if (c13446r != null && c13446r.onBackPressed()) {
            return BackPressHandleResult.HANDLED;
        }
        C13402a c13402a = this.f56950ko;
        if (c13402a != null) {
            BackPressHandleResult backPressHandleResultM61676hJ = c13402a.m61676hJ();
            BackPressHandleResult backPressHandleResult = BackPressHandleResult.HANDLED;
            if (backPressHandleResultM61676hJ == backPressHandleResult) {
                return backPressHandleResult;
            }
        }
        C13405b c13405b = this.f56949km;
        if (c13405b != null) {
            return c13405b.m61744hJ();
        }
        C13409f c13409f = this.f56951kp;
        if (c13409f != null) {
            return c13409f.m61824hJ();
        }
        return BackPressHandleResult.NOT_HANDLED;
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    /* JADX INFO: renamed from: dd */
    public final void mo59968dd() {
        this.f56954uj.m61041D(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC13279g interfaceC13279g) {
        return getPriority() - interfaceC13279g.getPriority();
    }

    @Override // com.kwad.components.core.p976e.p981e.InterfaceC13617f
    public final void show() {
        this.f56954uj.m61082gQ();
        this.f56954uj.m61043E(true);
    }

    @Override // com.kwad.components.core.p976e.p981e.InterfaceC13617f
    public final void dismiss() {
        this.f56954uj.m61043E(false);
        this.f56954uj.m61081gP();
    }
}
