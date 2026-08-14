package com.huawei.updatesdk.p860a.p861a.p866d;

import android.text.TextUtils;
import androidx.core.view.InputDeviceCompat;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.g */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12803g {
    /* JADX INFO: renamed from: a */
    public static String m57662a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLEncoder.encode(str, "UTF-8").replace("+", "%20").replace(AtomString.ATOM__star_, "%2A").replace("~", "%7E");
        } catch (UnsupportedEncodingException e) {
            C12796a.m57641a("StringUtils", "encode2utf8 error", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m57663a(byte[] bArr) {
        String str;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            StringBuilder sb = new StringBuilder(256);
            for (byte b : messageDigest.digest()) {
                sb.append(String.format(Locale.ENGLISH, "%02X", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            str = "sha256EncryptStr error:NoSuchAlgorithmException";
            C12796a.m57642b("StringUtils", str);
            return null;
        } catch (IllegalFormatException unused2) {
            str = "sha256EncryptStr error:IllegalFormatException";
            C12796a.m57642b("StringUtils", str);
            return null;
        } catch (Exception unused3) {
            str = "sha256EncryptStr error:Exception";
            C12796a.m57642b("StringUtils", str);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m57664b(String str) {
        String strM57667e = m57667e(str);
        if (strM57667e == null) {
            return null;
        }
        return strM57667e.toLowerCase(Locale.getDefault());
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m57665c(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int iDigit = Character.digit(charArray[i2 + 1], 16) | (Character.digit(charArray[i2], 16) << 4);
            if (iDigit > 127) {
                iDigit += InputDeviceCompat.SOURCE_ANY;
            }
            bArr[i] = Byte.valueOf(String.valueOf(iDigit)).byteValue();
        }
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m57666d(String str) {
        return str != null && str.trim().startsWith("{") && str.trim().endsWith(C3781i.f5608d);
    }

    /* JADX INFO: renamed from: e */
    public static String m57667e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m57663a(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            C12796a.m57642b("StringUtils", "can not getBytes");
            return null;
        }
    }
}
