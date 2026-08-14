package com.kwad.components.p890ad.reward.presenter;

import android.text.TextUtils;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13274b;
import com.kwad.sdk.app.C14440b;
import com.kwad.sdk.app.InterfaceC14439a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13415h extends C13385b implements InterfaceC14439a {
    private AdInfo mAdInfo;

    @Override // com.kwad.sdk.app.InterfaceC14439a
    /* JADX INFO: renamed from: W */
    public final void mo61854W(String str) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.mAdInfo = C15136e.m69168eO(this.f57143uj.mAdTemplate);
        C14440b.m66581HO().m66607a(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14440b.m66581HO().m66608b(this);
    }

    @Override // com.kwad.sdk.app.InterfaceC14439a
    /* JADX INFO: renamed from: V */
    public final void mo61853V(String str) {
        if (TextUtils.equals(C15132a.m68795aE(this.mAdInfo), str)) {
            AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57143uj.mAdTemplate);
            if (C15132a.m68811aU(adInfoM69168eO) && C15132a.m68810aT(adInfoM69168eO) == 1) {
                return;
            }
            InterfaceC13274b interfaceC13274b = this.f57143uj.f56632sy;
            if (interfaceC13274b != null) {
                interfaceC13274b.onRewardVerify();
            }
            this.f57143uj.f56633sz.pause();
            this.f57143uj.m61086gW();
        }
    }
}
