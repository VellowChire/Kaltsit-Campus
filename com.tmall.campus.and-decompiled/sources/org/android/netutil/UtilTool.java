package org.android.netutil;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: classes8.dex */
public class UtilTool {
    public static String harmonyVersion = null;
    public static boolean initContext = false;
    public static int isHarmonyOs = -1;
    public static AtomicBoolean isValidEnv;
    public static Context mContext;

    public static String getProcessName() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Context getDefaultAppContext() {
        if (initContext) {
            return mContext;
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
            mContext = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
        } catch (Throwable th) {
            spduLog.Tloge("tnetsdk.UtilTool", null, "invoke currentApplication failed:", th);
            try {
                Class<?> cls2 = Class.forName("android.app.AppGlobals");
                mContext = (Context) cls2.getMethod("getInitialApplication", new Class[0]).invoke(cls2, new Object[0]);
            } catch (Throwable th2) {
                spduLog.Tloge("tnetsdk.UtilTool", null, "invoke getInitialApplication failed:", th2);
            }
        }
        initContext = true;
        return mContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static boolean isHarmonyOS() {
        ?? Equals;
        if (isHarmonyOs == -1) {
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                Equals = "harmony".equals(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
            } catch (Exception unused) {
                Equals = 0;
            }
            isHarmonyOs = Equals;
        }
        return isHarmonyOs == 1;
    }

    public static String getHarmonyVersion() {
        String str;
        String str2 = harmonyVersion;
        if (str2 != null) {
            return str2;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, C3657a.f4933b);
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        harmonyVersion = str;
        return str;
    }

    public static Boolean isABGlobalFeatureOpened(Context context, String str) {
        try {
            Class<?> cls = Class.forName("com.taobao.android.ab.api.ABGlobal");
            Boolean bool = (Boolean) cls.getDeclaredMethod("isFeatureOpened", Context.class, String.class).invoke(cls, context, str);
            bool.booleanValue();
            spduLog.Tloge("tnetsdk.UtilTool", null, "[isABGlobalFeatureOpened]", "featureName", str, "status", bool);
            return bool;
        } catch (Throwable th) {
            spduLog.Tloge("tnetsdk.UtilTool", null, "[isABGlobalFeatureOpened]", th);
            return null;
        }
    }

    public static boolean isValidPathEnv(Context context) {
        if (isValidEnv == null) {
            isValidEnv = new AtomicBoolean(false);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Class<?> cls = Class.forName("com.taobao.android.tcrash.utils.EnvUtils");
                boolean zBooleanValue = ((Boolean) cls.getDeclaredMethod("checkValidInstrumentation", Context.class).invoke(cls, context)).booleanValue();
                isValidEnv.set(zBooleanValue);
                spduLog.Tloge("tnetsdk.UtilTool", null, "isValidPathEnv=" + zBooleanValue, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                spduLog.Tloge("tnetsdk.UtilTool", null, "[isValidPathEnv]", th);
            }
        }
        return isValidEnv.get();
    }

    public static boolean checkHostValidAndNotIp(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length <= 0 || charArray.length > 255) {
            return false;
        }
        boolean z = false;
        for (char c : charArray) {
            if ((c >= 'A' && c <= 'Z') || ((c >= 'a' && c <= 'z') || c == '*')) {
                z = true;
            } else if ((c < '0' || c > '9') && c != '.' && c != '-') {
                return false;
            }
        }
        return z;
    }
}
