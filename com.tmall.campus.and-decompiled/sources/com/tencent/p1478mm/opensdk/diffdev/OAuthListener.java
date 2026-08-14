package com.tencent.p1478mm.opensdk.diffdev;

/* JADX INFO: loaded from: classes7.dex */
public interface OAuthListener {
    void onAuthFinish(OAuthErrCode oAuthErrCode, String str);

    void onAuthGotQrcode(String str, byte[] bArr);

    void onQrcodeScanned();
}
