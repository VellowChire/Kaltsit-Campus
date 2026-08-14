package com.kwad.components.p890ad.fullscreen.p912c;

import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1005n.AbstractC13774b;
import com.kwad.components.core.p976e.p981e.C13618g;
import com.kwad.components.core.p976e.p981e.InterfaceC13617f;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1046e.C14166c;
import com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g;
import com.kwad.components.p890ad.fullscreen.C13139b;
import com.kwad.components.p890ad.fullscreen.p912c.p913a.C13149f;
import com.kwad.components.p890ad.fullscreen.p912c.p915c.C13153a;
import com.kwad.components.p890ad.fullscreen.p912c.p915c.C13154b;
import com.kwad.components.p890ad.fullscreen.p912c.p915c.C13155c;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.RewardRenderResult;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.page.BackPressHandleResult;
import com.kwad.components.p890ad.reward.presenter.C13383a;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.C13391d;
import com.kwad.components.p890ad.reward.presenter.C13401e;
import com.kwad.components.p890ad.reward.presenter.C13418j;
import com.kwad.components.p890ad.reward.presenter.C13419k;
import com.kwad.components.p890ad.reward.presenter.C13420l;
import com.kwad.components.p890ad.reward.presenter.C13421m;
import com.kwad.components.p890ad.reward.presenter.C13446r;
import com.kwad.components.p890ad.reward.presenter.C13450v;
import com.kwad.components.p890ad.reward.presenter.p956b.C13386a;
import com.kwad.components.p890ad.reward.presenter.p956b.C13387b;
import com.kwad.components.p890ad.reward.presenter.p956b.C13388c;
import com.kwad.components.p890ad.reward.presenter.p957c.C13390a;
import com.kwad.components.p890ad.reward.presenter.p958d.C13396b;
import com.kwad.components.p890ad.reward.presenter.p961e.C13402a;
import com.kwad.components.p890ad.reward.presenter.p962f.C13405b;
import com.kwad.components.p890ad.reward.presenter.p962f.C13409f;
import com.kwad.components.p890ad.reward.presenter.p962f.C13411h;
import com.kwad.components.p890ad.reward.presenter.platdetail.C13443b;
import com.kwad.components.p890ad.reward.presenter.platdetail.C13444c;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.C13439c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13150b extends C13385b implements InterfaceC13279g, InterfaceC13617f {

    /* JADX INFO: renamed from: ki */
    private C13139b f55748ki;

    /* JADX INFO: renamed from: kj */
    private AbstractC13774b f55749kj;

    /* JADX INFO: renamed from: kk */
    @Nullable
    private C13446r f55750kk;

    /* JADX INFO: renamed from: kl */
    private FrameLayout f55751kl;

    /* JADX INFO: renamed from: km */
    private C13405b f55752km;

    /* JADX INFO: renamed from: kn */
    private AbstractC14174g f55753kn;

    /* JADX INFO: renamed from: ko */
    @Nullable
    private C13402a f55754ko;

    /* JADX INFO: renamed from: kp */
    private C13409f f55755kp;

    /* JADX INFO: renamed from: kq */
    private boolean f55756kq = false;
    private ViewGroup mRootContainer;

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    public final int getPriority() {
        return 0;
    }

    public C13150b(AbstractC13774b abstractC13774b, ViewGroup viewGroup, C13139b c13139b, C13290g c13290g) {
        this.f55749kj = abstractC13774b;
        this.f55748ki = c13139b;
        this.mRootContainer = viewGroup;
        this.f57143uj = c13290g;
        m60039dh();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55751kl = (FrameLayout) this.mRootContainer.findViewById(C14385R.id.ksad_reward_play_layout);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m60035a(C13290g c13290g) {
        if (!C14969e.m68118JM()) {
            C13349c.m61326a(c13290g.mAdTemplate, TKRenderFailReason.SWITCH_CLOSE);
            return false;
        }
        if (C15132a.m68880bj(C15136e.m69168eO(c13290g.mAdTemplate))) {
            return false;
        }
        AdMatrixInfo.FullScreenInfo fullScreenInfoM69037dV = C15133b.m69037dV(c13290g.mAdTemplate);
        if (fullScreenInfoM69037dV != null && fullScreenInfoM69037dV.renderType == 1) {
            return true;
        }
        C13349c.m61326a(c13290g.mAdTemplate, TKRenderFailReason.TK_FILE_LOAD_ERROR);
        return false;
    }

    /* JADX INFO: renamed from: dh */
    private void m60039dh() {
        if (this.f55748ki == null) {
            return;
        }
        m60044dm();
        AdInfo adInfoM59974da = this.f55748ki.m59974da();
        boolean zM68970dj = C15132a.m68970dj(adInfoM59974da);
        boolean zM69085eM = C15133b.m69085eM(adInfoM59974da);
        if (zM68970dj) {
            this.f57143uj.m61051a(RewardRenderResult.LIVE_TK);
            C14166c.m65255zG().m65256a(m60045dn());
            m60041dj();
        } else if (zM69085eM) {
            C14166c.m65255zG().m65256a(m60045dn());
            this.f57143uj.m61051a(RewardRenderResult.TK_IMAGE);
            m60042dk();
        } else if (m60035a(this.f57143uj)) {
            this.f57143uj.m61051a(RewardRenderResult.FULLSCREEN_TK);
            m60043dl();
            C14166c.m65255zG().m65256a(m60045dn());
        } else {
            this.f57143uj.m61051a(RewardRenderResult.DEFAULT);
            m60040di();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: di */
    public void m60040di() {
        C14166c.m65255zG().m65257b(this.f55753kn);
        C13618g.m63360qK().m63361a(this);
        AdTemplate adTemplate = this.f55748ki.getAdTemplate();
        AdInfo adInfoM59974da = this.f55748ki.m59974da();
        boolean z = this.f55748ki.m59975db() && !C15564as.isOrientationPortrait();
        if (this.f55748ki.f55681jM) {
            m60033a(this);
        }
        m70402a(new C13450v(), true);
        if (C15132a.m68812aV(adInfoM59974da)) {
            m70402a(new C13391d(), true);
        }
        m70402a(new C13421m(), true);
        m70402a(new C13444c(), true);
        if (C15133b.m69022dN(adInfoM59974da)) {
            m70402a(new C13411h(), true);
        }
        if (!z) {
            m70402a(new C13439c(), true);
        }
        m70402a(new C13390a(), true);
        if (C15133b.m69087ea(adTemplate)) {
            m70402a(new C13149f(), true);
        }
        if (C15132a.m68880bj(adInfoM59974da)) {
            m70402a(new C13443b(), true);
        }
        m70402a(new C13420l(), true);
        if (C15132a.m68925cY(adInfoM59974da)) {
            m70402a(new C13388c(), true);
            m70402a(new C13387b(), true);
            m70402a(new C13419k(), true);
            m70402a(new C13386a(), true);
        }
        C13446r c13446r = new C13446r(adTemplate, false, false);
        this.f55750kk = c13446r;
        m70402a((Presenter) c13446r, true);
        m70402a(new C13152c(), true);
        m70402a(new C13143a(), true);
        m70402a(new C13396b(adTemplate, false), true);
        m70402a(new C13401e(adInfoM59974da, this.mRootContainer), true);
        m70402a(new C13418j(), true);
        try {
            C13290g c13290g = this.f57143uj;
            if (c13290g.mStartRenderTime > 0) {
                C14478d.m66875b(C15136e.m69162eI(c13290g.mAdTemplate), 1, SystemClock.elapsedRealtime() - this.f57143uj.mStartRenderTime);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: dj */
    private void m60041dj() {
        C13155c c13155c = new C13155c();
        this.f55752km = c13155c;
        m70401a(c13155c);
    }

    /* JADX INFO: renamed from: dk */
    private void m60042dk() {
        C13153a c13153a = new C13153a();
        this.f55755kp = c13153a;
        m70401a(c13153a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m60033a(C13150b c13150b) {
        if (this.f55756kq) {
            return;
        }
        c13150b.m70402a((Presenter) new C13383a(this.f57143uj), true);
        this.f55756kq = true;
    }

    /* JADX INFO: renamed from: dl */
    private void m60043dl() {
        m70402a((Presenter) new C13154b(), true);
    }

    /* JADX INFO: renamed from: dm */
    private void m60044dm() {
        AdInfo adInfoM59974da = this.f55748ki.m59974da();
        if (!this.f55748ki.f55681jM) {
            m60033a(this);
        }
        if (C15133b.m69082eJ(adInfoM59974da) && C15564as.isOrientationPortrait()) {
            C13402a c13402a = new C13402a();
            this.f55754ko = c13402a;
            m70402a((Presenter) c13402a, true);
        }
    }

    /* JADX INFO: renamed from: dn */
    private AbstractC14174g m60045dn() {
        if (this.f55753kn == null) {
            this.f55753kn = new AbstractC14174g() { // from class: com.kwad.components.ad.fullscreen.c.b.1
                @Override // com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g
                /* JADX INFO: renamed from: a */
                public final void mo60053a(String str, long j, long j2, long j3) {
                    try {
                        if (C13150b.this.f57143uj.mStartRenderTime > 0) {
                            C14478d.m66875b(C15136e.m69162eI(C13150b.this.f57143uj.mAdTemplate), 2, SystemClock.elapsedRealtime() - C13150b.this.f57143uj.mStartRenderTime);
                        }
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                    C13150b.this.f57143uj.f56604na = true;
                }

                @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14169b
                /* JADX INFO: renamed from: x */
                public final void mo60054x(String str) {
                    if ("tk_fullscreen".equals(str) || "tk_live_video".equals(str)) {
                        C13150b c13150b = C13150b.this;
                        c13150b.m60033a(c13150b);
                        C13290g.m61020a(C13150b.this.getContext(), C13150b.this.f57143uj, C13150b.this.m60046do());
                        C13150b.this.m60040di();
                        return;
                    }
                    if ("tk_image_video".equals(str)) {
                        C13150b c13150b2 = C13150b.this;
                        c13150b2.m60033a(c13150b2);
                        C13150b.this.f57143uj.m61051a(RewardRenderResult.DEFAULT);
                        C13150b.this.m60040di();
                    }
                }
            };
        }
        return this.f55753kn;
    }

    public final boolean onBackPressed() {
        C13446r c13446r = this.f55750kk;
        if (c13446r != null && c13446r.onBackPressed()) {
            return true;
        }
        C13402a c13402a = this.f55754ko;
        if (c13402a != null && c13402a.m61676hJ() == BackPressHandleResult.HANDLED) {
            return true;
        }
        C13405b c13405b = this.f55752km;
        return c13405b != null && c13405b.m61744hJ() == BackPressHandleResult.HANDLED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: do */
    public FrameLayout m60046do() {
        if (this.f55751kl == null) {
            this.f55751kl = (FrameLayout) this.mRootContainer.findViewById(C14385R.id.ksad_reward_play_layout);
        }
        return this.f55751kl;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.m61068b(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.m61077c(this);
        C13618g.m63360qK().m63362b(this);
        C14166c.m65255zG().m65257b(this.f55753kn);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    /* JADX INFO: renamed from: dd */
    public final void mo59968dd() {
        this.f57143uj.m61041D(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC13279g interfaceC13279g) {
        return getPriority() - interfaceC13279g.getPriority();
    }

    @Override // com.kwad.components.core.p976e.p981e.InterfaceC13617f
    public final void show() {
        this.f57143uj.m61082gQ();
        this.f57143uj.m61043E(true);
    }

    @Override // com.kwad.components.core.p976e.p981e.InterfaceC13617f
    public final void dismiss() {
        this.f57143uj.m61043E(false);
        this.f57143uj.m61081gP();
    }
}
