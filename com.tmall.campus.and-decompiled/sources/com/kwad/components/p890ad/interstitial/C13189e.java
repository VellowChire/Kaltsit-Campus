package com.kwad.components.p890ad.interstitial;

import androidx.annotation.NonNull;
import com.kwad.components.p890ad.interstitial.p925e.C13190a;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13189e {
    /* JADX INFO: renamed from: f */
    public static KsInterstitialAd m60237f(@NonNull AdResultData adResultData) {
        int iM69186fg = C15136e.m69186fg(C15134c.m69145r(adResultData));
        if (iM69186fg == 1) {
            return new C13190a(true, adResultData);
        }
        if (iM69186fg == 2) {
            return new C13190a(false, adResultData);
        }
        return new C13180b(adResultData);
    }
}
