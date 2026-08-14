package com.kwad.auth.login;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.kwad.sdk.api.loader.Loader;
import com.kwad.sdk.api.proxy.BaseProxyActivity;
import com.kwad.sdk.api.proxy.IActivityProxy;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class KwadRouteHandlerActivity extends BaseProxyActivity {
    public static final /* synthetic */ int $r8$clinit = 0;

    @Override // com.kwad.sdk.api.proxy.BaseProxyActivity
    @NonNull
    public IActivityProxy getDelegate(Context context) {
        return (IActivityProxy) Loader.get().newComponentProxy(context, KwadRouteHandlerActivity.class, this);
    }
}
