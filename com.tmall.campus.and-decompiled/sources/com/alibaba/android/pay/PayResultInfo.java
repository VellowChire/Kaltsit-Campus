package com.alibaba.android.pay;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.alipay.sdk.p048m.p087u.C3784l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class PayResultInfo implements Serializable {
    private static final String SHARE_TYPE = "share_pp";
    private static final String SIGN_AGREEMENT_NO = "sign_agreement_no";
    private static final String SIGN_AGREEMENT_SWITCH = "sign_agreement_switch";
    public String alipayResult;
    public String alipaySignResp;
    public String channelErrorCode;
    public ExtendInfo extendInfo;
    public String from;
    public String memo;
    public String openTime;
    public PayRequest payRequest;
    public Result result;
    public String resultStatus;
    public String resultString;
    public SharePayData sharePayData;
    public String tipInfo;

    public static class ExtendInfo implements Serializable {
        public Long payerUserId;
        public String sharepayData;
    }

    public static class Result implements Serializable {
        public String biz_type;
    }

    public static class SharePayData implements Serializable {
        public String action;
        public String amount;
        public String desc;
        public String payurl;
    }

    public PayResultInfo(String str, String str2, PayRequest payRequest) {
        this.resultStatus = str;
        this.resultString = str2;
        this.payRequest = payRequest;
        if (payRequest != null) {
            this.tipInfo = payRequest.getTipInfo();
            this.channelErrorCode = payRequest.getChannelErrorCode();
        }
    }

    public PayResultInfo(String str, String str2, String str3, PayRequest payRequest) {
        this.resultStatus = str;
        this.memo = str2;
        this.resultString = str3;
        this.payRequest = payRequest;
        if (payRequest != null) {
            this.tipInfo = payRequest.getTipInfo();
            this.channelErrorCode = payRequest.getChannelErrorCode();
        }
        this.alipayResult = "{\"result\":\"" + str3 + "\",\"memo\":\"" + str2 + "\",\"ResultStatus\":\"" + str + "\"" + C3781i.f5608d;
    }

    public PayResultInfo(Intent intent) {
        Result result;
        try {
            this.resultStatus = intent.getStringExtra(C3784l.f5616a);
            this.memo = intent.getStringExtra(C3784l.f5617b);
            this.resultString = intent.getStringExtra("result");
            this.openTime = intent.getStringExtra("openTime");
            this.alipayResult = "{\"result\":\"" + this.resultString + "\",\"memo\":\"" + this.memo + "\",\"ResultStatus\":\"" + this.resultStatus + "\"" + C3781i.f5608d;
            if (!TextUtils.isEmpty(this.resultString)) {
                try {
                    this.result = (Result) JSON.parseObject(this.resultString, Result.class);
                } catch (Exception e) {
                    Log.w(PayResultInfo.class.getSimpleName(), "Result parse error!=" + e.getMessage());
                }
            }
            if (this.result == null && !TextUtils.isEmpty(this.resultString) && this.resultString.contains(SIGN_AGREEMENT_SWITCH)) {
                this.alipaySignResp = "";
                for (String str : this.resultString.split("&")) {
                    if (!TextUtils.isEmpty(str) && (str.contains(SIGN_AGREEMENT_SWITCH) || str.contains(SIGN_AGREEMENT_NO))) {
                        if (TextUtils.isEmpty(this.alipaySignResp)) {
                            this.alipaySignResp = str;
                        } else {
                            this.alipaySignResp += "&" + str;
                        }
                    }
                }
            }
            if (intent.getExtras() == null || (result = this.result) == null || !SHARE_TYPE.equals(result.biz_type)) {
                return;
            }
            String string = intent.getExtras().getString("extendInfo");
            if (!TextUtils.isEmpty(string)) {
                this.extendInfo = (ExtendInfo) JSON.parseObject(string, ExtendInfo.class);
            }
            ExtendInfo extendInfo = this.extendInfo;
            if (extendInfo == null || TextUtils.isEmpty(extendInfo.sharepayData)) {
                return;
            }
            this.sharePayData = (SharePayData) JSON.parseObject(this.extendInfo.sharepayData, SharePayData.class);
        } catch (Exception e2) {
            Log.w(PayResultInfo.class.getSimpleName(), "Result parse error!=" + e2.getMessage());
        }
    }

    public boolean isShareType() {
        return isShareMsmType() || isSharePayType();
    }

    public boolean isShareMsmType() {
        ExtendInfo extendInfo;
        Long l;
        SharePayData sharePayData;
        if (this.result == null || (extendInfo = this.extendInfo) == null || (l = extendInfo.payerUserId) == null || 0 == l.longValue() || (sharePayData = this.sharePayData) == null || TextUtils.isEmpty(sharePayData.payurl)) {
            return false;
        }
        return SHARE_TYPE.equals(this.result.biz_type);
    }

    public boolean isSharePayType() {
        SharePayData sharePayData;
        if (this.result == null || this.extendInfo == null || (sharePayData = this.sharePayData) == null || TextUtils.isEmpty(sharePayData.payurl)) {
            return false;
        }
        return SHARE_TYPE.equals(this.result.biz_type);
    }
}
