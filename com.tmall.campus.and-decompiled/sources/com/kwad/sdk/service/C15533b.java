package com.kwad.sdk.service;

import androidx.annotation.NonNull;
import com.kwad.sdk.api.SdkConfig;

/* JADX INFO: renamed from: com.kwad.sdk.service.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15533b {
    private static SdkConfig mSdkConfig;

    public static void holderSdkConfig(SdkConfig sdkConfig) {
        mSdkConfig = sdkConfig;
    }

    @NonNull
    public static SdkConfig getSDKConfig() {
        return mSdkConfig;
    }

    public static String getAppId() {
        return mSdkConfig.appId;
    }

    public static String getAppName() {
        return mSdkConfig.appName;
    }
}
