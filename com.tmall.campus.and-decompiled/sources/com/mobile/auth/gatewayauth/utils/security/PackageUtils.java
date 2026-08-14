package com.mobile.auth.gatewayauth.utils.security;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public class PackageUtils {
    private static String O000000o;
    private static String O00000Oo;
    private static String O00000o;
    private static String O00000o0;
    private static final char[] O00000oO = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    @SafeProtector
    public static synchronized String getPackageName(Context context) {
        try {
            setupAppInfo(context);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        return O000000o;
    }

    @SafeProtector
    public static synchronized String getSign(Context context) {
        try {
            try {
                if (O00000o == null) {
                    O00000o = hexdigest(context.getPackageManager().getPackageInfo(getPackageName(context), 64).signatures[0].toByteArray());
                }
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        return O00000o;
    }

    @SafeProtector
    public static synchronized String getVersionName(Context context) {
        try {
            setupAppInfo(context);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        return O00000o0;
    }

    @SafeProtector
    public static String hexdigest(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr = new char[32];
            int i = 0;
            for (int i2 = 0; i2 < 16; i2++) {
                byte b = bArrDigest[i2];
                int i3 = i + 1;
                char[] cArr2 = O00000oO;
                cArr[i] = cArr2[(b >>> 4) & 15];
                i += 2;
                cArr[i3] = cArr2[b & 15];
            }
            return new String(cArr);
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    @SafeProtector
    private static void setupAppInfo(Context context) {
        try {
            if (O000000o == null || O00000o0 == null) {
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    O00000o0 = packageInfo.versionName;
                    O000000o = packageInfo.packageName;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }
}
