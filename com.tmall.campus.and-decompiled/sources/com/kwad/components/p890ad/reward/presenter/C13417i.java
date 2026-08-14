package com.kwad.components.p890ad.reward.presenter;

import com.kwad.components.core.playable.C13907a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C13417i {
    /* JADX INFO: renamed from: z */
    public static boolean m61878z(C13290g c13290g) {
        C13907a c13907a;
        AdTemplate adTemplate = c13290g.mAdTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if ((C15132a.m68861bQ(adInfoM69168eO) && (c13907a = c13290g.f56605sA) != null && c13907a.m64513vz()) || C13256b.m60913l(adInfoM69168eO) || adTemplate.mXiaomiAppStoreDetailViewOpen) {
            return false;
        }
        if (C13256b.m60907hX()) {
            return true;
        }
        return C15132a.m68802aL(adInfoM69168eO) && C15132a.m68842az(adInfoM69168eO);
    }
}
