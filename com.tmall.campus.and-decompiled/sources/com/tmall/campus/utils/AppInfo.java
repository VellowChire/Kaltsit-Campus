package com.tmall.campus.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.taobao.windvane.config.EnvEnum;
import android.util.Log;
import com.p1450ta.utdid2.device.UTDevice;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.staticdatastore.IStaticDataStoreComponent;
import com.tmall.campus.utils.lifecycle.AppLifecycleObserver;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mtopsdk.security.util.SignConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0007J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0007J\r\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0007J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0019\u0010\u0007J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u0007J\r\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u0007J\r\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u0007J\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u0007J\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\nJ\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\nJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0005¢\u0006\u0004\b#\u0010\u0007J\u0019\u0010%\u001a\u0004\u0018\u00010\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0005¢\u0006\u0004\b'\u0010\u0007J\r\u0010(\u001a\u00020\u0005¢\u0006\u0004\b(\u0010\u0007J\r\u0010)\u001a\u00020\u0005¢\u0006\u0004\b)\u0010\u0007J\u0015\u0010+\u001a\u00020 2\u0006\u0010*\u001a\u00020\u0005¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020 ¢\u0006\u0004\b-\u0010\"J\r\u0010.\u001a\u00020 ¢\u0006\u0004\b.\u0010\"J\u000f\u0010/\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b/\u0010\u0007J\r\u00100\u001a\u00020 ¢\u0006\u0004\b0\u0010\"J\r\u00101\u001a\u00020 ¢\u0006\u0004\b1\u0010\"J\r\u00102\u001a\u00020\u0005¢\u0006\u0004\b2\u0010\u0007J\r\u00103\u001a\u00020 ¢\u0006\u0004\b3\u0010\"J\r\u00104\u001a\u00020 ¢\u0006\u0004\b4\u0010\"J\r\u00105\u001a\u00020 ¢\u0006\u0004\b5\u0010\"J\r\u00106\u001a\u00020 ¢\u0006\u0004\b6\u0010\"R\u0016\u00107\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u00100\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010>R$\u0010C\u001a\u00020 2\u0006\u0010?\u001a\u00020 8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010\"\"\u0004\bA\u0010B¨\u0006F"}, m86443d2 = {"Lcom/tmall/campus/utils/AppInfo;", "", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "", "getTTID", "()Ljava/lang/String;", "", "getDebugEnv", "()I", "index", "getAppKeyByIndex", "(I)Ljava/lang/String;", "Landroid/app/Application;", "app", "", "setAppContext", "(Landroid/app/Application;)V", "initBaseComponent", "getUCH5AppBid", "getApplication", "()Landroid/app/Application;", "getAppName", "getVersionName", "getMTLChannelId", "getGroup", "getUtdid", "getMTLBuildId", "getAppVersionName", "getAppIcon", "getEnv", "", TLogEventConst.PARAM_IS_DEBUG, "()Z", "getAppKey", "name", "getExtraData", "(Ljava/lang/String;)Ljava/lang/String;", "getAPPTag", "getUcSdkAppDebugKey", "getUcSdkAppReleaseKey", "className", "isClassExist", "(Ljava/lang/String;)Z", "isTBStatusEnable", "isInnerAshEnable", "getF2EDebugUrl", "isFirstLaunch", "isMainProcess", "getCurrentProcessName", "isPreview", "isDraft", "isMainPopupIgnoreRead", "isAllowCodeScreenshot", "appContext", "Landroid/content/Context;", "ttid", "Ljava/lang/String;", "Lcom/taobao/wireless/security/sdk/staticdatastore/IStaticDataStoreComponent;", "dataStoreComponent", "Lcom/taobao/wireless/security/sdk/staticdatastore/IStaticDataStoreComponent;", "Ljava/lang/Boolean;", "enable", "getOnlineDevEnable", "setOnlineDevEnable", "(Z)V", "onlineDevEnable", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAppInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppInfo.kt\ncom/tmall/campus/utils/AppInfo\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,311:1\n39#2,12:312\n*S KotlinDebug\n*F\n+ 1 AppInfo.kt\ncom/tmall/campus/utils/AppInfo\n*L\n51#1:312,12\n*E\n"})
public final class AppInfo {

    @NotNull
    public static final AppInfo INSTANCE = new AppInfo();
    public static Context appContext;
    public static IStaticDataStoreComponent dataStoreComponent;

