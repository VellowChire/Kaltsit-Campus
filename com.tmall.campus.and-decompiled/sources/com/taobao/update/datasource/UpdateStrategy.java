package com.taobao.update.datasource;

import android.text.TextUtils;
import com.byazt.p549nr.BaseConstants;
import com.taobao.update.datasource.local.UpdateInfo;
import com.taobao.update.utils.UpdateUtils;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateStrategy {
    public boolean receiving;

    public void startUpdate() {
        this.receiving = true;
    }

    public void finishUpdate() {
        this.receiving = false;
    }

    public boolean isUpdating() {
        return this.receiving;
    }

    public boolean isLocalDataValid(UpdateInfo updateInfo) {
        String config = UpdateDataSource.sUpdateAdapter.getConfig(UpdateConstant.UPDATE_CONFIG_GROUP, UpdateConstant.UPDATE_CACHE_HOUR, "3");
        long jIntValue = (TextUtils.isEmpty(config) || !TextUtils.isDigitsOnly(config)) ? 0L : Integer.valueOf(config).intValue() * BaseConstants.Time.HOUR;
        return 0 != jIntValue && updateInfo != null && updateInfo.lastUpdateTime > 0 && UpdateUtils.getVersionName().equals(updateInfo.appVersion) && updateInfo.updateList.size() != 0 && System.currentTimeMillis() - updateInfo.lastUpdateTime < jIntValue;
    }
}
