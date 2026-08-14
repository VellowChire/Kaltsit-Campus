package com.kwad.components.p890ad.reward;

import android.content.Context;
import com.kwad.components.core.page.DownloadLandPageActivity;
import com.kwad.components.core.playable.C13907a;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C13330l {
    /* JADX INFO: renamed from: j */
    public static void m61229j(C13290g c13290g) {
        C13907a c13907a;
        AdTemplate adTemplate = c13290g.mAdTemplate;
        Context context = c13290g.mContext;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if ((C15132a.m68861bQ(adInfoM69168eO) && (c13907a = c13290g.f56605sA) != null && c13907a.m64513vz()) || C13256b.m60913l(adInfoM69168eO) || adTemplate.mXiaomiAppStoreDetailViewOpen || !C15132a.m68802aL(adInfoM69168eO) || !C15132a.m68842az(adInfoM69168eO) || adTemplate.hasEnterAdWebViewLandPageActivity) {
            return;
        }
        c13290g.mAdTemplate.hasEnterAdWebViewLandPageActivity = true;
        DownloadLandPageActivity.launch(context, adTemplate, true);
    }
}
