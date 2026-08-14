package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class DisableUtDebugConfigListener implements SystemConfigMgr.IKVChangeListener {
    public static boolean disable = false;

    public DisableUtDebugConfigListener() {
        parseConfig(SystemConfigMgr.getInstance().get("disable_ut_debug"));
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        parseConfig(str2);
    }

    private void parseConfig(String str) {
        Logger.m1865d("DisableUtDebugConfigListener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("1".equalsIgnoreCase(str)) {
            disable = true;
        } else {
            disable = false;
        }
    }

    public static boolean isDisable() {
        return disable;
    }
}
