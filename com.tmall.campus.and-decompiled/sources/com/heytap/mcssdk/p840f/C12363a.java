package com.heytap.mcssdk.p840f;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.heytap.mcssdk.f.a */
/* JADX INFO: loaded from: classes4.dex */
public class C12363a {
    /* JADX INFO: renamed from: a */
    public static String m55993a() {
        byte[] bArrM55995a = m55995a(m55994a("com.nearme.mcs"));
        return bArrM55995a != null ? new String(bArrM55995a, Charset.forName("UTF-8")) : "";
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m55994a(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m55995a(byte[] bArr) {
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i = 0; i < length; i += 2) {
            byte b = bArr[i];
            int i2 = i + 1;
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static String m55996b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return AbstractC12364b.m55997a(str, m55993a());
            } catch (Exception e) {
                C12365c.m56000e("desDecrypt-" + e.getMessage());
            }
        }
        return "";
    }
}
