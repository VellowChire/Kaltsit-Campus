package com.alibaba.motu.tbrest.rest;

import com.alibaba.motu.tbrest.SendAsyncExecutor;
import com.alibaba.motu.tbrest.data.RestData;
import com.alibaba.motu.tbrest.request.BizResponse;
import com.alibaba.motu.tbrest.request.UrlWrapper;

/* JADX INFO: loaded from: classes2.dex */
public class RestSender {
    public static final SendAsyncExecutor sendExecutor = new SendAsyncExecutor();
    public UrlWrapperSender innerSender = new UrlWrapperSender();

    public interface Callback {
        void onFailed(RestData restData);

        void onSuccess(RestData restData);
    }

    public void sendRestDataAsync(final RestData restData, final Callback callback) {
        sendExecutor.start(new Runnable() { // from class: com.alibaba.motu.tbrest.rest.RestSender.1
            @Override // java.lang.Runnable
            public void run() {
                boolean zInnerSendRestData = RestSender.this.innerSendRestData(restData.getAppKey(), restData.getUrl(), restData.getPackRequest());
                Callback callback2 = callback;
                if (callback2 != null) {
                    if (zInnerSendRestData) {
                        callback2.onSuccess(restData);
                    } else {
                        callback2.onFailed(restData);
                    }
                }
            }
        });
    }

    public final boolean innerSendRestData(String str, String str2, byte[] bArr) {
        return this.innerSender.innerSendRestData(str, str2, bArr);
    }

    public static class UrlWrapperSender {
        public boolean innerSendRestData(String str, String str2, byte[] bArr) {
            BizResponse bizResponseSendRequest;
            try {
                if (str != null) {
                    bizResponseSendRequest = UrlWrapper.sendRequest(str2, bArr);
                } else {
                    bizResponseSendRequest = UrlWrapper.sendRequest(str, str2, bArr);
                }
                return bizResponseSendRequest.isSuccess();
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        }
    }
}
