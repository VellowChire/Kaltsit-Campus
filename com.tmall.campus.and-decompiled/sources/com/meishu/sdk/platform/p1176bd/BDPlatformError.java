package com.meishu.sdk.platform.p1176bd;

import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AdPlatformError;

/* JADX INFO: loaded from: classes5.dex */
public class BDPlatformError extends AdPlatformError {
    public BDPlatformError(String str, SdkAdInfo sdkAdInfo) {
        this.message = str;
        this.adInfo = sdkAdInfo;
        this.platform = "BAIDU";
    }
}
