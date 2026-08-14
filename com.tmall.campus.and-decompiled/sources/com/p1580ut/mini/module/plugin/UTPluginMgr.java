package com.p1580ut.mini.module.plugin;

import android.text.TextUtils;
import com.alibaba.analytics.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class UTPluginMgr {
    private static final String TAG = "UTPluginMgr";
    private static UTPluginMgr mInstance;
    private UTPluginConfigMgr mUTPluginConfigMgr = new UTPluginConfigMgr();

    private UTPluginMgr() {
    }

    public static UTPluginMgr getInstance() {
        if (mInstance == null) {
            synchronized (UTPluginMgr.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTPluginMgr();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    @Deprecated
    public UTPluginConfigMgr getUTPluginConfigMgr() {
        return this.mUTPluginConfigMgr;
    }

    @Deprecated
    public synchronized void registerPlugin(UTPlugin uTPlugin) {
        this.mUTPluginConfigMgr.registerPlugin(uTPlugin);
    }

    public synchronized void registerPlugin(UTPlugin uTPlugin, boolean z, List<String> list, List<String> list2) {
        if (uTPlugin == null) {
            Logger.m1868e(TAG, "registerPlugin listener is null");
        } else if (TextUtils.isEmpty(uTPlugin.getPluginName())) {
            Logger.m1868e(TAG, "registerPlugin listenerName is null");
        } else {
            uTPlugin.setUTPluginParam(false, z, list, list2);
            registerPlugin(uTPlugin);
        }
    }

    public synchronized void unregisterPlugin(UTPlugin uTPlugin) {
        this.mUTPluginConfigMgr.unregisterPlugin(uTPlugin);
    }
}
