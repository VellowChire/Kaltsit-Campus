package com.alibaba.android.pay.unionpay;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.pay.PayCallback;
import com.alibaba.android.pay.PayRequest;
import com.alibaba.android.pay.PayResultInfo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.unionpay.UPPayAssistEx;

/* JADX INFO: loaded from: classes2.dex */
public class UnionPay {
    public static String MODE_RELEASE = "00";
    public static String MODE_TEST = "01";
    public Activity activity;
    public PayCallback payCallback;
    public PayRequest payRequest;
    public String unionPayMerId;
    public String unionPayMode;

    public UnionPay(Activity activity) {
        this.activity = activity;
    }

    public UnionPay setUnionPayMode(String str) {
        this.unionPayMode = str;
        return this;
    }

    public UnionPay setPayCallback(PayCallback payCallback) {
        this.payCallback = payCallback;
        return this;
    }

    public UnionPay setUnionPayMerId(String str) {
        this.unionPayMerId = str;
        return this;
    }

    public void pay(PayRequest payRequest) {
        this.payRequest = payRequest;
        doUnionPay();
    }

    public final void doUnionPay() {
        if (TextUtils.isEmpty(this.unionPayMode) || !TextUtils.equals(MODE_RELEASE, this.unionPayMode) || !TextUtils.equals(MODE_TEST, this.unionPayMode)) {
            this.unionPayMode = MODE_RELEASE;
        }
        if (!checkWalletInstalled(this.activity, this.unionPayMode, this.unionPayMerId)) {
            this.payCallback.onPayAbort(this.payRequest.getUnknownReturnUrl(), new PayResultInfo("noInstall", "云闪付sdk未安装", this.payRequest));
            return;
        }
        JSONObject object = JSON.parseObject(this.payRequest.getActionParams());
        String string = (object == null || !object.containsKey("tn")) ? null : object.getString("tn");
        if (TextUtils.isEmpty(string)) {
            Log.d("UnionPay", "doUnionPay: 解析出来的orderInfo 为空");
        } else {
            UPPayAssistEx.startPay(this.activity, null, null, string, this.unionPayMode);
        }
    }

    public static boolean checkWalletInstalled(Context context, String str, String str2) {
        return UPPayAssistEx.checkWalletInstalled(context, str, str2);
    }
}
