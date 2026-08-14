package com.taobao.tao.log.uploader.service;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public interface TLogFileUploader {
    void executeUploadTask(Context context, TLogUploadMsg uploadMsg, TLogFileUploaderCallBack callBack);

    String getBizCode();

    void onUploadDone(boolean isSuccess, String filePath);
}
