package com.taobao.android.weex_ability;

import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;

/* JADX INFO: loaded from: classes6.dex */
public class AliMUShareModule extends MUSModule {
    static final String NAME = "share";

    public AliMUShareModule(String str, MUSDKInstance mUSDKInstance) {
        super(str, mUSDKInstance);
    }

    @MUSMethod(uiThread = true)
    public void doShare(String str, MUSCallback mUSCallback) {
        IShareModuleAdapter shareAdapter;
        if (getInstance().isDestroyed() || (shareAdapter = WeexEngine.getInstance().getShareAdapter()) == null) {
            return;
        }
        shareAdapter.doShare(getInstance().getUIContext(), str, mUSCallback);
    }
}
