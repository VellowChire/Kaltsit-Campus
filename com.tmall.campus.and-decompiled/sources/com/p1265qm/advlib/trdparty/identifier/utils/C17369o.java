package com.p1265qm.advlib.trdparty.identifier.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.utils.p1270q.C17372b;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.o */
/* JADX INFO: loaded from: classes6.dex */
public class C17369o {

    /* JADX INFO: renamed from: a */
    public static SharedPreferences f64564a;

    /* JADX INFO: renamed from: b */
    private static Random f64565b;

    /* JADX INFO: renamed from: a */
    public static String m76040a(Date date, String str) {
        try {
            return new SimpleDateFormat(str, Locale.US).format(date);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m76042b(Context context, String str, String str2) {
        return m76038a(context, str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m76044c(Context context, String str, String str2) {
        try {
            if (f64564a == null) {
                f64564a = context.getSharedPreferences(context.getPackageName(), 0);
            }
            f64564a.edit().putString(str, str2).apply();
            return true;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m76045d(Context context, String str, String str2) {
        return m76044c(context, str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static String m76043b(String str) {
        return C17372b.m76063a(str);
    }

    /* JADX INFO: renamed from: a */
    public static String m76036a() {
        return UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m76038a(Context context, String str, String str2) {
        try {
            if (f64564a == null) {
                f64564a = context.getSharedPreferences(context.getPackageName(), 0);
            }
            return f64564a.getString(str, str2);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76037a(int i) {
        if (f64565b == null) {
            try {
                f64565b = SecureRandom.getInstanceStrong();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
            if (f64565b == null) {
                f64565b = new Random();
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("ABCDEFGHIJKLNMOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(f64565b.nextInt(62)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m76039a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append(0);
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76041a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            if (bArr.length == 0) {
                return "";
            }
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append(0);
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }
}
