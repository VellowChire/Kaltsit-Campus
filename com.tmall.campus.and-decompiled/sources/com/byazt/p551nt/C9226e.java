package com.byazt.p551nt;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.nt.e */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public class C9226e {

    /* JADX INFO: renamed from: vf */
    public static String f41022vf;

    /* JADX INFO: renamed from: vf */
    public static boolean m43507vf(Context context) {
        try {
            String packageName = context.getPackageName();
            if (TextUtils.isEmpty(packageName)) {
                return false;
            }
            if (packageName.equalsIgnoreCase(m43504a(context))) {
                return true;
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m43504a(Context context) {
        if (!TextUtils.isEmpty(f41022vf)) {
            return f41022vf;
        }
        String strM43506vf = m43506vf();
        f41022vf = strM43506vf;
        if (!TextUtils.isEmpty(strM43506vf)) {
            return f41022vf;
        }
        String strM43503a = m43503a();
        f41022vf = strM43503a;
        if (!TextUtils.isEmpty(strM43503a)) {
            return f41022vf;
        }
        String strM43505t = m43505t(context);
        f41022vf = strM43505t;
        return strM43505t;
    }

    /* JADX INFO: renamed from: vf */
    private static String m43506vf() {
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
    private static String m43503a() {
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
    private static String m43505t(Context context) {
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
