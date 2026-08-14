package com.alibaba.android.ultron.trade.data.request;

/* JADX INFO: loaded from: classes2.dex */
public class ApiSetting {
    public Request mAdjustOrder;
    public Request mBuildOrder;
    public Request mCreateOrder;

    public static ApiSetting newInstance() {
        return new ApiSetting();
    }

    public ApiSetting setBuildOrder(Request request) {
        this.mBuildOrder = request;
        return this;
    }

    public ApiSetting setAdjustOrder(Request request) {
        this.mAdjustOrder = request;
        return this;
    }

    public ApiSetting setCreateOrder(Request request) {
        this.mCreateOrder = request;
        return this;
    }

    public Request getBuildOrder() {
        return this.mBuildOrder;
    }

    public Request getAdjustOrder() {
        return this.mAdjustOrder;
    }

    public Request getCreateOrder() {
        return this.mCreateOrder;
    }
}
