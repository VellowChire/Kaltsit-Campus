package com.kwad.components.p890ad.reward.presenter.p958d.p959a;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.Nullable;
import com.kwad.components.core.playable.C13907a;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.p890ad.p932l.C13221b;
import com.kwad.components.p890ad.reward.C13257b;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13284l;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.p954n.C13363k;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.widget.tailframe.InterfaceC13482b;
import com.kwad.components.p890ad.reward.widget.tailframe.TailFrameView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.d.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13394b extends C13385b implements C14052as.b {

    /* JADX INFO: renamed from: Aa */
    private boolean f57189Aa;

    /* JADX INFO: renamed from: Ab */
    private C13363k f57190Ab;

    /* JADX INFO: renamed from: Ae */
    private Drawable f57193Ae;

    /* JADX INFO: renamed from: dW */
    @Nullable
    private C13221b f57194dW;
    private AdInfo mAdInfo;
    private DetailVideoView mDetailVideoView;

    /* JADX INFO: renamed from: zY */
    private TailFrameView f57196zY;

    /* JADX INFO: renamed from: zZ */
    private volatile boolean f57197zZ;

    /* JADX INFO: renamed from: xl */
    private boolean f57195xl = false;

    /* JADX INFO: renamed from: Ac */
    private int f57191Ac = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: Ad */
    private int f57192Ad = Integer.MIN_VALUE;
    private final InterfaceC13284l mRewardVerifyListener = new InterfaceC13284l() { // from class: com.kwad.components.ad.reward.presenter.d.a.b.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13284l
        public final void onRewardVerify() {
            C13394b.this.m61635jT();
            if (C13394b.this.f57196zY == null || !C13290g.m61016T(C13394b.this.mAdTemplate)) {
                return;
            }
            C13394b.this.f57196zY.m62225lw();
        }
    };
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.d.a.b.2
        @Override // com.kwad.components.p890ad.reward.p942e.AbstractC13273a, com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        public final int getPriority() {
            return -1;
        }

        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            if ((!C15136e.m69181fb(C13394b.this.mAdTemplate) && C13394b.this.f57195xl && !C13394b.this.f57143uj.m61091hc()) || C13394b.this.f57143uj.f56635tb || C13394b.this.f57143uj.f56641th) {
                return;
            }
            C13394b.this.f57189Aa = true;
            if (C13394b.this.f57194dW != null && C13394b.this.f57194dW.m60605bc()) {
                C13394b.this.f57189Aa = false;
            }
            C13394b.this.f57143uj.f56652ts = true ^ C13394b.this.f57189Aa;
            if (C13394b.this.f57189Aa) {
                if (C13394b.this.f57143uj.f56607sC != null) {
                    C13350d.m61338a(C13394b.this.f57143uj.mAdTemplate, C13394b.this.f57143uj.f56619sO, "end_card", C15133b.m69056dj(C13394b.this.mAdTemplate), System.currentTimeMillis() - C13394b.this.f57143uj.f56607sC.getLoadTime(), 1);
                }
                C13394b.this.m61626bt();
            }
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57196zY = (TailFrameView) findViewById(C14385R.id.ksad_video_tail_frame);
        DetailVideoView detailVideoView = (DetailVideoView) findViewById(C14385R.id.ksad_video_player);
        this.mDetailVideoView = detailVideoView;
        if (detailVideoView.getLayoutTransition() != null) {
            this.mDetailVideoView.getLayoutTransition().enableTransitionType(4);
        }
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13907a c13907a = this.f57143uj.f56605sA;
        if (c13907a != null) {
            c13907a.m64505a(this);
        }
        this.mAdInfo = C15136e.m69168eO(this.mAdTemplate);
        C13290g c13290g = this.f57143uj;
        this.f57194dW = c13290g.f56607sC;
        c13290g.m61068b(this.mPlayEndPageListener);
        C13257b.m60914gw().m60916a(this.mRewardVerifyListener);
        this.f57196zY.setCallerContext(this.f57143uj);
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_playend_native_jinniu);
        if (viewStub != null) {
            this.f57190Ab = new C13363k(this.f57143uj, viewStub);
        } else {
            this.f57190Ab = new C13363k(this.f57143uj, (ViewGroup) findViewById(C14385R.id.ksad_reward_jinniu_end_card_root));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jT */
    public void m61635jT() {
        if (this.f57197zZ) {
            return;
        }
        m61636jU();
    }

    /* JADX INFO: renamed from: jU */
    private void m61636jU() {
        C14994c.m68247d("RewardPlayEndNativeCardPresenter", "initTailView");
        this.f57196zY.m62223a(getContext(), this.f57143uj.mScreenOrientation == 0, m61638jW());
        this.f57197zZ = true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13907a c13907a = this.f57143uj.f56605sA;
        if (c13907a != null) {
            c13907a.m64508b(this);
        }
        C13257b.m60914gw().m60917b(this.mRewardVerifyListener);
        m61637jV();
        this.f57143uj.m61077c(this.mPlayEndPageListener);
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView != null) {
            int i = this.f57192Ad;
            if (i != Integer.MIN_VALUE) {
                detailVideoView.updateTextureViewGravity(i);
            }
            C14994c.m68247d("RewardPlayEndNativeCardPresenter", "onUnbind:  videoOriginalWidth :" + this.f57191Ac);
            int i2 = this.f57191Ac;
            if (i2 != Integer.MIN_VALUE) {
                m61623an(i2);
            }
            Drawable drawable = this.f57193Ae;
            if (drawable != null) {
                this.mDetailVideoView.setBackground(drawable);
            }
        }
    }

    /* JADX INFO: renamed from: an */
    private void m61623an(int i) {
        ViewGroup.LayoutParams layoutParams = this.mDetailVideoView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            this.mDetailVideoView.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: jV */
    private void m61637jV() {
        if (this.f57189Aa) {
            m61635jT();
            this.f57196zY.destroy();
            this.f57196zY.setVisibility(8);
            this.f57190Ab.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bt */
    public void m61626bt() {
        m61635jT();
        this.f57196zY.m62224a(new InterfaceC13482b() { // from class: com.kwad.components.ad.reward.presenter.d.a.b.3
            @Override // com.kwad.components.p890ad.reward.widget.tailframe.InterfaceC13482b
            /* JADX INFO: renamed from: P */
            public final void mo61646P(boolean z) {
                C13394b.this.m61620M(z);
            }
        });
        this.f57196zY.setVisibility(0);
    }

    /* JADX INFO: renamed from: jW */
    private boolean m61638jW() {
        AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68874bd = C15132a.m68874bd(this.mAdInfo);
        return materialFeatureM68874bd.height > materialFeatureM68874bd.width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m61620M(boolean z) {
        C13302b.m61171a(this.mAdTemplate, "native_id", (String) null, new C14554b().m67245f(this.f57143uj.mRootContainer.getTouchCoords()).m67225ec(z ? 2 : 153), this.f57143uj.mReportExtData);
        this.f57143uj.f56632sy.mo60066dc();
    }

    @Override // com.kwad.components.core.webview.jshandler.C14052as.b
    /* JADX INFO: renamed from: a */
    public final void mo59366a(C14052as.a aVar) {
        this.f57195xl = aVar.isSuccess();
    }
}
