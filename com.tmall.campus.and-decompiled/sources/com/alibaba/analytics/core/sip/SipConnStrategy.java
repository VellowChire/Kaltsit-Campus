package com.alibaba.analytics.core.sip;

/* JADX INFO: loaded from: classes2.dex */
public class SipConnStrategy {
    public int failCount = 0;

    /* JADX INFO: renamed from: ip */
    public String f4330ip;
    public int port;

    public SipConnStrategy(String str, int i) {
        this.f4330ip = str;
        this.port = i;
    }

    public String getIp() {
        return this.f4330ip;
    }

    public int getFailCount() {
        return this.failCount;
    }

    public void setFailCount(int i) {
        this.failCount = i;
    }

    public void countFail() {
        this.failCount++;
    }
}
