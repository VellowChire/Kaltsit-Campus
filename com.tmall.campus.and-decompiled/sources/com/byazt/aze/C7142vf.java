package com.byazt.aze;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Debug;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Field;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aze.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, 16})
public final class C7142vf {

    /* JADX INFO: renamed from: a */
    public static Class<?> f29803a = null;

    /* JADX INFO: renamed from: dt */
    public static Field f29804dt = null;

    /* JADX INFO: renamed from: i */
    public static boolean f29805i = false;

    /* JADX INFO: renamed from: t */
    public static Field f29806t;

    /* JADX INFO: renamed from: vf */
    public static String f29807vf;

    /* JADX INFO: renamed from: t */
    public static boolean m29208t(Context context) {
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static long m29209vf(int i) {
        if (i < 0) {
            return 0L;
        }
        return ((long) i) * 1024;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m29214vf(Context context) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ComponentName componentName;
        if (context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (componentName = runningTasks.get(0).topActivity) != null) {
                if (packageName.equals(componentName.getPackageName())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public static ActivityManager.ProcessErrorStateInfo m29210vf(Context context, int i) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            SystemClock.sleep(200L);
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.condition == 2) {
                        return processErrorStateInfo;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29204a(Context context) {
        String strM29205dt = m29205dt(context);
        if (strM29205dt != null && strM29205dt.contains(SymbolExpUtil.SYMBOL_COLON)) {
            return false;
        }
        if (strM29205dt == null || !strM29205dt.equals(context.getPackageName())) {
            return strM29205dt != null && strM29205dt.equals(context.getApplicationInfo().processName);
        }
        return true;
    }

    @Nullable
    /* JADX INFO: renamed from: dt */
    public static String m29205dt(Context context) {
        String str = f29807vf;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            f29807vf = C7137l.m29181vf(context);
        } catch (Throwable unused) {
        }
        String str2 = f29807vf;
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: vf */
    public static void m29211vf(@NonNull Context context, @NonNull JSONObject jSONObject) {
        try {
            m29212vf(jSONObject);
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                m29203a(jSONObject, activityManager);
            }
            m29213vf(jSONObject, activityManager);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m29213vf(@NonNull JSONObject jSONObject, ActivityManager activityManager) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("native_heap_size", Debug.getNativeHeapSize());
        jSONObject2.put("native_heap_alloc_size", Debug.getNativeHeapAllocatedSize());
        jSONObject2.put("native_heap_free_size", Debug.getNativeHeapFreeSize());
        Runtime runtime = Runtime.getRuntime();
        jSONObject2.put("max_memory", runtime.maxMemory());
        jSONObject2.put("free_memory", runtime.freeMemory());
        jSONObject2.put("total_memory", runtime.totalMemory());
        if (activityManager != null) {
            jSONObject2.put("memory_class", activityManager.getMemoryClass());
            jSONObject2.put("large_memory_class", activityManager.getLargeMemoryClass());
        }
        jSONObject.put("app_memory_info", jSONObject2);
    }

    /* JADX INFO: renamed from: a */
    private static void m29203a(@NonNull JSONObject jSONObject, ActivityManager activityManager) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        jSONObject2.put("availMem", memoryInfo.availMem);
        jSONObject2.put("lowMemory", memoryInfo.lowMemory);
        jSONObject2.put("threshold", memoryInfo.threshold);
        jSONObject2.put("totalMem", C7139mj.m29193vf(memoryInfo));
        jSONObject.put("sys_memory_info", jSONObject2);
    }

    /* JADX INFO: renamed from: vf */
    private static void m29212vf(@NonNull JSONObject jSONObject) throws JSONException {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("dalvikPrivateDirty", m29209vf(memoryInfo.dalvikPrivateDirty));
        jSONObject2.put("dalvikPss", m29209vf(memoryInfo.dalvikPss));
        jSONObject2.put("dalvikSharedDirty", m29209vf(memoryInfo.dalvikSharedDirty));
        jSONObject2.put("nativePrivateDirty", m29209vf(memoryInfo.nativePrivateDirty));
        jSONObject2.put("nativePss", m29209vf(memoryInfo.nativePss));
        jSONObject2.put("nativeSharedDirty", m29209vf(memoryInfo.nativeSharedDirty));
        jSONObject2.put("otherPrivateDirty", m29209vf(memoryInfo.otherPrivateDirty));
        jSONObject2.put("otherPss", m29209vf(memoryInfo.otherPss));
        jSONObject2.put("otherSharedDirty", memoryInfo.otherSharedDirty);
        jSONObject2.put("totalPrivateClean", C7130a.m29130vf(memoryInfo));
        jSONObject2.put("totalPrivateDirty", memoryInfo.getTotalPrivateDirty());
        jSONObject2.put("totalPss", m29209vf(memoryInfo.getTotalPss()));
        jSONObject2.put("totalSharedClean", C7130a.m29128a(memoryInfo));
        jSONObject2.put("totalSharedDirty", m29209vf(memoryInfo.getTotalSharedDirty()));
        jSONObject2.put("totalSwappablePss", m29209vf(C7130a.m29129t(memoryInfo)));
        jSONObject.put("memory_info", jSONObject2);
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public static String m29206i(Context context) {
        Class<?> clsM29207mj = m29207mj(context);
        if (f29806t == null && clsM29207mj != null) {
            try {
                f29806t = clsM29207mj.getDeclaredField("VERSION_NAME");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = f29806t;
        if (field != null) {
            try {
                return (String) field.get(null);
            } catch (Throwable unused2) {
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: w */
    public static int m29215w(Context context) {
        Class<?> clsM29207mj = m29207mj(context);
        if (f29804dt == null && clsM29207mj != null) {
            try {
                f29804dt = clsM29207mj.getDeclaredField("VERSION_CODE");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = f29804dt;
        if (field == null) {
            return -1;
        }
        try {
            return ((Integer) field.get(null)).intValue();
        } catch (Throwable unused2) {
            return -1;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: mj */
    private static Class<?> m29207mj(Context context) {
        if (f29803a == null && !f29805i) {
            try {
                f29803a = Class.forName(context.getPackageName() + ".BuildConfig");
            } catch (ClassNotFoundException unused) {
            }
            f29805i = true;
        }
        return f29803a;
    }
}
