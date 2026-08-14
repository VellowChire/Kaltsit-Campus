package com.taobao.slide.request;

import android.content.Context;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.taobao.slide.util.SLog;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CdnRequest<T> extends BaseRequest<T> {
    public CdnRequest(Context context, String str, String str2) {
        super(context, str, str2);
    }

    @Override // com.taobao.slide.request.BaseRequest
    public String get() throws Throwable {
        IConnection hurlConnection;
        if (BaseRequest.existNetworkSdk) {
            hurlConnection = new TBConnection(this.context);
        } else {
            hurlConnection = new HurlConnection();
        }
        try {
            SLog.m78585i("BaseRequest", "CdnRequest", MonitorItemConstants.KEY_URL, this.url);
            hurlConnection.openConnection(this.url);
            if (BaseRequest.existNetworkSdk) {
                hurlConnection.addHeader(HttpHeaderConstant.F_REFER, "slide");
            }
            hurlConnection.setMethod("GET");
            hurlConnection.connect();
            int responseCode = hurlConnection.getResponseCode();
            if (responseCode == 200) {
                return hurlConnection.getResponse();
            }
            throw new RuntimeException("get response code:" + responseCode);
        } finally {
        }
    }
}
