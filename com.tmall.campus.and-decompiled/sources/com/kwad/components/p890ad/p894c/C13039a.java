package com.kwad.components.p890ad.p894c;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.p890ad.AbstractC13038c;
import com.kwad.components.p890ad.p892b.InterfaceC13026a;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.p1151g.InterfaceC15341a;

/* JADX INFO: renamed from: com.kwad.components.ad.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13039a extends AbstractC13038c implements InterfaceC13026a {
    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return InterfaceC13026a.class;
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13026a
    public final void loadBannerAd(final KsScene ksScene, @NonNull final KsLoadManager.BannerAdListener bannerAdListener) {
        m59044a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.ad.c.a.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    C13057g.loadBannerAd(ksScene, bannerAdListener);
                    return;
                }
                KsLoadManager.BannerAdListener bannerAdListener2 = bannerAdListener;
                C15085e c15085e = C15085e.aTn;
                bannerAdListener2.onError(c15085e.errorCode, c15085e.msg);
            }
        });
    }
}
