package com.alibaba.motu.tbrest.sign;

import com.alibaba.motu.tbrest.utils.LogUtil;
import com.alibaba.motu.tbrest.utils.MD5Utils;
import com.alibaba.motu.tbrest.utils.RC4;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class RestBaseRequestAuthentication {
    public String mAppSecret;
    public String mAppkey;
    public byte[] mDefaultAppAppSecret = null;
    public boolean mEncode;

    public RestBaseRequestAuthentication(String str, String str2, boolean z) {
        this.mAppkey = str;
        this.mAppSecret = str2;
        this.mEncode = z;
    }

    public static String calcHmac(byte[] bArr, byte[] bArr2) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(bArr, mac.getAlgorithm()));
        return MD5Utils.toHexString(mac.doFinal(bArr2));
    }

    public String getSign(String str) {
        String str2;
        String strCalcHmac;
        if (this.mAppkey == null || (str2 = this.mAppSecret) == null) {
            LogUtil.m1945e("There is no appkey,please check it!");
            return null;
        }
        if (str == null) {
            return null;
        }
        try {
            if (this.mEncode) {
                strCalcHmac = calcHmac(str2.getBytes(), str.getBytes());
            } else {
                strCalcHmac = calcHmac(getDefaultAppAppSecret(), str.getBytes());
            }
            return strCalcHmac;
        } catch (Exception unused) {
            return "";
        }
    }

    public final byte[] getDefaultAppAppSecret() {
        if (this.mDefaultAppAppSecret == null) {
            this.mDefaultAppAppSecret = RC4.rc4(new byte[]{66, 37, 42, -119, 118, -104, -30, 4, -95, 15, -26, -12, -75, -102, 71, 23, -3, -120, -1, -57, 42, 99, -16, -101, 103, -74, 93, -114, 112, -26, -24, -24});
        }
        return this.mDefaultAppAppSecret;
    }
}
