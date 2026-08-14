package anet.channel.security;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.util.HMacUtil;

/* JADX INFO: loaded from: classes.dex */
public class NoSecurityGuardImpl implements ISecurity {
    public String appSecret;

    @Override // anet.channel.security.ISecurity
    public String aesDecryptStr(String str, String str2) {
        return null;
    }

    @Override // anet.channel.security.ISecurity
    public String aesEncryptStr(String str, String str2) {
        return null;
    }

    @Override // anet.channel.security.ISecurity
    public byte[] decrypt(Context context, String str, String str2, byte[] bArr) {
        return null;
    }

    @Override // anet.channel.security.ISecurity
    public byte[] getBytes(Context context, String str) {
        return null;
    }

    @Override // anet.channel.security.ISecurity
    public boolean isSecOff() {
        return true;
    }

    @Override // anet.channel.security.ISecurity
    public boolean saveBytes(Context context, String str, byte[] bArr) {
        return false;
    }

    public NoSecurityGuardImpl(String str) {
        this.appSecret = str;
    }

    @Override // anet.channel.security.ISecurity
    public String sign(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(this.appSecret) && "HMAC_SHA1".equalsIgnoreCase(str)) {
            return HMacUtil.hmacSha1Hex(this.appSecret.getBytes(), str3.getBytes());
        }
        return null;
    }
}
