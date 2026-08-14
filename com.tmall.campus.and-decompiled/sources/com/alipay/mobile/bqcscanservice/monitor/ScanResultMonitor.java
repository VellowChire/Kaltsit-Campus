package com.alipay.mobile.bqcscanservice.monitor;

/* JADX INFO: loaded from: classes2.dex */
public class ScanResultMonitor {
    public boolean enabled;
    private volatile long scanBegin;
    public volatile long scanDuration;
    public volatile int scanFrameNum;
    public volatile float size;
    public volatile boolean succeed;

    public void startScan() {
        if (!this.enabled) {
            this.scanBegin = 0L;
            this.size = 0.0f;
            this.scanFrameNum = -1;
            this.succeed = false;
            return;
        }
        if (this.scanBegin == 0) {
            this.scanBegin = System.currentTimeMillis();
            this.scanFrameNum = 0;
        } else {
            this.scanFrameNum++;
        }
    }

    public void endScan(boolean z) {
        if (!this.enabled || this.scanBegin <= 0) {
            return;
        }
        this.succeed = z;
    }

    public void disableScan() {
        if (this.succeed) {
            this.scanFrameNum = -1;
            this.size = 0.0f;
            this.scanBegin = 0L;
            return;
        }
        this.scanDuration = System.currentTimeMillis() - this.scanBegin;
    }

    public void setCodeSize(float f) {
        if (f == 0.0f) {
            return;
        }
        this.size = f;
    }
}
