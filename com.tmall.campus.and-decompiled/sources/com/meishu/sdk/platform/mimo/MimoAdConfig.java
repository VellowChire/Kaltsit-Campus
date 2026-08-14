package com.meishu.sdk.platform.mimo;

import android.content.Context;
import com.meishu.sdk.core.AbstractC15941b;
import com.meishu.sdk.core.AdSdk;
import com.miui.zeus.mimo.sdk.MimoSdk;

/* JADX INFO: loaded from: classes5.dex */
public class MimoAdConfig extends AbstractC15941b {
    @Override // com.meishu.sdk.core.AbstractC15941b
    public void onInit(Context context, String str, String str2) {
        MimoSdk.init(context.getApplicationContext(), new MimoSdk.InitCallback() { // from class: com.meishu.sdk.platform.mimo.MimoAdConfig.1
            public void fail(int i, String str3) {
            }

            public void success() {
            }
        });
        MimoSdk.setDebugOn(AdSdk.adConfig().enableDebug());
    }
}
