package com.alibaba.android.pay.wxpay;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.pay.PayCallback;
import com.alibaba.android.pay.PayRequest;
import com.alibaba.android.pay.PayResultInfo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.tencent.p1478mm.opensdk.modelpay.PayReq;
import com.tencent.p1478mm.opensdk.openapi.IWXAPI;
import com.tencent.p1478mm.opensdk.openapi.WXAPIFactory;
import com.tencent.p1478mm.opensdk.utils.ILog;

/* JADX INFO: loaded from: classes2.dex */
public class WxPay {
    public static WxPay sInstance;
    public Activity activity;
    public IWXAPI api;
    public PayCallback payCallback;
    public PayRequest payRequest;

    public static WxPay newInstance(Activity activity, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new NullPointerException("请配置wxAppId");
        }
        WxPay wxPay = new WxPay(activity, str);
        sInstance = wxPay;
        return wxPay;
    }

    public static WxPay getInstance() {
        WxPay wxPay = sInstance;
        if (wxPay != null) {
            return wxPay;
        }
        throw new NullPointerException("请先进行初始化");
    }

    public WxPay(Activity activity, String str) {
        this.activity = activity;
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(activity, str, true);
        this.api = iwxapiCreateWXAPI;
        iwxapiCreateWXAPI.registerApp(str);
        this.api.setLogImpl(new ILog() { // from class: com.alibaba.android.pay.wxpay.WxPay.1
            @Override // com.tencent.p1478mm.opensdk.utils.ILog
            /* JADX INFO: renamed from: v */
            public void mo1884v(String str2, String str3) {
                Log.v("WxPay", "wxapi log: " + str2 + str3);
            }

            @Override // com.tencent.p1478mm.opensdk.utils.ILog
            /* JADX INFO: renamed from: d */
            public void mo1881d(String str2, String str3) {
                Log.d("WxPay", "wxapi log: " + str2 + str3);
            }

            @Override // com.tencent.p1478mm.opensdk.utils.ILog
            /* JADX INFO: renamed from: i */
            public void mo1883i(String str2, String str3) {
                Log.i("WxPay", "wxapi log: " + str2 + str3);
            }

            @Override // com.tencent.p1478mm.opensdk.utils.ILog
            /* JADX INFO: renamed from: w */
            public void mo1885w(String str2, String str3) {
                Log.w("WxPay", "wxapi log: " + str2 + str3);
            }

            @Override // com.tencent.p1478mm.opensdk.utils.ILog
            /* JADX INFO: renamed from: e */
            public void mo1882e(String str2, String str3) {
                Log.e("WxPay", "wxapi log: " + str2 + str3);
            }
        });
    }

    public WxPay setPayCallback(PayCallback payCallback) {
        this.payCallback = payCallback;
        return this;
    }

    public void pay(PayRequest payRequest) {
        this.payRequest = payRequest;
        wxPay();
    }

    public boolean isWXAppInstalled() {
        return this.api.isWXAppInstalled();
    }

    public boolean isWXPaySupported() {
        return this.api.getWXAppSupportAPI() >= 570425345;
    }

    public final void wxPay() {
        if (!isWXAppInstalled()) {
            handleFailureMsg(this.payCallback, "wxpay_app_not_install", "未安装微信");
            return;
        }
        if (!isWXPaySupported()) {
            handleFailureMsg(this.payCallback, "wxpay_not_support", "您的微信版本不支持支付，请安装最新版");
            return;
        }
        String actionParams = this.payRequest.getActionParams();
        PayReq payReq = new PayReq();
        try {
            JSONObject object = JSON.parseObject(actionParams);
            payReq.packageValue = object.getString("package");
            payReq.appId = object.getString("appid");
            payReq.sign = object.getString("sign");
            payReq.signType = object.getString("signType");
            payReq.partnerId = object.getString("partnerid");
            payReq.prepayId = object.getString("prepayid");
            payReq.nonceStr = object.getString("nonceStr");
            payReq.timeStamp = object.getString("timeStamp");
            if (this.api.sendReq(payReq)) {
                return;
            }
            handleFailureMsg(this.payCallback, "wxpay_params_error", "支付参数错误");
            this.payCallback = null;
        } catch (Exception unused) {
            handleFailureMsg(this.payCallback, "wxpay_params_error", "支付参数错误");
            this.payCallback = null;
        }
    }

    public void handleFailureMsg(PayCallback payCallback, String str, String str2) {
        if (payCallback != null) {
            payCallback.onPayFailure(this.payRequest.getFailReturnUrl(), new PayResultInfo(str, str2, this.payRequest));
            this.activity.finish();
        }
    }
}
