package com.taobao.tao.log.interceptor;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public interface ITLogRealTimeUploader {

    public interface UploadCallback {
        void onUploadStop(int reason, String errCode);
    }

    void destroy();

    void init(Context context, RealTimeLogConfig config, UploadCallback expireCallback);

    void onUpload(String data);

    void updateConfig(RealTimeLogConfig config);
}
