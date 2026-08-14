package com.taobao.update.utils;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.taobao.update.datasource.UpdateConstant;
import com.taobao.update.datasource.UpdateDataSource;
import com.taobao.update.datasource.local.UpdateInfo;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateUtils {
    public static String sCurrentProcessName;

    public static void killChildProcesses(Context context) {
        try {
            long j = context.getApplicationInfo().uid;
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            for (int i = 0; i < runningAppProcesses.size(); i++) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(i);
                if (runningAppProcessInfo.uid == j && !runningAppProcessInfo.processName.equals(context.getPackageName())) {
                    Process.killProcess(runningAppProcessInfo.pid);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static String getProcessName(Context context) {
        if (!TextUtils.isEmpty(sCurrentProcessName)) {
            return sCurrentProcessName;
        }
        int iMyPid = Process.myPid();
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    String str = runningAppProcessInfo.processName;
                    sCurrentProcessName = str;
                    return str;
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getStorePath(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        return externalCacheDir.getAbsolutePath();
    }

    public static boolean hasEnoughSpace(String str, long j) {
        StatFs statFs;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            statFs = new StatFs(file.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
            statFs = null;
        }
        return (statFs != null ? ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize()) : 0L) >= j + 2097152;
    }

    public static String getVersionName() {
        Application application = UpdateDataSource.sContext;
        if (application != null) {
            try {
                return application.getPackageManager().getPackageInfo(UpdateDataSource.sContext.getPackageName(), 0).versionName;
            } catch (Exception e) {
                e.printStackTrace();
                return "1.0.0";
            }
        }
        throw new RuntimeException("application is null");
    }

    public static String getAppNameString(int i, String str) {
        return UpdateDataSource.sContext.getString(i).replaceAll("\\{app_name\\}", str);
    }

    public static boolean isNotificationPermissioned() {
        Method declaredMethod;
        Application application = UpdateDataSource.sContext;
        Object systemService = application.getSystemService("appops");
        try {
            Class<?> cls = systemService.getClass();
            Class<?> cls2 = Integer.TYPE;
            declaredMethod = cls.getDeclaredMethod("checkOpNoThrow", cls2, cls2, String.class);
            declaredMethod.setAccessible(true);
        } catch (Exception unused) {
        }
        return ((Integer) declaredMethod.invoke(systemService, 11, Integer.valueOf(application.getApplicationInfo().uid), application.getPackageName())).intValue() == 0;
    }

    public static final <T> T toJavaObject(JSON json, Class<T> cls) {
        try {
            return (T) JSON.toJavaObject(json, cls);
        } catch (Throwable unused) {
            try {
                return (T) JSON.parseObject(json.toJSONString(), cls);
            } catch (Throwable unused2) {
                return null;
            }
        }
    }

    public static boolean greaterThen(String str, String str2) {
        try {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (i >= strArrSplit2.length) {
                    return true;
                }
                if (!strArrSplit[i].equals(strArrSplit2[i])) {
                    return Integer.valueOf(strArrSplit[i]).intValue() > Integer.valueOf(strArrSplit2[i]).intValue();
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int getNetworkType() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) UpdateDataSource.sContext.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return 0;
            }
            if (activeNetworkInfo.getType() == 9) {
                return 2;
            }
            if (activeNetworkInfo.getType() == 1) {
                return isActiveNetworkMetered(connectivityManager) ? 1 : 2;
            }
            return 3;
        } catch (Throwable unused) {
            return 2;
        }
    }

    @TargetApi(16)
    public static boolean isActiveNetworkMetered(ConnectivityManager connectivityManager) {
        try {
            return connectivityManager.isActiveNetworkMetered();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static UpdateInfo convert2EmasUpdateInfo(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        UpdateInfo updateInfo = new UpdateInfo();
        updateInfo.appVersion = getVersionName();
        String string = jSONObject.containsKey(C3719b.f5131l) ? jSONObject.getString(C3719b.f5131l) : null;
        if (string == null) {
            return null;
        }
        long longValue = jSONObject.containsKey("productId") ? jSONObject.getLongValue("productId") : 0L;
        long longValue2 = jSONObject.containsKey("applicationId") ? jSONObject.getLongValue("applicationId") : 0L;
        long longValue3 = jSONObject.containsKey("batchId") ? jSONObject.getLongValue("batchId") : 0L;
        Iterator<String> it = jSONObject.keySet().iterator();
        while (it.hasNext()) {
            try {
                Object obj = jSONObject.get(it.next());
                if (obj != null && (obj instanceof JSONObject)) {
                    JSONObject jSONObject2 = (JSONObject) obj;
                    jSONObject2.put("productId", (Object) Long.valueOf(longValue));
                    jSONObject2.put("applicationId", (Object) Long.valueOf(longValue2));
                    jSONObject2.put("batchId", (Object) Long.valueOf(longValue3));
                    UpdateInfo.UpdateData updateData = new UpdateInfo.UpdateData();
                    updateData.name = string;
                    updateData.value = jSONObject2;
                    updateData.valid = true;
                    updateData.from = str;
                    updateInfo.updateList.put(string, updateData);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return updateInfo;
    }

    public static UpdateInfo convert2UpdateInfo(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        UpdateInfo updateInfo = new UpdateInfo();
        updateInfo.appVersion = getVersionName();
        for (String str2 : jSONObject.keySet()) {
            Object obj = jSONObject.get(str2);
            if (obj != null && (obj instanceof JSONObject)) {
                if (UpdateDataSource.sUpdateAdapter.hasEmasPublish() && UpdateDataSource.sUpdateAdapter.openEmasPublish()) {
                    Log.e("UpdateSDK", "use emas publish update convert");
                    if (str.equals(UpdateConstant.MTOP_SOURCE) && str2.equals("main")) {
                        return null;
                    }
                }
                Log.e("UpdateSDK", "use old mtop update convert");
                UpdateInfo.UpdateData updateData = new UpdateInfo.UpdateData();
                updateData.name = str2;
                updateData.value = (JSONObject) obj;
                updateData.valid = true;
                updateData.from = str;
                updateInfo.updateList.put(str2, updateData);
            }
        }
        return updateInfo;
    }
}
