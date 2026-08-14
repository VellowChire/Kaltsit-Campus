package com.kwad.components.p890ad.reward.presenter.p956b;

import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p954n.C13370r;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13367o;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.InterfaceC13437a;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.b.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13388c extends C13385b implements InterfaceC13437a {

    /* JADX INFO: renamed from: sB */
    private RewardActionBarControl f57156sB;

    /* JADX INFO: renamed from: wP */
    private C14012m f57157wP = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.b.c.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            if (C13388c.this.f57143uj != null && C13388c.this.f57143uj.mAdTemplate != null && C13388c.this.f57143uj.mAdTemplate.mLiveDetailRewardFromAdLive != null) {
                C13388c.this.f57143uj.mAdTemplate.mLiveDetailRewardFromAdLive.hasRewardTime = j2 / 1000;
            }
            C13388c.this.m61575iR();
        }
    };

    /* JADX INFO: renamed from: yl */
    @Nullable
    private ViewOnClickListenerC13367o f57158yl;

    @Override // com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.InterfaceC13437a
    /* JADX INFO: renamed from: a */
    public final void mo61576a(RewardActionBarControl.ShowActionBarResult showActionBarResult, View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iR */
    public void m61575iR() {
        this.f57156sB.m61948Q(false);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13290g c13290g = this.f57143uj;
        this.f57156sB = c13290g.f56606sB;
        c13290g.f56633sz.m61281a(this.f57157wP);
        AdTemplate adTemplate = this.f57143uj.mAdTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15132a.m68925cY(adInfoM69168eO)) {
            if (this.f57158yl == null) {
                this.f57158yl = new ViewOnClickListenerC13367o(this.f57143uj);
            }
            this.f57158yl.m61494b(this.f57143uj.mRootContainer, C15132a.m68882bl(adInfoM69168eO));
            this.f57158yl.m61413b(C13370r.m61501ah(adTemplate));
            findViewById(C14385R.id.ksad_reward_origin_live_root).setVisibility(8);
        }
        this.f57143uj.f56606sB.m61952a(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61283b(this.f57157wP);
        this.f57143uj.f56606sB.m61953b(this);
        ViewOnClickListenerC13367o viewOnClickListenerC13367o = this.f57158yl;
        if (viewOnClickListenerC13367o != null) {
            viewOnClickListenerC13367o.onUnbind();
        }
    }
}
