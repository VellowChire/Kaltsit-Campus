package com.meishu.sdk.platform.oppo;

import android.content.Context;
import com.heytap.msp.mobad.api.InitParams;
import com.heytap.msp.mobad.api.MobAdManager;
import com.meishu.sdk.core.AbstractC15941b;
import com.meishu.sdk.core.AdSdk;

/* JADX INFO: loaded from: classes5.dex */
public class OPPOAdConfig extends AbstractC15941b {
    @Override // com.meishu.sdk.core.AbstractC15941b
    public void onInit(Context context, String str, String str2) {
        super.onInit(context, str, str2);
        MobAdManager.getInstance().init(context, str, new InitParams.Builder().setDebug(AdSdk.adConfig().enableDebug()).build());
    }
}
