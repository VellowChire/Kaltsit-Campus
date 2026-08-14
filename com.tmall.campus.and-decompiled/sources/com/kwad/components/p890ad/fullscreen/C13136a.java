package com.kwad.components.p890ad.fullscreen;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.p890ad.AbstractC13038c;
import com.kwad.components.p890ad.p892b.InterfaceC13033e;
import com.kwad.components.p890ad.p892b.InterfaceC13036h;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.InterfaceC14511b;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.p1151g.InterfaceC15341a;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13136a extends AbstractC13038c implements InterfaceC13033e {
    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return InterfaceC13033e.class;
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13033e
    public final void loadFullScreenVideoAd(final KsScene ksScene, @NonNull final KsLoadManager.FullScreenVideoAdListener fullScreenVideoAdListener) {
        m59044a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.ad.fullscreen.a.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    KsScene ksScene2 = ksScene;
                    C13158f.m60070a(ksScene2, new C13157e(ksScene2.getPosId(), fullScreenVideoAdListener));
                } else {
                    KsLoadManager.FullScreenVideoAdListener fullScreenVideoAdListener2 = fullScreenVideoAdListener;
                    C15085e c15085e = C15085e.aTn;
                    fullScreenVideoAdListener2.onError(c15085e.errorCode, c15085e.msg);
                }
            }
        });
    }

    @Override // com.kwad.sdk.components.AbstractC14514e, com.kwad.sdk.components.InterfaceC14511b
    public final int priority() {
        InterfaceC14511b interfaceC14511bM67002f = C14513d.m67002f(InterfaceC13036h.class);
        if (interfaceC14511bM67002f != null) {
            return interfaceC14511bM67002f.priority() + 1;
        }
        return 1;
    }
}
