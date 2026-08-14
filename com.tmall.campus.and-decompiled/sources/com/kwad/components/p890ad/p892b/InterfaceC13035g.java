package com.kwad.components.p890ad.p892b;

import androidx.annotation.NonNull;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.components.InterfaceC14511b;

/* JADX INFO: renamed from: com.kwad.components.ad.b.g */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC13035g extends InterfaceC14511b {
    void loadNativeAd(KsScene ksScene, @NonNull KsLoadManager.NativeAdListener nativeAdListener);

    void loadNativeAd(String str, @NonNull KsLoadManager.NativeAdListener nativeAdListener);
}
