package com.taobao.tao.log.upload;

/* JADX INFO: loaded from: classes6.dex */
public interface FileUploadListener {
    void onError(String originalFilePath, String errCode, String errMsg);

    void onSucessed(String originalFilePath, String urlLocation);
}
