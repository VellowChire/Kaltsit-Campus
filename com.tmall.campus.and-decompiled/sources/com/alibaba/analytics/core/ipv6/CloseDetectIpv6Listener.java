package com.alibaba.analytics.core.ipv6;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class CloseDetectIpv6Listener implements SystemConfigMgr.IKVChangeListener {
    public boolean mCloseDetect = false;

    public CloseDetectIpv6Listener() {
        parseConfig(SystemConfigMgr.getInstance().get("close_detect_ipv6"));
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        parseConfig(str2);
    }

    private void parseConfig(String str) {
        Logger.m1865d("CloseDetectIpv6Listener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("1".equalsIgnoreCase(str)) {
            this.mCloseDetect = true;
        } else {
            this.mCloseDetect = false;
        }
    }

    public boolean isCloseDetect() {
        return this.mCloseDetect;
    }
}
