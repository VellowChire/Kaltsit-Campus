package com.taobao.tao.log.upload;

/* JADX INFO: loaded from: classes6.dex */
public abstract class OSSUploadListener implements FileUploadListener {
    public String contentType;
    public String fileName;
    public String ossEndpoint;
    public String ossObjectKey;

    public OSSUploadListener() {
    }

    public OSSUploadListener(String fileName, String contentType, String ossObjectKey, String ossEndpoint) {
        this.fileName = fileName;
        this.contentType = contentType;
        this.ossObjectKey = ossObjectKey;
        this.ossEndpoint = ossEndpoint;
    }
}
