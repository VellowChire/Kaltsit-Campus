package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.utils.Logger;
import com.p1580ut.mini.extend.UTExtendSwitch;

/* JADX INFO: loaded from: classes2.dex */
public class XmoduleConfigListener implements SystemConfigMgr.IKVChangeListener {
    public static boolean enable = true;

    public XmoduleConfigListener() {
        parseConfig(SystemConfigMgr.getInstance().get("xmodule"));
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        parseConfig(str2);
    }

    private void parseConfig(String str) {
        Logger.m1865d("XmoduleConfigListener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("0".equalsIgnoreCase(str)) {
            enable = false;
        } else {
            enable = true;
        }
    }

    public static boolean isEnable() {
        return UTExtendSwitch.bXmodule && enable;
    }
}
