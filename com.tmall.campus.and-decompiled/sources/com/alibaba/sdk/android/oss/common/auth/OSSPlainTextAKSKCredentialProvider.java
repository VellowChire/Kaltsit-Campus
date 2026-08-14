package com.alibaba.sdk.android.oss.common.auth;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class OSSPlainTextAKSKCredentialProvider implements OSSCredentialProvider {
    public String accessKeyId;
    public String accessKeySecret;

    @Override // com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider
    public OSSFederationToken getFederationToken() {
        return null;
    }

    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    public String getAccessKeySecret() {
        return this.accessKeySecret;
    }
}
