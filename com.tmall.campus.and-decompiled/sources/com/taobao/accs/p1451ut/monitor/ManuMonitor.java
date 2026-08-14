package com.taobao.accs.p1451ut.monitor;

import anet.channel.statist.Dimension;
import anet.channel.statist.Monitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;

/* JADX INFO: loaded from: classes6.dex */
@Monitor(module = "accs", monitorPoint = "manufacturer")
public class ManuMonitor extends BaseMonitor {
    private static final String TAG = "ManuMonitor";

    @Dimension
    public boolean abort;

    @Dimension
    public boolean result;

    @Dimension
    public String sdk;

    @Dimension
    public boolean isTokenEmpty = true;

    @Dimension
    public boolean isDeviceSupport = true;

    public ManuMonitor() {
    }

    public ManuMonitor(String str, boolean z) {
        this.sdk = str;
        this.abort = z;
    }

    @Override // com.taobao.accs.utl.BaseMonitor, anet.channel.statist.StatObject
    public boolean beforeCommit() {
        ALog.m78456e(TAG, "manufacturer_monitor", "sdk", this.sdk, "isTokenEmpty", Boolean.valueOf(this.isTokenEmpty), "abort", Boolean.valueOf(this.abort), "result", Boolean.valueOf(this.result));
        return super.beforeCommit();
    }
}
