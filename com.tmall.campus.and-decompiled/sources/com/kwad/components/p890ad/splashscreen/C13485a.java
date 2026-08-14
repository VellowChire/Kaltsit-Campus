package com.kwad.components.p890ad.splashscreen;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.p890ad.AbstractC13038c;
import com.kwad.components.p890ad.p892b.InterfaceC13037i;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13485a extends AbstractC13038c implements InterfaceC13037i {
    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class<InterfaceC13037i> getComponentsType() {
        return InterfaceC13037i.class;
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13037i
    public final void loadSplashScreenAd(@NonNull final KsScene ksScene, @NonNull final KsLoadManager.SplashScreenAdListener splashScreenAdListener) {
        m59044a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.ad.splashscreen.a.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    C13487b.loadSplashScreenAd(ksScene, splashScreenAdListener);
                    return;
                }
                KsLoadManager.SplashScreenAdListener splashScreenAdListener2 = splashScreenAdListener;
                C15085e c15085e = C15085e.aTn;
                splashScreenAdListener2.onError(c15085e.errorCode, c15085e.msg);
            }
        });
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13037i
    /* JADX INFO: renamed from: W */
    public final List<String> mo59043W() {
        return SplashPreloadManager.m62243lZ().m62247W();
    }
}
