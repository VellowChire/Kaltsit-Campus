package com.alibaba.motu.tbrest.request;

/* JADX INFO: loaded from: classes2.dex */
public class BizResponse {
    public String data;
    public int errCode = -1;

    /* JADX INFO: renamed from: rt */
    public long f4414rt = 0;

    public boolean isSuccess() {
        return this.errCode == 0;
    }
}
