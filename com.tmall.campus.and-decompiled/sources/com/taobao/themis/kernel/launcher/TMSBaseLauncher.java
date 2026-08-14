package com.taobao.themis.kernel.launcher;

import com.taobao.themis.kernel.DataStore;
import com.taobao.themis.kernel.TMSInstance;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TMSBaseLauncher extends DataStore implements ITMSLauncher {
    public ITMSLaunchListener listener;
    public TMSInstance mInstance;

    public void destroy() {
    }

    public TMSBaseLauncher(TMSInstance tMSInstance) {
        this.mInstance = tMSInstance;
    }

    public ITMSLaunchListener getListener() {
        return this.listener;
    }

    @Override // com.taobao.themis.kernel.launcher.ITMSLauncher
    public void start(ITMSLaunchListener iTMSLaunchListener) {
        this.listener = iTMSLaunchListener;
    }
}
