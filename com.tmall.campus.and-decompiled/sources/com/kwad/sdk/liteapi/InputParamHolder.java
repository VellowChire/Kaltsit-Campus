package com.kwad.sdk.liteapi;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.kwad.sdk.api.SdkConfig;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class InputParamHolder {
    private static SdkConfig mSdkConfig;

    public static void holderSdkConfig(SdkConfig sdkConfig) {
        mSdkConfig = sdkConfig;
    }

    @NonNull
    public static SdkConfig getSDKConfig() {
        return mSdkConfig;
    }

    public static String getAppId() {
        SdkConfig sdkConfig = mSdkConfig;
        if (sdkConfig == null) {
            return "";
        }
        return sdkConfig.appId;
    }

    public static String getAppName() {
        SdkConfig sdkConfig = mSdkConfig;
        if (sdkConfig == null) {
            return "";
        }
        return sdkConfig.appName;
    }
}
