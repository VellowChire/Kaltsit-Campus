package com.mobile.auth.gatewayauth.utils.security;

import android.os.Build;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import com.mobile.auth.gatewayauth.utils.O0000Oo;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
@SafeProtector
public class CheckRoot {
    private static String LOG_TAG = "CheckRoot";

    private static boolean checkDeviceDebuggable() {
        try {
            String str = Build.TAGS;
            if (str == null || !str.contains("test-keys")) {
                return false;
            }
            O0000Oo.O00000o("LOG_TAG, buildTags=" + str + ", Device is Debuggable");
            return true;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    private static boolean checkRootPathSU() {
        try {
            String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
            for (int i = 0; i < 5; i++) {
                try {
                    if (new File(strArr[i] + C12930bg.f54285y).exists()) {
                        O0000Oo.O00000o("LOG_TAG, find su in : " + strArr[i]);
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
            return false;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    private static boolean checkSuperuserApk() {
        try {
            if (new File("/system/app/Superuser.apk").exists()) {
                O0000Oo.O00000o("LOG_TAG, /system/app/Superuser.apk exist");
                return true;
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
        return false;
    }

    public static String isDeviceRooted() {
        try {
            String str = checkDeviceDebuggable() ? "Device is debuggable" : "";
            if (checkSuperuserApk()) {
                str = "Device has super user!";
            }
            return checkRootPathSU() ? "Device has su!" : str;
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
}
