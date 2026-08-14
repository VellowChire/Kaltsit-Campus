package com.alibaba.sdk.android.oss.model;

import android.net.Uri;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.callback.OSSRetryCallback;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class PutObjectRequest extends OSSRequest {
    public String bucketName;
    public Map<String, String> callbackParam;
    public Map<String, String> callbackVars;
    public String objectKey;
    public OSSProgressCallback<PutObjectRequest> progressCallback;
    public byte[] uploadData;
    public String uploadFilePath;
    public Uri uploadUri;

    public ObjectMetadata getMetadata() {
        return null;
    }

    public OSSRetryCallback getRetryCallback() {
        return null;
    }

    public void setMetadata(ObjectMetadata objectMetadata) {
    }

    public PutObjectRequest(String str, String str2, String str3) {
        this(str, str2, str3, null);
    }

    public PutObjectRequest(String str, String str2, String str3, ObjectMetadata objectMetadata) {
        setBucketName(str);
        setObjectKey(str2);
        setUploadFilePath(str3);
        setMetadata(objectMetadata);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public void setObjectKey(String str) {
        this.objectKey = str;
    }

    public String getUploadFilePath() {
        return this.uploadFilePath;
    }

    public void setUploadFilePath(String str) {
        this.uploadFilePath = str;
    }

    public byte[] getUploadData() {
        return this.uploadData;
    }

    public Uri getUploadUri() {
        return this.uploadUri;
    }

    public OSSProgressCallback<PutObjectRequest> getProgressCallback() {
        return this.progressCallback;
    }

    public void setProgressCallback(OSSProgressCallback<PutObjectRequest> oSSProgressCallback) {
        this.progressCallback = oSSProgressCallback;
    }

    public Map<String, String> getCallbackParam() {
        return this.callbackParam;
    }

    public Map<String, String> getCallbackVars() {
        return this.callbackVars;
    }
}
