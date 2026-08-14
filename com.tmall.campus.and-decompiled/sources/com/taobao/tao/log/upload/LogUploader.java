package com.taobao.tao.log.upload;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface LogUploader {
    void cancel();

    UploaderInfo getUploadInfo();

    void setMetaInfo(Map<String, Object> data);

    void startUpload(UploaderParam param, String filePath, FileUploadListener listener);
}
