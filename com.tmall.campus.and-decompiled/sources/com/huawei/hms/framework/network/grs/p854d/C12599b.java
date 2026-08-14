package com.huawei.hms.framework.network.grs.p854d;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.d.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12599b {

    /* JADX INFO: renamed from: a */
    private static final String f53249a = "b";

    /* JADX INFO: renamed from: b */
    private static final Pattern f53250b = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    /* JADX INFO: renamed from: a */
    public static String m56640a(String str) {
        return m56641a(str, "SHA-256");
    }

    /* JADX INFO: renamed from: a */
    private static String m56641a(String str, String str2) {
        String str3;
        String str4;
        try {
            try {
                return m56642a(MessageDigest.getInstance(str2).digest(str.getBytes("UTF-8")));
            } catch (NoSuchAlgorithmException unused) {
                str3 = f53249a;
                str4 = "encrypt NoSuchAlgorithmException";
                Logger.m56461w(str3, str4);
                return null;
            }
        } catch (UnsupportedEncodingException unused2) {
            str3 = f53249a;
            str4 = "encrypt UnsupportedEncodingException";
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m56642a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m56643b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int i = 1;
        if (str.length() == 1) {
            return AtomString.ATOM__star_;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < str.length(); i2++) {
            String str2 = str.charAt(i2) + "";
            if (f53250b.matcher(str2).matches()) {
                if (i % 2 == 0) {
                    str2 = AtomString.ATOM__star_;
                }
                i++;
            }
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }
}
