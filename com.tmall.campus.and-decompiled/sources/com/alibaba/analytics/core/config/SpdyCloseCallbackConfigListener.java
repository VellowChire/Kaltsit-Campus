package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class SpdyCloseCallbackConfigListener implements SystemConfigMgr.IKVChangeListener {
    public static boolean disable = false;

    public SpdyCloseCallbackConfigListener() {
        parseConfig(SystemConfigMgr.getInstance().get("spdy_close_callback"));
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        parseConfig(str2);
    }

    private void parseConfig(String str) {
        Logger.m1865d("SpdyCloseCallbackConfigListener", "parseConfig value", str);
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
