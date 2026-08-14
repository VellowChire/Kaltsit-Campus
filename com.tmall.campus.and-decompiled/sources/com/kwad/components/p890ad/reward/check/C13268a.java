package com.kwad.components.p890ad.reward.check;

import androidx.annotation.NonNull;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.check.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13268a {
    /* JADX INFO: renamed from: d */
    public static void m60970d(@NonNull AdTemplate adTemplate, int i) {
        C14471c.m66804f(new RewardCheckMonitorInfo().setRequestStatus(1).setCheckType(i).setEnviType(0).setCreativeId(C15132a.m68774L(C15136e.m69168eO(adTemplate))).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m60969a(@NonNull AdTemplate adTemplate, int i, long j, int i2, String str) {
        C14471c.m66804f(new RewardCheckMonitorInfo().setRequestStatus(2).setCheckType(i).setEnviType(0).setDataLoadInterval(j).setCode(i2).setErrorMsg(str).setCreativeId(C15132a.m68774L(C15136e.m69168eO(adTemplate))).setAdTemplate(adTemplate));
    }
}
