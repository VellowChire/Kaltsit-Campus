package com.alibaba.analytics.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.model.UTMCLogFields;
import com.alibaba.analytics.core.network.NetworkOperatorUtil;
import com.alibaba.analytics.core.network.NetworkUtil;
import com.p1580ut.device.UTDevice;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UTMCDevice {
    public static boolean mInitIsPad = false;
    public static boolean mIsPad = false;
    public static Map<String, String> s_deviceInfoMap;

    public static synchronized void updateUTMCDeviceNetworkStatus(Context context) {
        updateDeviceNetworkStatus(context, s_deviceInfoMap);
    }

    public static void updateDeviceNetworkStatus(Context context, Map<String, String> map) {
        if (context == null || map == null) {
            return;
        }
        Logger.m1865d("UTMCDevice", "updateDeviceNetworkStatus");
        try {
            String[] networkState = NetworkUtil.getNetworkState(context);
            map.put(LogField.ACCESS.toString(), networkState[0]);
            if (!networkState[0].equals("2G/3G")) {
                if (networkState[1].equals("5G")) {
                    map.put(LogField.ACCESS_SUBTYPE.toString(), "5G");
                } else {
                    map.put(LogField.ACCESS_SUBTYPE.toString(), "Unknown");
                }
            } else {
                map.put(LogField.ACCESS_SUBTYPE.toString(), networkState[1]);
            }
        } catch (Exception unused) {
            map.put(LogField.ACCESS.toString(), "Unknown");
            map.put(LogField.ACCESS_SUBTYPE.toString(), "Unknown");
        }
        map.put(LogField.CARRIER.toString(), NetworkOperatorUtil.getCurrentNetworkOperatorName());
    }

    public static synchronized Map<String, String> getDeviceInfo(Context context) {
        Map<String, String> map = s_deviceInfoMap;
        if (map != null) {
            return map;
        }
        if (context == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        try {
            try {
                map2.put(LogField.UTDID.toString(), UTDevice.getUtdid(context));
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            Log.e("", "utdid4all jar doesn't exist");
        }
        map2.put(LogField.IMEI.toString(), PhoneInfoUtils.getImei(context));
        map2.put(LogField.IMSI.toString(), PhoneInfoUtils.getImsi(context));
        map2.put(LogField.DEVICE_MODEL.toString(), Build.MODEL);
        map2.put(LogField.BRAND.toString(), Build.BRAND);
        map2.put(LogField.OSVERSION.toString(), Build.VERSION.RELEASE);
        map2.put(LogField.OS.toString(), "a");
        try {
            map2.put(LogField.APPVERSION.toString(), context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException unused3) {
            map2.put(LogField.APPVERSION.toString(), "Unknown");
        }
        if (isYunOSSystem()) {
            map2.put(LogField.OS.toString(), "y");
            String uuid = getUUID();
            if (!StringUtils.isEmpty(uuid)) {
                map2.put(UTMCLogFields.DEVICE_ID.toString(), uuid);
            }
            String property = System.getProperty("ro.yunos.version");
            if (!StringUtils.isEmpty(property)) {
                map2.put(LogField.OSVERSION.toString(), property);
            }
            String buildVersion = getBuildVersion();
            if (!StringUtils.isEmpty(buildVersion)) {
                map2.put(LogField.OSVERSION.toString(), buildVersion);
            }
        }
        if (isYunOSTvSystem()) {
            map2.put(LogField.OS.toString(), "a");
        }
        try {
            Configuration configuration = new Configuration();
            Settings.System.getConfiguration(context.getContentResolver(), configuration);
            if (configuration.locale != null) {
                map2.put(LogField.LANGUAGE.toString(), configuration.locale.toString());
            } else {
                map2.put(LogField.LANGUAGE.toString(), "Unknown");
            }
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            if (i2 > i) {
                map2.put(LogField.RESOLUTION.toString(), i2 + AtomString.ATOM__star_ + i);
            } else {
                map2.put(LogField.RESOLUTION.toString(), i + AtomString.ATOM__star_ + i2);
            }
        } catch (Exception unused4) {
            map2.put(LogField.RESOLUTION.toString(), "Unknown");
        }
        updateDeviceNetworkStatus(context, map2);
        s_deviceInfoMap = map2;
        return map2;
    }

    public static boolean isYunOSSystem() {
        if ((System.getProperty("java.vm.name") == null || !System.getProperty("java.vm.name").toLowerCase().contains("lemur")) && TextUtils.isEmpty(System.getProperty("ro.yunos.version")) && TextUtils.isEmpty(SystemProperties.get("ro.yunos.build.version"))) {
            return isYunOSTvSystem();
        }
        return true;
    }

    public static boolean isYunOSTvSystem() {
        return (TextUtils.isEmpty(SystemProperties.get("ro.yunos.product.chip")) && TextUtils.isEmpty(SystemProperties.get("ro.yunos.hardware"))) ? false : true;
    }

    public static String getUUID() {
        String str = SystemProperties.get("ro.aliyun.clouduuid");
        if (StringUtils.isEmpty(str)) {
            str = SystemProperties.get("ro.sys.aliyun.clouduuid");
        }
        return StringUtils.isEmpty(str) ? getYunOSTVUuid() : str;
    }

    public static String getYunOSTVUuid() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getBuildVersion() {
        try {
            Field declaredField = Build.class.getDeclaredField("YUNOS_BUILD_VERSION");
            if (declaredField == null) {
                return null;
            }
            declaredField.setAccessible(true);
            return (String) declaredField.get(new String());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean isPad(Context context) {
        if (mInitIsPad) {
            return mIsPad;
        }
        if (context == null) {
            return false;
        }
        boolean z = isPadByPhoneType(context) || isPadByScreen(context);
        mIsPad = z;
        mInitIsPad = true;
        return z;
    }

    public static boolean isPadByScreen(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isPadByPhoneType(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getPhoneType() == 0;
        } catch (Throwable unused) {
            return false;
        }
    }
}
