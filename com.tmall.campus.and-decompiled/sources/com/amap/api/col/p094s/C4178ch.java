package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: renamed from: com.amap.api.col.s.ch */
/* JADX INFO: compiled from: AAIDKeyFactorUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4178ch {
    /* JADX INFO: renamed from: a */
    public static String m6208a(Context context) {
        try {
            String strM6179a = C4175ce.m6179a(context);
            try {
                if (!TextUtils.isEmpty(strM6179a)) {
                    return strM6179a;
                }
                strM6179a = UUID.randomUUID().toString();
                C4175ce.m6181a(context, strM6179a);
                return strM6179a;
            } catch (Throwable unused) {
                return strM6179a;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6207a() {
        try {
            String line = new BufferedReader(new FileReader("/proc/sys/kernel/random/boot_id")).readLine();
            return line != null ? line : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m6211b() {
        String strValueOf = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %z /data/app").getInputStream()));
            String line = bufferedReader.readLine();
            if (line != null) {
                String[] strArrSplit = line.split("\\.");
                Date dateM6209a = m6209a(strArrSplit[0]);
                String str = strArrSplit[1];
                String strTrim = str != null ? str.split("\\+")[0].trim() : "";
                if (!TextUtils.isEmpty(strTrim)) {
                    strValueOf = (dateM6209a.getTime() / 1000) + "." + m6213c(strTrim);
                } else {
                    strValueOf = String.valueOf(dateM6209a.getTime() / 1000);
                }
            }
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return strValueOf;
    }

    /* JADX INFO: renamed from: c */
    public static String m6214c() {
        String strValueOf = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %z /data/").getInputStream()));
            String line = bufferedReader.readLine();
            if (line != null) {
                String[] strArrSplit = line.split("\\.");
                Date dateM6209a = m6209a(strArrSplit[0]);
                String str = strArrSplit[1];
                String strTrim = str != null ? str.split("\\+")[0].trim() : "";
                if (!TextUtils.isEmpty(strTrim)) {
                    strValueOf = (dateM6209a.getTime() / 1000) + "." + m6213c(strTrim);
                } else {
                    strValueOf = String.valueOf(dateM6209a.getTime() / 1000);
                }
            }
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return strValueOf;
    }

    /* JADX INFO: renamed from: d */
    public static String m6215d() {
        String strValueOf = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %x /data/data").getInputStream()));
            String line = bufferedReader.readLine();
            if (line != null) {
                String[] strArrSplit = line.split("\\.");
                Date dateM6209a = m6209a(strArrSplit[0]);
                String str = strArrSplit[1];
                String strTrim = str != null ? str.split("\\+")[0].trim() : "";
                if (!TextUtils.isEmpty(strTrim)) {
                    strValueOf = (dateM6209a.getTime() / 1000) + "." + m6213c(strTrim);
                } else {
                    strValueOf = String.valueOf(dateM6209a.getTime() / 1000);
                }
            }
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return strValueOf;
    }

    /* JADX INFO: renamed from: e */
    public static String m6216e() {
        String strValueOf = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %x /data/app").getInputStream()));
            String line = bufferedReader.readLine();
            if (line != null) {
                String[] strArrSplit = line.split("\\.");
                Date dateM6209a = m6209a(strArrSplit[0]);
                String str = strArrSplit[1];
                String strTrim = str != null ? str.split("\\+")[0].trim() : "";
                if (!TextUtils.isEmpty(strTrim)) {
                    strValueOf = (dateM6209a.getTime() / 1000) + "." + m6213c(strTrim);
                } else {
                    strValueOf = String.valueOf(dateM6209a.getTime() / 1000);
                }
            }
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return strValueOf;
    }

    /* JADX INFO: renamed from: f */
    public static String m6217f() {
        String str;
        str = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %i /data/data").getInputStream()));
            String line = bufferedReader.readLine();
            str = line != null ? line : "";
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return str;
    }

    /* JADX INFO: renamed from: g */
    public static String m6218g() {
        String str;
        str = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %i /data/app").getInputStream()));
            String line = bufferedReader.readLine();
            str = line != null ? line : "";
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static Date m6209a(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m6219h() {
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            String string = declaredMethod.invoke(null, "net.hostname").toString();
            return (string == null || string.equalsIgnoreCase("")) ? string : m6212b(string);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m6212b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                stringBuffer.append(Integer.toHexString(b & 255));
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m6213c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m6210a(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length != 0) {
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = (byte) ((bArr[i] ^ bArr2[i % bArr2.length]) ^ (i & 255));
            }
        }
        return bArr;
    }
}
