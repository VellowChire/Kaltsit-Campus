package com.taobao.android.weex_framework.p1469ui;

import android.view.View;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
public class MUSViewManager {
    private static MUSViewManager mInstance;
    private IMUSViewCreator imusViewCreator;

    private MUSViewManager() {
    }

    public static MUSViewManager getInstance() {
        if (mInstance == null) {
            synchronized (MUSViewManager.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new MUSViewManager();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public void registerMUSViewCreator(IMUSViewCreator iMUSViewCreator) {
        this.imusViewCreator = iMUSViewCreator;
    }

    public View createMUSView(MUSDKInstance mUSDKInstance) {
        if (mUSDKInstance == null) {
            MUSLog.m78524e("instance is null when create musview!");
            return null;
        }
        IMUSViewCreator iMUSViewCreator = this.imusViewCreator;
        if (iMUSViewCreator != null) {
            return iMUSViewCreator.createMUSView(mUSDKInstance);
        }
        MUSLog.m78524e("MUSView has not register!");
        return null;
    }
}
