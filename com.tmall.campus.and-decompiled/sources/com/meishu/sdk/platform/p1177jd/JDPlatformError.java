package com.meishu.sdk.platform.p1177jd;

import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AdPlatformError;

/* JADX INFO: loaded from: classes5.dex */
public class JDPlatformError extends AdPlatformError {
    public JDPlatformError(String str, Integer num, SdkAdInfo sdkAdInfo) {
        this.platform = "JD";
        this.message = str;
        this.code = num;
        this.adInfo = sdkAdInfo;
    }
}
