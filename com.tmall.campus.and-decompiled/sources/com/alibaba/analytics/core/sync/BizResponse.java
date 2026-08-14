package com.alibaba.analytics.core.sync;

/* JADX INFO: loaded from: classes2.dex */
public class BizResponse {
    public String data;
    public int errCode = -1;

    /* JADX INFO: renamed from: ct */
    public long f4331ct = 0;

    /* JADX INFO: renamed from: rt */
    public long f4333rt = 0;

    /* JADX INFO: renamed from: rs */
    public long f4332rs = 0;
    public boolean firstRequest = false;

    public boolean isSuccess() {
        return this.errCode == 0;
    }
}
