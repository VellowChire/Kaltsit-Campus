package com.alibaba.android.pay.alipay;

import android.app.Activity;
import android.text.TextUtils;
import com.alibaba.android.pay.PayCallback;
import com.alibaba.android.pay.PayRequest;
import com.alipay.android.app.pay.PayTask;

/* JADX INFO: loaded from: classes2.dex */
public class Alipay {
    public Activity activity;
    public String alipayExtendParams;
    public PayCallback payCallback;
    public PayRequest payRequest;

    public Alipay(Activity activity) {
        this.activity = activity;
    }

    public Alipay setPayCallback(PayCallback payCallback) {
        this.payCallback = payCallback;
        return this;
    }

    public Alipay setAlipayExtendParams(String str) {
        this.alipayExtendParams = str;
        return this;
    }

    public void pay(PayRequest payRequest) {
        this.payRequest = payRequest;
        doAliPay();
    }

    public final void doAliPay() {
        PayTask payTask = new PayTask(this.activity, new PayTask.OnPayListener() { // from class: com.alibaba.android.pay.alipay.Alipay.1
        });
        if (TextUtils.isEmpty(this.alipayExtendParams)) {
            payTask.pay(this.payRequest.getActionParams(), this.payRequest.getSuccessReturnUrl());
        } else {
            payTask.pay(this.payRequest.getActionParams(), this.alipayExtendParams, this.payRequest.getSuccessReturnUrl());
        }
    }
}
