package com.taobao.update.apk.processor;

import android.text.TextUtils;
import com.taobao.update.apk.ApkUpdateContext;
import com.taobao.update.framework.Processor;
import com.taobao.update.framework.UpdateRuntime;
import com.taobao.update.main.R$string;
import com.taobao.update.utils.UpdateUtils;

/* JADX INFO: loaded from: classes7.dex */
public class EnvCheckProcessor implements Processor<ApkUpdateContext> {
    public static int UpdateDataDiskFreeSize = 100;

    @Override // com.taobao.update.framework.Processor
    public void execute(ApkUpdateContext apkUpdateContext) {
        if (TextUtils.isEmpty(apkUpdateContext.apkPath)) {
            if (UpdateUtils.getNetworkType() == 0) {
                apkUpdateContext.success = false;
                apkUpdateContext.errorCode = -22;
                apkUpdateContext.errorMsg = UpdateUtils.getAppNameString(R$string.notice_update_err_nonetwork, UpdateRuntime.sAppName);
            } else {
                if (apkUpdateContext.skipUpdate()) {
                    apkUpdateContext.success = false;
                    apkUpdateContext.errorCode = -23;
                    apkUpdateContext.errorMsg = "不满足网络条件";
                    return;
                }
                String storePath = UpdateUtils.getStorePath(apkUpdateContext.context);
                long j = apkUpdateContext.mainUpdate.size;
                if (j == 0) {
                    j = UpdateDataDiskFreeSize * 1048576;
                }
                if (UpdateUtils.hasEnoughSpace(storePath, j)) {
                    return;
                }
                apkUpdateContext.success = false;
                apkUpdateContext.errorCode = -21;
                apkUpdateContext.errorMsg = UpdateUtils.getAppNameString(R$string.update_no_sdcard_space, UpdateRuntime.sAppName);
            }
        }
    }
}
