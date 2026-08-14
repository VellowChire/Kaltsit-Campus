package com.kwad.components.p890ad.reward.p944g;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.p890ad.AbstractC13038c;
import com.kwad.components.p890ad.p892b.InterfaceC13036h;
import com.kwad.components.p890ad.reward.C13257b;
import com.kwad.components.p890ad.reward.retryReward.C13457d;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.p1151g.InterfaceC15341a;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.g.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13291a extends AbstractC13038c implements InterfaceC13036h {
    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
        C13457d.m62142kF().m62145kG();
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return InterfaceC13036h.class;
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13036h
    public final void loadRewardVideoAd(final KsScene ksScene, @NonNull final KsLoadManager.RewardVideoAdListener rewardVideoAdListener) {
        m59044a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.ad.reward.g.a.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    KsScene ksScene2 = ksScene;
                    C13292b.m61114a(ksScene2, new C13293c(ksScene2.getPosId(), rewardVideoAdListener));
                } else {
                    KsLoadManager.RewardVideoAdListener rewardVideoAdListener2 = rewardVideoAdListener;
                    C15085e c15085e = C15085e.aTn;
                    rewardVideoAdListener2.onError(c15085e.errorCode, c15085e.msg);
                }
            }
        });
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13036h
    public final void notifyRewardVerify() {
        C13257b.m60914gw().notifyRewardVerify();
    }
}
