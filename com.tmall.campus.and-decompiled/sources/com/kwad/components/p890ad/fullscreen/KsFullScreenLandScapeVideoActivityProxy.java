package com.kwad.components.p890ad.fullscreen;

import androidx.annotation.Keep;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.KsFullScreenLandScapeVideoActivity;
import com.kwad.sdk.service.C15534c;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(KsFullScreenLandScapeVideoActivity.class)
@Keep
public class KsFullScreenLandScapeVideoActivityProxy extends KsFullScreenVideoActivityProxy {
    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        C15534c.putComponentProxy(KsFullScreenLandScapeVideoActivity.class, KsFullScreenLandScapeVideoActivityProxy.class);
    }
}
