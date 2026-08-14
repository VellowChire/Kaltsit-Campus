package com.taobao.android.weex.config;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class WeexApmCustomData implements Serializable {
    private long wxCustomContainerStartTimeStamp;
    private long wxCustomStartTimeStamp;
    private String wxRumPageType;

    public long getWxCustomStartTimeStamp() {
        return this.wxCustomStartTimeStamp;
    }

    public void setWxCustomStartTimeStamp(long j) {
        this.wxCustomStartTimeStamp = j;
    }

    public long getWxCustomContainerStartTimeStamp() {
        return this.wxCustomContainerStartTimeStamp;
    }

    public void setWxCustomContainerStartTimeStamp(long j) {
        this.wxCustomContainerStartTimeStamp = j;
    }

    public String getWxRumPageType() {
        return this.wxRumPageType;
    }

    public void setWxRumPageType(String str) {
        this.wxRumPageType = str;
    }
}
