package com.alibaba.analytics.core.config;

import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.SystemConfigMgr;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class DebugPluginSwitch implements SystemConfigMgr.IKVChangeListener {
    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        if ("sw_plugin".equalsIgnoreCase(str)) {
            try {
                if (Boolean.parseBoolean(str2)) {
                    Variables.getInstance().turnOffDebugPlugin();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
