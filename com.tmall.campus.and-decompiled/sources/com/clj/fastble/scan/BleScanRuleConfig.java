package com.clj.fastble.scan;

import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BleScanRuleConfig {
    public UUID[] mServiceUuids = null;
    public String[] mDeviceNames = null;
    public String mDeviceMac = null;
    public boolean mAutoConnect = false;
    public boolean mFuzzy = false;
    public long mScanTimeOut = 10000;

    public boolean isAutoConnect() {
        return this.mAutoConnect;
    }
}
