package com.kwad.components.p890ad.feed;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.p890ad.AbstractC13038c;
import com.kwad.components.p890ad.feed.p909a.C13107b;
import com.kwad.components.p890ad.p892b.InterfaceC13032d;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.p1151g.InterfaceC15341a;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13105a extends AbstractC13038c implements InterfaceC13032d {
    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return InterfaceC13032d.class;
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13032d
    public final void loadFeedAd(final KsScene ksScene, @NonNull final KsLoadManager.FeedAdListener feedAdListener) {
        m59044a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.ad.feed.a.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    C13111e.m59578a(ksScene, feedAdListener, !C13107b.m59532cm());
                    return;
                }
                KsLoadManager.FeedAdListener feedAdListener2 = feedAdListener;
                C15085e c15085e = C15085e.aTn;
                feedAdListener2.onError(c15085e.errorCode, c15085e.msg);
            }
        });
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13032d
    public final void loadConfigFeedAd(KsScene ksScene, @NonNull KsLoadManager.FeedAdListener feedAdListener) {
        C13111e.m59578a(ksScene, feedAdListener, true);
    }
}
