package com.alibaba.analytics.core.sync;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class SampleNetworkLogListener implements SystemConfigMgr.IKVChangeListener {
    public static SampleNetworkLogListener instance;
    public boolean mEnableSendLog = false;

    public static synchronized SampleNetworkLogListener getInstance() {
        try {
            if (instance == null) {
                instance = new SampleNetworkLogListener();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public SampleNetworkLogListener() {
        parseConfig(SystemConfigMgr.getInstance().get("ut_sample_nw"));
        SystemConfigMgr.getInstance().register("ut_sample_nw", this);
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        parseConfig(str2);
    }

    private void parseConfig(String str) {
        Logger.m1865d("SampleNetworkLogListener", "ut_sample_nw", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("1".equalsIgnoreCase(str)) {
            this.mEnableSendLog = true;
        } else {
            this.mEnableSendLog = false;
        }
    }

    public boolean isEnableSendLog() {
        return this.mEnableSendLog;
    }
}
