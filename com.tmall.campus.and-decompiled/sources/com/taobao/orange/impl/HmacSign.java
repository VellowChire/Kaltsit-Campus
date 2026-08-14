package com.taobao.orange.impl;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.orange.inner.ISign;
import com.taobao.orange.util.OLog;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class HmacSign implements ISign {
    public static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    @Override // com.taobao.orange.inner.ISign
    public String sign(Context context, String str, String str2, String str3, String str4) {
        return hmacSha1(str3, str2);
    }

    public final String hmacSha1(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                Mac mac = Mac.getInstance("HmacSHA1");
                mac.init(new SecretKeySpec(str2.getBytes(SymbolExpUtil.CHARSET_UTF8), "HmacSHA1"));
                char[] cArrEncodeHex = encodeHex(mac.doFinal(str.getBytes(SymbolExpUtil.CHARSET_UTF8)));
                if (cArrEncodeHex != null) {
                    return new String(cArrEncodeHex);
                }
                return null;
            } catch (Exception e) {
                OLog.m78561e("HmacSign", "hmacSha1", e, new Object[0]);
            }
        }
        return null;
    }

    public final char[] encodeHex(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = DIGITS;
            cArr[i] = cArr2[(b & 240) >>> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return cArr;
    }
}
