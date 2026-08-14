package com.taobao.update.apk.processor;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.taobao.update.apk.ApkUpdateContext;
import com.taobao.update.framework.Processor;
import com.taobao.update.utils.UpdateUtils;

/* JADX INFO: loaded from: classes7.dex */
public class KillAppProcessor implements Processor<ApkUpdateContext> {
    @Override // com.taobao.update.framework.Processor
    public void execute(final ApkUpdateContext apkUpdateContext) {
        if (apkUpdateContext.isForceUpdate()) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.taobao.update.apk.processor.KillAppProcessor.1
                @Override // java.lang.Runnable
                public void run() {
                    UpdateUtils.killChildProcesses(apkUpdateContext.context);
                    int iMyPid = Process.myPid();
                    Log.d("Updater", "atlas killprocess:" + iMyPid);
                    Process.killProcess(iMyPid);
                }
            }, 1000L);
        }
    }
}
