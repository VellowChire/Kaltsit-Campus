package com.meishu.sdk.platform.huawei;

import android.content.Context;
import com.huawei.hms.ads.HwAds;
import com.huawei.openalliance.ad.inter.HiAd;
import com.meishu.sdk.core.AbstractC15941b;

/* JADX INFO: loaded from: classes5.dex */
public class HWAdConfig extends AbstractC15941b {
    @Override // com.meishu.sdk.core.AbstractC15941b
    public void onInit(Context context, String str, String str2) {
        HwAds.init(context);
        HiAd.getInstance(context).enableUserInfo(true);
        HiAd.getInstance(context).initLog(true, 4);
    }
}
