package com.kwad.components.p890ad.reward.presenter;

import android.view.ViewGroup;
import android.view.ViewStub;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p939b.C13260c;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13366n;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.C13440d;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.C13441e;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13401e extends C13385b {
    private AdInfo mAdInfo;

    public C13401e(AdInfo adInfo, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        this.mAdInfo = adInfo;
        if (C13256b.m60911j(adInfo)) {
            final C13260c c13260c = new C13260c();
            m70401a(c13260c);
            ViewStub viewStub = (ViewStub) viewGroup.findViewById(C14385R.id.ksad_reward_order_card);
            if (viewStub != null) {
                viewGroup3 = (ViewGroup) viewStub.inflate();
            } else {
                viewGroup3 = (ViewGroup) viewGroup.findViewById(C14385R.id.ksad_reward_order_root);
            }
            m70401a(new C13441e(viewGroup3, new ViewOnClickListenerC13366n.a() { // from class: com.kwad.components.ad.reward.presenter.e.1
                @Override // com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13366n.a
                /* JADX INFO: renamed from: iQ */
                public final void mo61487iQ() {
                    c13260c.showDialog();
                }
            }));
            return;
        }
        if (C15132a.m68942cp(adInfo) == 1) {
            ViewStub viewStub2 = (ViewStub) viewGroup.findViewById(C14385R.id.ksad_reward_jinniu_card);
            if (viewStub2 != null) {
                viewGroup2 = (ViewGroup) viewStub2.inflate();
            } else {
                viewGroup2 = (ViewGroup) viewGroup.findViewById(C14385R.id.ksad_reward_jinniu_root);
            }
            m70401a(new C13440d(viewGroup2));
        }
    }
}
