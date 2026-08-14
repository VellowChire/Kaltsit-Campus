package com.kwad.sdk.utils;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Process;
import android.provider.Settings;
import com.kwad.sdk.core.p1107d.C14994c;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.sdk.utils.aw */
/* JADX INFO: loaded from: classes5.dex */
public final class C15568aw {
    private static Map<String, Integer> bpQ;
    private static Set<String> bpR;
    private static Method bpS;

    static {
        HashSet hashSet = new HashSet();
        bpR = hashSet;
        hashSet.add("android.permission.REQUEST_INSTALL_PACKAGES");
        bpR.add("android.permission.WRITE_SETTINGS");
        bpR.add("android.permission.SYSTEM_ALERT_WINDOW");
    }

    /* JADX INFO: renamed from: aA */
    public static int m71051aA(Context context, String str) {
        int iM71052aB;
        if (bpQ == null) {
            m71055h(C15546aa.m70788di(context));
        }
        if (bpR.contains(str) && (iM71052aB = m71052aB(context, str)) != -2) {
            return iM71052aB;
        }
        int iM71053aC = m71053aC(context, str);
        if (iM71053aC != -2) {
            return iM71053aC;
        }
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable unused) {
            return iM71053aC;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: aB */
    private static int m71052aB(Context context, String str) {
        str.hashCode();
        switch (str) {
            case "android.permission.WRITE_SETTINGS":
                try {
                    if (Settings.System.canWrite(context)) {
                        return 0;
                    }
                    return -1;
                } catch (Throwable unused) {
                    break;
                }
                break;
            case "android.permission.SYSTEM_ALERT_WINDOW":
                try {
                    if (Settings.canDrawOverlays(context)) {
                        return 0;
                    }
                    return -1;
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                    break;
                }
                break;
            case "android.permission.REQUEST_INSTALL_PACKAGES":
                if (C15546aa.m70787dh(context)) {
                    return 0;
                }
                return -1;
            default:
                return -2;
        }
    }

    /* JADX INFO: renamed from: aC */
    private static int m71053aC(Context context, String str) {
        if (bpQ == null || str == null || !bpQ.containsKey(str)) {
            return -2;
        }
        try {
            Integer num = bpQ.get(str);
            if (num == null) {
                return -2;
            }
            if (bpS == null) {
                Class cls = Integer.TYPE;
                Method declaredMethod = AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class);
                bpS = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return ((Integer) bpS.invoke((AppOpsManager) context.getSystemService("appops"), num, Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0 ? 0 : -1;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m71055h(String[] strArr) {
        if (strArr == null) {
            return;
        }
        bpQ = new HashMap();
        for (String str : strArr) {
            try {
                Integer num = (Integer) C15547ab.m70803c(AppOpsManager.class, "OP_" + m71056hX(str));
                if (num.intValue() >= 0) {
                    bpQ.put(str, num);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: hX */
    private static String m71056hX(String str) {
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf < 0) {
            return str;
        }
        try {
            return str.substring(iLastIndexOf + 1);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: dK */
    public static boolean m71054dK(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled") == 1;
        } catch (Throwable unused) {
            return false;
        }
    }
}
