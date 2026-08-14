package com.tmall.campus.logger;

import android.content.Context;
import android.os.Build;
import com.taobao.android.weex_framework.module.builtin.WXStorageModule;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DeviceInfo;
import com.tmall.campus.utils.ResourceUtils;
import com.tmall.campus.utils.StorageUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LogGlobalData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b3\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b8\u00109J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\"\u0010\u0017\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR\"\u0010\u001a\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\rR\"\u0010\u001d\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010\t\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\rR$\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\t\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\rR$\u0010#\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\t\u001a\u0004\b$\u0010\u000b\"\u0004\b%\u0010\rR$\u0010&\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\t\u001a\u0004\b'\u0010\u000b\"\u0004\b(\u0010\rR$\u0010)\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\t\u001a\u0004\b*\u0010\u000b\"\u0004\b+\u0010\rR$\u0010,\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\t\u001a\u0004\b-\u0010\u000b\"\u0004\b.\u0010\rR$\u0010/\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\t\u001a\u0004\b0\u0010\u000b\"\u0004\b1\u0010\rR$\u00102\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\t\u001a\u0004\b3\u0010\u000b\"\u0004\b4\u0010\rR$\u00105\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\t\u001a\u0004\b6\u0010\u000b\"\u0004\b7\u0010\r¨\u0006:"}, m86443d2 = {"Lcom/tmall/campus/logger/LogGlobalData;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "init", "(Landroid/content/Context;)V", "", "deviceModel", "Ljava/lang/String;", "getDeviceModel", "()Ljava/lang/String;", "setDeviceModel", "(Ljava/lang/String;)V", "deviceBrand", "getDeviceBrand", "setDeviceBrand", "osVersion", "getOsVersion", "setOsVersion", "romVersion", "getRomVersion", "setRomVersion", "appName", "getAppName", "setAppName", "appVersion", "getAppVersion", "setAppVersion", "utdid", "getUtdid", "setUtdid", "apkBuildTime", "getApkBuildTime", "setApkBuildTime", "ttid", "getTtid", "setTtid", "ram", "getRam", "setRam", WXStorageModule.NAME, "getStorage", "setStorage", "freeStorage", "getFreeStorage", "setFreeStorage", "nickname", "getNickname", "setNickname", "userid", "getUserid", "setUserid", "phone", "getPhone", "setPhone", "<init>", "()V", "campus_logger_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class LogGlobalData {

    @NotNull
    public static final LogGlobalData INSTANCE = new LogGlobalData();

    @Nullable
    public static String apkBuildTime;
    public static String appName;
    public static String appVersion;
    public static String deviceBrand;
    public static String deviceModel;

    @Nullable
    public static String freeStorage;

    @Nullable
    public static String nickname;
    public static String osVersion;

    @Nullable
    public static String phone;

    @Nullable
    public static String ram;
    public static String romVersion;

    @Nullable
    public static String storage;

    @Nullable
    public static String ttid;

    @Nullable
    public static String userid;
    public static String utdid;

    @NotNull
    public final String getDeviceModel() {
        String str = deviceModel;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceModel");
        return null;
    }

    public final void setDeviceModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        deviceModel = str;
    }

    @NotNull
    public final String getDeviceBrand() {
        String str = deviceBrand;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceBrand");
        return null;
    }

    public final void setDeviceBrand(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        deviceBrand = str;
    }

    @NotNull
    public final String getOsVersion() {
        String str = osVersion;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("osVersion");
        return null;
    }

    public final void setOsVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        osVersion = str;
    }

    @NotNull
    public final String getRomVersion() {
        String str = romVersion;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("romVersion");
        return null;
    }

    public final void setRomVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        romVersion = str;
    }

    @NotNull
    public final String getAppName() {
        String str = appName;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appName");
        return null;
    }

    public final void setAppName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        appName = str;
    }

    @NotNull
    public final String getAppVersion() {
        String str = appVersion;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersion");
        return null;
    }

    public final void setAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        appVersion = str;
    }

    @NotNull
    public final String getUtdid() {
        String str = utdid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("utdid");
        return null;
    }

    public final void setUtdid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        utdid = str;
    }

    @Nullable
    public final String getApkBuildTime() {
        return apkBuildTime;
    }

    @Nullable
    public final String getTtid() {
        return ttid;
    }

    @Nullable
    public final String getRam() {
        return ram;
    }

    @Nullable
    public final String getStorage() {
        return storage;
    }

    @Nullable
    public final String getFreeStorage() {
        return freeStorage;
    }

    @Nullable
    public final String getNickname() {
        return nickname;
    }

    public final void setNickname(@Nullable String str) {
        nickname = str;
    }

    @Nullable
    public final String getUserid() {
        return userid;
    }

    public final void setUserid(@Nullable String str) {
        userid = str;
    }

    @Nullable
    public final String getPhone() {
        return phone;
    }

    public final void setPhone(@Nullable String str) {
        phone = str;
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        setAppName(packageName);
        AppInfo appInfo = AppInfo.INSTANCE;
        setAppVersion(appInfo.getAppVersionName());
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        setOsVersion(RELEASE);
        String DISPLAY = Build.DISPLAY;
        Intrinsics.checkNotNullExpressionValue(DISPLAY, "DISPLAY");
        setRomVersion(DISPLAY);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        setDeviceModel(MODEL);
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        setDeviceBrand(BRAND);
        ttid = appInfo.getMTLChannelId();
        setUtdid(appInfo.getUtdid());
        apkBuildTime = ResourceUtils.INSTANCE.getConfig(context, "apkBuildTime");
        StringBuilder sb = new StringBuilder();
        DeviceInfo deviceInfo = DeviceInfo.INSTANCE;
        long j = 1073741824;
        sb.append(deviceInfo.getRom() / j);
        sb.append("GB");
        storage = sb.toString();
        ram = (deviceInfo.getRam() / j) + "GB";
        freeStorage = StorageUtils.INSTANCE.formatByteSize(deviceInfo.getFreeRom());
    }
}
