package com.baidu.mobads.sdk.api;

import com.baidu.mobads.sdk.internal.C5803n;

/* JADX INFO: loaded from: classes2.dex */
public class CpuChannelResponse {
    private C5803n mCpuChannelInfo;

    public CpuChannelResponse(C5803n c5803n) {
        this.mCpuChannelInfo = c5803n;
    }

    public int getChannelId() {
        C5803n c5803n = this.mCpuChannelInfo;
        if (c5803n != null) {
            return c5803n.m18595a();
        }
        return -1;
    }

    public String getChannelName() {
        C5803n c5803n = this.mCpuChannelInfo;
        if (c5803n != null) {
            return c5803n.m18596b();
        }
        return "";
    }
}
