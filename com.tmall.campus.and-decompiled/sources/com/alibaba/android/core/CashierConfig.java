package com.alibaba.android.core;

import android.content.Context;
import com.alibaba.android.pay.PayCallback;
import com.alibaba.android.pay.PayInterceptor;
import com.alibaba.android.status.StatusManager;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class CashierConfig {
    public String alipayExtendParams;
    public String mockInfo;
    public PayCallback payCallback;
    public PayInterceptor payInterceptor;
    public HashMap<String, String> reqParams;
    public StatusManager statusManager;
    public String theme;
    public String unionPayMerId;
    public String unionPayMode;
    public String wxAppId;
    public boolean commitArmsToRemote = false;
    public String bizCode = "local";

    public void initReqParams(Context context) {
        throw null;
    }

    public CashierConfig setPayInterceptor(PayInterceptor payInterceptor) {
        this.payInterceptor = payInterceptor;
        return this;
    }

    public CashierConfig setPayCallback(PayCallback payCallback) {
        this.payCallback = payCallback;
        return this;
    }

    public CashierConfig setReqParams(HashMap<String, String> map) {
        this.reqParams = map;
        return this;
    }
}
