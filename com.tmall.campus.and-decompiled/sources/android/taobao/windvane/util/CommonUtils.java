package android.taobao.windvane.util;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.export.adapter.IDeviceAdapter;
import android.taobao.windvane.export.adapter.WVAdapterManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.env.IAbilityEnv;
import com.anythink.core.common.p202v.C5202p;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IAppPreferences;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class CommonUtils {
    public static String currentProcessName = "";
    public static Boolean isMainProcess;

    public static boolean isImage(String str) {
        return !TextUtils.isEmpty(str) && str.toLowerCase().startsWith("image");
    }

    public static boolean isAppInstalled(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    return packageManager.getPackageInfo(str, 0) != null;
                }
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public static String getInstalledAppVersion(Context context, String str) {
        PackageInfo packageInfo;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (packageInfo = packageManager.getPackageInfo(str, 0)) == null) {
                    return "";
                }
                return packageInfo.versionName;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public static File getExternalCacheDir(Context context) {
        if (WVCommonConfig.commonConfig.targetSdkAdapte && Build.VERSION.SDK_INT >= 29) {
            try {
                File externalFilesDir = context.getExternalFilesDir("apk");
                if (externalFilesDir != null) {
                    if (!externalFilesDir.exists()) {
                        externalFilesDir.mkdir();
                    }
                    return externalFilesDir;
                }
            } catch (Throwable th) {
                Log.d(C5202p.f17777a, "getExternalCacheDir: 分区存储创建文件失败！");
                th.printStackTrace();
            }
        }
        try {
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir != null) {
                if (!externalCacheDir.exists()) {
                    externalCacheDir.mkdirs();
                }
                return externalCacheDir;
            }
        } catch (Exception unused) {
        }
        File file = new File(Environment.getExternalStorageDirectory().getPath() + ("/Android/data/" + context.getPackageName() + "/cache/"));
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return file;
    }

    public static boolean isPicture(String str) {
        if (str != null && -1 != str.lastIndexOf(".")) {
            String strSubstring = str.substring(str.lastIndexOf(".") + 1, str.length());
            String[] strArr = {"png", "jpeg", "jpg", "webp"};
            for (int i = 0; i < 4; i++) {
                if (strArr[i].equals(strSubstring)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isMainProcess(Context context) {
        if (isMainProcess == null) {
            isMainProcess = Boolean.valueOf(context != null && TextUtils.equals(getProcessName(context), context.getPackageName()));
        }
        return isMainProcess.booleanValue();
    }

    public static String getProcessName(Context context) {
        String str;
        try {
            str = currentProcessName;
        } catch (Exception e) {
            TaoLog.m19e("getProcessName error", e.toString());
        }
        if (str != null && str.length() > 0) {
            return currentProcessName;
        }
        if (context == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                currentProcessName = runningAppProcessInfo.processName;
            }
        }
        return currentProcessName;
    }

    public static boolean isQ() {
        String str = Build.VERSION.CODENAME;
        return (str.length() == 1 && str.charAt(0) >= 'Q' && str.charAt(0) <= 'Z') || Build.VERSION.SDK_INT == 29;
    }

    public static String getStackTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        try {
            th.printStackTrace(new PrintWriter(stringWriter));
        } catch (Throwable unused) {
        }
        return stringWriter.toString();
    }

    public static String getClientContext() {
        return TBClientContext.getClientContext();
    }

    public static void flushCookieSafely() {
        try {
            CookieManager.getInstance().flush();
        } catch (Throwable th) {
            TaoLog.m19e(C5202p.f17777a, "CookieManager flush Exception:" + getStackTrace(th));
        }
    }

    public static String getHostAndPath(@NonNull String str) {
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        return host + path;
    }

    public static String getBizId(String str, String str2) {
        if (str2 != null) {
            return str2;
        }
        String hostAndPath = null;
        if (str != null) {
            try {
                hostAndPath = getHostAndPath(str);
            } catch (Exception unused) {
            }
        }
        return !TextUtils.isEmpty(hostAndPath) ? hostAndPath : "windvane";
    }

    public static IAbilityEnv getAbilityEnv(String str, String str2, String str3, Context context) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "WindVane";
        }
        return new AbilityEnv(getBizId(str, str2), str3).withContext(context);
    }

    public static class TBClientContext {
        public static double devicePixelRatio;
        public static final AtomicBoolean inited = new AtomicBoolean(false);
        public int deviceLevel = 0;
        public boolean isLandscape;
        public int safeAreaHeight;

        static {
            staticInit();
        }

        public static void staticInit() {
            Application application;
            Resources resources;
            DisplayMetrics displayMetrics;
            AtomicBoolean atomicBoolean = inited;
            if (atomicBoolean.get() || (application = GlobalConfig.context) == null || (resources = application.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null || !atomicBoolean.compareAndSet(false, true)) {
                return;
            }
            devicePixelRatio = displayMetrics.density;
        }

        public static String getClientContext() {
            int screenWidth;
            int screenHeight;
            TBClientContext tBClientContext = getInstance();
            IDeviceAdapter iDeviceAdapter = (IDeviceAdapter) WVAdapterManager.getInstance().getAdapter(IDeviceAdapter.class);
            if (iDeviceAdapter != null) {
                screenWidth = iDeviceAdapter.getScreenWidth();
                screenHeight = iDeviceAdapter.getScreenHeight();
            } else {
                screenWidth = 0;
                screenHeight = 0;
            }
            return "w=" + screenWidth + "&h=" + screenHeight + "&ls=" + (tBClientContext.isLandscape ? 1 : 0) + "&sh=" + (((double) tBClientContext.safeAreaHeight) / devicePixelRatio) + "&dpr=" + devicePixelRatio + "&dl=" + tBClientContext.deviceLevel;
        }

        public static TBClientContext getInstance() {
            Resources resources;
            TBClientContext tBClientContext = new TBClientContext();
            Application application = GlobalConfig.context;
            if (application != null && (resources = application.getResources()) != null) {
                int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                if (identifier > 0) {
                    tBClientContext.safeAreaHeight = resources.getDimensionPixelSize(identifier);
                }
                Configuration configuration = resources.getConfiguration();
                if (configuration != null) {
                    tBClientContext.isLandscape = configuration.orientation == 2;
                }
            }
            IAppPreferences appPreferences = ApmManager.getAppPreferences();
            if (appPreferences != null) {
                tBClientContext.deviceLevel = appPreferences.getInt("deviceLevel", -1) + 1;
            }
            return tBClientContext;
        }
    }
}
