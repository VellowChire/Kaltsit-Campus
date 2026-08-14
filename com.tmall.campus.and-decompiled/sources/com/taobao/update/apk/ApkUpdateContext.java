package com.taobao.update.apk;

import com.taobao.update.framework.TaskContext;
import com.taobao.update.utils.UpdateUtils;

/* JADX INFO: loaded from: classes7.dex */
public class ApkUpdateContext extends TaskContext {
    public String apkPath;
    public boolean background;
    public boolean hasNotified;
    public boolean isDownloadError;
    public MainUpdateData mainUpdate;
    public NotifyPolicy notifyPolicy = NotifyPolicy.DEFAULT;
    public Boolean exceedUpdateTimes = Boolean.FALSE;
    public NotifySource updateAlertSource = NotifySource.UPDATE;

    public enum NotifyPolicy {
        DEFAULT,
        SCENCE
    }

    public enum NotifySource {
        UPDATE
    }

    public boolean isForceUpdate() {
        if (2 == this.mainUpdate.remindStrategy) {
            return true;
        }
        return 2 == UpdateUtils.getNetworkType() && 3 == this.mainUpdate.remindStrategy;
    }

    public boolean isSilentUpdate() {
        if (6 == this.mainUpdate.remindStrategy) {
            return true;
        }
        if (2 != UpdateUtils.getNetworkType()) {
            return false;
        }
        int i = this.mainUpdate.remindStrategy;
        return 4 == i || 5 == i;
    }

    public boolean isDefaultUpdate() {
        int i;
        if (2 == UpdateUtils.getNetworkType() || !(3 == (i = this.mainUpdate.remindStrategy) || 5 == i)) {
            return 2 == UpdateUtils.getNetworkType() && 8 == this.mainUpdate.remindStrategy;
        }
        return true;
    }

    public boolean skipUpdate() {
        if (7 == this.mainUpdate.remindStrategy) {
            return true;
        }
        if (2 == UpdateUtils.getNetworkType()) {
            return false;
        }
        int i = this.mainUpdate.remindStrategy;
        return 4 == i || 8 == i;
    }
}