    @Nullable
    public static volatile Boolean isFirstLaunch;

    @Nullable
    public static String ttid;

    public final boolean getOnlineDevEnable() {
        if (isDebug()) {
            return true;
        }
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("debug_tools", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getBoolean("online_dev_mode", false);
    }

    public final void setOnlineDevEnable(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("debug_tools", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putBoolean("online_dev_mode", z);
        editor.apply();
    }

    public final void setAppContext(@NotNull Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        appContext = app;
    }

    public final void initBaseComponent(@NotNull Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        IStaticDataStoreComponent staticDataStoreComp = SecurityGuardManager.getInstance(app).getStaticDataStoreComp();
        Intrinsics.checkNotNullExpressionValue(staticDataStoreComp, "getStaticDataStoreComp(...)");
        dataStoreComponent = staticDataStoreComp;
        app.registerActivityLifecycleCallbacks(AppLifecycleObserver.INSTANCE);
    }

    @JvmStatic
    @NotNull
    public static final Context getAppContext() {
        Context context = appContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appContext");
        return null;
    }

    @NotNull
    public final String getUCH5AppBid() {
        return "sk95qzw4-7zretirc";
    }

    @NotNull
    public final Application getApplication() {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        return (Application) context;
    }

    @NotNull
    public final String getAppName() {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R$string.app_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String getVersionName() {
        try {
            Context context = appContext;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            PackageManager packageManager = context.getPackageManager();
            Context context3 = appContext;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
            } else {
                context2 = context3;
            }
            String str = packageManager.getPackageInfo(context2.getPackageName(), 0).versionName;
            return str == null ? "unknown" : str;
        } catch (Exception unused) {
            return "unknown";
        }
    }

    @Nullable
    public final String getMTLChannelId() {
        try {
            ResourceUtils resourceUtils = ResourceUtils.INSTANCE;
            Context context = appContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            int stringResId = resourceUtils.getStringResId(context, "ttid");
            if (stringResId <= 0) {
                return null;
            }
            Context context2 = appContext;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context2 = null;
            }
            return context2.getString(stringResId);
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final String getGroup() {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R$string.config_group);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    @NotNull
    public static final synchronized String getTTID() {
        String str;
        try {
            String str2 = ttid;
            if (str2 == null || str2.length() == 0) {
                Context context = appContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    context = null;
                }
                String string = context.getString(R$string.config_group);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                AppInfo appInfo = INSTANCE;
                ttid = appInfo.getMTLChannelId() + DinamicTokenizer.TokenDLR + string + '_' + appInfo.getVersionName();
            }
            str = ttid;
            Intrinsics.checkNotNull(str);
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    @NotNull
    public final synchronized String getUtdid() {
        String utdid;
        try {
            Context context = appContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            utdid = UTDevice.getUtdid(context);
            Intrinsics.checkNotNullExpressionValue(utdid, "getUtdid(...)");
        } catch (Throwable th) {
            throw th;
        }
        return utdid;
    }

    @NotNull
    public final String getMTLBuildId() {
        String string;
        try {
            ResourceUtils resourceUtils = ResourceUtils.INSTANCE;
            Context context = appContext;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            int stringResId = resourceUtils.getStringResId(context, "build_id");
            if (stringResId <= 0) {
                string = "";
            } else {
                Context context3 = appContext;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                } else {
                    context2 = context3;
                }
                string = context2.getString(stringResId);
            }
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    public final String getAppVersionName() {
        PackageInfo packageInfo;
        Context context = appContext;
        String str = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        PackageManager packageManager = context.getPackageManager();
        Context context2 = appContext;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context2 = null;
        }
        String packageName = context2.getPackageName();
        if (packageManager != null && (packageInfo = packageManager.getPackageInfo(packageName, 0)) != null) {
            str = packageInfo.versionName;
        }
        return str == null ? "" : str;
    }

    public final int getAppIcon() throws PackageManager.NameNotFoundException {
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        PackageManager packageManager = context.getPackageManager();
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context2.getPackageName(), 0);
        if (applicationInfo != null) {
            return applicationInfo.icon;
        }
        return 0;
    }

    public final int getDebugEnv() {
        if (!isClassExist("com.tmall.campus.debugtools.DebugInitTask")) {
            return EnvEnum.ONLINE.getKey();
        }
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("debug_tools", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getInt(SignConstants.MIDDLE_PARAM_ENV, EnvEnum.PRE.getKey());
    }

    public final int getEnv() {
        if (isDebug()) {
            return getDebugEnv();
        }
        return 0;
    }

    public final boolean isDebug() {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    @NotNull
    public final String getAppKey() {
        return getAppKeyByIndex(getEnv());
    }

    public final String getAppKeyByIndex(int index) {
        IStaticDataStoreComponent iStaticDataStoreComponent = dataStoreComponent;
        if (iStaticDataStoreComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataStoreComponent");
            iStaticDataStoreComponent = null;
        }
        String appKeyByIndex = iStaticDataStoreComponent.getAppKeyByIndex(index);
        Intrinsics.checkNotNullExpressionValue(appKeyByIndex, "getAppKeyByIndex(...)");
        return appKeyByIndex;
    }

    @Nullable
    public final String getExtraData(@Nullable String name) {
        IStaticDataStoreComponent iStaticDataStoreComponent = dataStoreComponent;
        if (iStaticDataStoreComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataStoreComponent");
            iStaticDataStoreComponent = null;
        }
        return iStaticDataStoreComponent.getExtraData(name);
    }

    @NotNull
    public final String getAPPTag() {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R$string.config_appTag);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String getUcSdkAppDebugKey() {
        IStaticDataStoreComponent iStaticDataStoreComponent = dataStoreComponent;
        if (iStaticDataStoreComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataStoreComponent");
            iStaticDataStoreComponent = null;
        }
        String extraData = iStaticDataStoreComponent.getExtraData("uc_debug_key");
        Intrinsics.checkNotNullExpressionValue(extraData, "getExtraData(...)");
        return extraData;
    }

    @NotNull
    public final String getUcSdkAppReleaseKey() {
        IStaticDataStoreComponent iStaticDataStoreComponent = dataStoreComponent;
        if (iStaticDataStoreComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataStoreComponent");
            iStaticDataStoreComponent = null;
        }
        String extraData = iStaticDataStoreComponent.getExtraData("uc_release_key");
        Intrinsics.checkNotNullExpressionValue(extraData, "getExtraData(...)");
        return extraData;
    }

    public final boolean isClassExist(@NotNull String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final boolean isTBStatusEnable() {
        if (!isDebug()) {
            return true;
        }
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("debug_tools", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getBoolean("switch_enable_tb_status", true);
    }

    public final boolean isInnerAshEnable() {
        if (!isDebug()) {
            return true;
        }
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("debug_tools", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getBoolean("switch_enable_inner_ash", true);
    }

    @Nullable
    public final String getF2EDebugUrl() {
        if (!isDebug()) {
            return null;
        }
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("debug_tools", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getString("f2e_debug_url", null);
    }

    public final boolean isFirstLaunch() {
        if (isFirstLaunch == null) {
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            isFirstLaunch = (Boolean) kVPreferences.get("isFirstLaunch", Boolean.TRUE);
            kVPreferences.put("isFirstLaunch", Boolean.FALSE);
        }
        Boolean bool = isFirstLaunch;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public final boolean isMainProcess() {
        StringBuilder sb = new StringBuilder();
        sb.append("isMainProcess: ");
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        sb.append(context.getPackageName());
        sb.append(' ');
        sb.append(getCurrentProcessName());
        Log.d("APPINFO", sb.toString());
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return Intrinsics.areEqual(context2.getPackageName(), getCurrentProcessName());
    }

    @NotNull
    public final String getCurrentProcessName() {
        int iMyPid = Process.myPid();
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        String processName = "";
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) systemService).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                processName = runningAppProcessInfo.processName;
                Intrinsics.checkNotNullExpressionValue(processName, "processName");
            }
        }
        return processName;
    }

    public final boolean isPreview() {
        if (!isDebug()) {
            return false;
        }
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("debug_tools", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getBoolean("switch_main_preview", false);
    }

    public final boolean isDraft() {
        if (!isDebug()) {
            return false;
        }
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("debug_tools", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getBoolean("switch_main_draft", false);
    }

    public final boolean isMainPopupIgnoreRead() {
        if (!isDebug()) {
            return false;
        }
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("debug_tools", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getBoolean("switch_main_ignore_read", false);
    }

    public final boolean isAllowCodeScreenshot() {
        if (!isDebug()) {
            return false;
        }
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("debug_tools", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getBoolean("switch_allow_code_screenshot", false);
    }
}
