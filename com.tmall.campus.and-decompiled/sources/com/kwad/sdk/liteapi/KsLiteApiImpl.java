package com.kwad.sdk.liteapi;

import android.content.Context;
import androidx.annotation.Keep;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.loader.DexLoadError;
import com.kwad.sdk.api.loader.InterfaceC14427q;
import com.kwad.sdk.api.p1082a.AbstractRunnableC14397b;
import com.kwad.sdk.api.p1082a.C14396a;
import com.kwad.sdk.liteapi.encrypt.LiteEncryptUtils;
import com.kwad.sdk.liteapi.report.LiteApiReporter;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class KsLiteApiImpl implements InterfaceC14427q {
    private static final String TAG = "KsLiteApiImpl";

    @Override // com.kwad.sdk.api.loader.InterfaceC14427q
    public void holdSdkConfig(SdkConfig sdkConfig) {
        if (sdkConfig != null) {
            InputParamHolder.holderSdkConfig(sdkConfig);
        }
    }

    @Override // com.kwad.sdk.api.loader.InterfaceC14427q
    public String getAESKey(Context context) {
        return LiteEncryptUtils.getKey(context, 0);
    }

    @Override // com.kwad.sdk.api.loader.InterfaceC14427q
    public void onInit(Context context) {
        LiteOAIDHelper.getAppOAID(context);
    }

    @Override // com.kwad.sdk.api.loader.InterfaceC14427q
    public void reportDexLoadError(final Context context, final DexLoadError dexLoadError) {
        LiteApiLogger.m70220d(TAG, "reportDexLoadError dexLoadError: " + dexLoadError);
        if (dexLoadError != null) {
            C14396a.m66372a(new AbstractRunnableC14397b() { // from class: com.kwad.sdk.liteapi.KsLiteApiImpl.1
                @Override // com.kwad.sdk.api.p1082a.AbstractRunnableC14397b
                public final void doTask() {
                    LiteApiLogger.m70220d(KsLiteApiImpl.TAG, "reportDexLoadError doTask: ");
                    LiteApiReporter.reportDexError(context, dexLoadError.getErrorMsg(), dexLoadError.getErrorCode());
                }
            });
        }
    }
}
