package com.meishu.sdk.platform.gdt;

import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.p1274qq.p1275e.comm.util.AdError;

/* JADX INFO: loaded from: classes5.dex */
public class GDTPlatformError extends AdPlatformError {
    public GDTPlatformError(AdError adError, SdkAdInfo sdkAdInfo) {
        this.platform = "GDT";
        this.message = adError.getErrorMsg();
        this.code = Integer.valueOf(adError.getErrorCode());
        this.adInfo = sdkAdInfo;
    }
}
