package com.kwad.sdk.api.loader;

import android.content.Context;
import com.kwad.sdk.api.SdkConfig;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.q */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14427q {
    String getAESKey(Context context);

    void holdSdkConfig(SdkConfig sdkConfig);

    void onInit(Context context);

    void reportDexLoadError(Context context, DexLoadError dexLoadError);
}
