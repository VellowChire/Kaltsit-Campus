package com.kwad.components.p890ad.nativead;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.p890ad.p892b.InterfaceC13035g;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.components.AbstractC14514e;
import com.kwad.sdk.core.network.C15085e;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13222a extends AbstractC14514e implements InterfaceC13035g {
    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return InterfaceC13035g.class;
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13035g
    public final void loadNativeAd(KsScene ksScene, @NonNull KsLoadManager.NativeAdListener nativeAdListener) {
        if (!C15472o.m70427Gs().m70449GV()) {
            C15085e c15085e = C15085e.aTn;
            nativeAdListener.onError(c15085e.errorCode, c15085e.msg);
        } else {
            C13237c.loadNativeAd(ksScene, nativeAdListener);
        }
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13035g
    public final void loadNativeAd(String str, @NonNull KsLoadManager.NativeAdListener nativeAdListener) {
        C13237c.loadNativeAd(str, nativeAdListener);
    }
}
