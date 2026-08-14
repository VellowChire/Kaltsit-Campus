package com.taobao.monitor.impl.processor.launcher;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.processor.UpdateStartupLifecycle;
import com.taobao.monitor.network.UploadStorage;

/* JADX INFO: loaded from: classes6.dex */
public class LauncherProcessorFactory {
    public LauncherProcessor createProcessor(long j) {
        upload();
        tryClearLastLaunchSession();
        if (DynamicConstants.needLauncher) {
            return new LauncherProcessor(j);
        }
        return null;
    }

    public LauncherProcessor createLinkManagerProcessor(String str, long j) {
        upload();
        tryClearLastLaunchSession();
        if (TextUtils.isEmpty(str)) {
            if (DynamicConstants.needLauncher) {
                return new LinkManagerProcessor(j);
            }
            return null;
        }
        if (DynamicConstants.needLauncher) {
            return new LinkManagerProcessor(str, j);
        }
        return null;
    }

    public final void tryClearLastLaunchSession() {
        if (DynamicConstants.needLauncher) {
            return;
        }
        SharedPreferences.Editor editorEdit = Global.instance().getSp().edit();
        editorEdit.putString("last_launch_session", "");
        editorEdit.apply();
    }

    public final void upload() {
        boolean z = GlobalStats.lastLaunchStatus != 1;
        GlobalStats.lastLaunchStatus = 1;
        if (DynamicConstants.needNextLaunchUpload) {
            UploadStorage.getInstance().setUploadLifecycle(new UpdateStartupLifecycle(z));
            UploadStorage.getInstance().upload(true);
        }
    }
}
