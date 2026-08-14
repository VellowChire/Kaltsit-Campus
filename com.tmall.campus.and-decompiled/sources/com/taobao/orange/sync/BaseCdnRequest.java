package com.taobao.orange.sync;

import android.text.TextUtils;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.impl.HurlNetConnection;
import com.taobao.orange.impl.TBNetConnection;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.util.MD5Util;
import com.taobao.orange.util.OLog;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseCdnRequest<T> extends BaseRequest<T> {
    public String mMD5;
    public String mUrl;

    public abstract T parseResContent(String str);

    public BaseCdnRequest(String str, String str2) {
        this.mUrl = str;
        this.mMD5 = str2;
    }

    @Override // com.taobao.orange.sync.BaseRequest
    public T syncRequest() {
        String response;
        char c = 1;
        if (OLog.isPrintLog(1)) {
            OLog.m78560d("CdnRequest", "syncRequest start", "cdn url", this.mUrl);
        }
        try {
            INetConnection iNetConnectionNewInstance = GlobalOrange.netConnection.newInstance();
            int i = iNetConnectionNewInstance instanceof HurlNetConnection ? GlobalOrange.reqRetryNum : 1;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    response = null;
                    break;
                }
                try {
                    iNetConnectionNewInstance.openConnection(this.mUrl);
                    iNetConnectionNewInstance.setMethod("GET");
                    if (iNetConnectionNewInstance instanceof TBNetConnection) {
                        iNetConnectionNewInstance.addHeader(HttpHeaderConstant.F_REFER, "orange");
                    }
                    iNetConnectionNewInstance.connect();
                    int responseCode = iNetConnectionNewInstance.getResponseCode();
                    this.code = responseCode;
                    if (responseCode == 200) {
                        response = iNetConnectionNewInstance.getResponse();
                        iNetConnectionNewInstance.disconnect();
                        break;
                    }
                    this.httpCode = responseCode;
                } finally {
                    try {
                    } catch (Throwable th) {
                    }
                }
                iNetConnectionNewInstance.disconnect();
                i2++;
            }
            if (TextUtils.isEmpty(response)) {
                this.code = -2;
                this.message = "content is empty";
                OLog.m78562e("CdnRequest", "syncRequest fail", "code", -2, "msg", this.message);
                return null;
            }
            if (!TextUtils.isEmpty(this.mMD5) && !this.mMD5.equals(MD5Util.md5(response))) {
                this.code = -3;
                this.message = "content is broken";
                OLog.m78562e("CdnRequest", "syncRequest fail", "code", -3, "msg", this.message);
                return null;
            }
            try {
                return parseResContent(response);
            } catch (Throwable th2) {
                this.code = -4;
                this.message = th2.getMessage();
                OLog.m78561e("CdnRequest", "syncRequest fail", th2, new Object[0]);
                return null;
            }
        } catch (Throwable th3) {
            OLog.m78561e("CdnRequest", "syncRequest", th3, new Object[0]);
            this.message = th3.getMessage();
            return null;
        }
    }
}
