package com.kwad.components.p890ad.interstitial;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.p890ad.AbstractC13038c;
import com.kwad.components.p890ad.p892b.InterfaceC13034f;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.p1151g.InterfaceC15341a;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13170a extends AbstractC13038c implements InterfaceC13034f {
    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return InterfaceC13034f.class;
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13034f
    public final void loadInterstitialAd(@NonNull final KsScene ksScene, @NonNull final KsLoadManager.InterstitialAdListener interstitialAdListener) {
        m59044a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.ad.interstitial.a.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    C13192f.loadInterstitialAd(ksScene, interstitialAdListener);
                    return;
                }
                KsLoadManager.InterstitialAdListener interstitialAdListener2 = interstitialAdListener;
                C15085e c15085e = C15085e.aTn;
                interstitialAdListener2.onError(c15085e.errorCode, c15085e.msg);
            }
        });
    }
}
