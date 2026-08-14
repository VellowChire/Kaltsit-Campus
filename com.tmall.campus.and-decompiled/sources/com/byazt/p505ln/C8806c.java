package com.byazt.p505ln;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ln.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 527})
public class C8806c {

    /* JADX INFO: renamed from: vf */
    public static String f39065vf;

    /* JADX INFO: renamed from: vf */
    public static boolean m40980vf(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return false;
        }
        return TextUtils.equals(context.getApplicationContext().getPackageName(), m40977a(context));
    }

    /* JADX INFO: renamed from: a */
    public static String m40977a(Context context) {
        if (!TextUtils.isEmpty(f39065vf)) {
            return f39065vf;
        }
        String strM40979vf = m40979vf();
        f39065vf = strM40979vf;
        if (!TextUtils.isEmpty(strM40979vf)) {
            return f39065vf;
        }
        String strM40976a = m40976a();
        f39065vf = strM40976a;
        if (!TextUtils.isEmpty(strM40976a)) {
            return f39065vf;
        }
        String strM40978t = m40978t(context);
        f39065vf = strM40978t;
        return strM40978t;
    }

    /* JADX INFO: renamed from: vf */
    private static String m40979vf() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            return Application.getProcessName();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m40976a() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private static String m40978t(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return null;
    }
}
