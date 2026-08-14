package p007cj.mobile.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import com.taobao.android.weex_framework.util.AtomString;
import p007cj.mobile.p010ad.WangMSDK;
import p007cj.mobile.p015wm.appsdkdex.WMAdSdk;

/* JADX INFO: loaded from: classes.dex */
public class PhoneUtils {
    public static int appVersionCode = -1;
    public static String appVersionName = "";
    public static String brand = "";
    public static String deviceId = "";
    public static String model = "";
    public static String osVer = "";

    public static String createRandom() {
        String str = System.currentTimeMillis() + "";
        for (int i = 0; i < 10; i++) {
            str = str + ((char) ((Math.random() * 26.0d) + 97.0d));
        }
        return str;
    }

    public static String getAndroidId(Context context) {
        String str = "";
        if (!"".equals(Common.androidId)) {
            return Common.androidId;
        }
        try {
            if (SPUtils.getString(context, "and_id").equals("")) {
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                setAndroidId(context, string);
                return string;
            }
            char[] charArray = SPUtils.getString(context, "and_id").toCharArray();
            for (int i = 0; i < charArray.length; i++) {
                if (i % 2 == 0) {
                    str = str + charArray[i];
                }
            }
            Common.androidId = str;
            return str;
        } catch (Exception unused) {
            Common.androidId = "f0f0f0f0f0f0";
            return "f0f0f0f0f0f0";
        }
    }

    public static int getAppVersionCode(Context context) {
        if (appVersionCode == -1) {
            if (context != null) {
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
                    if (packageInfo != null) {
                        appVersionCode = packageInfo.versionCode;
                    } else {
                        appVersionCode = 0;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    appVersionCode = 0;
                }
            } else {
                appVersionCode = -1;
            }
        }
        return appVersionCode;
    }

    public static String getAppVersionName(Context context) {
        String str = appVersionName;
        if (str == null || str.equals("")) {
            if (context != null) {
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
                    if (packageInfo != null) {
                        appVersionName = packageInfo.versionName;
                    } else {
                        appVersionName = "unknown";
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    appVersionName = "unknown";
                }
            } else {
                appVersionName = "context=null";
            }
        }
        return appVersionName;
    }

    public static String getBrand() {
        String str = brand;
        if (str == null || str.equals("")) {
            try {
                brand = Build.BRAND;
            } catch (Exception unused) {
                brand = "unknown";
            }
        }
        return brand;
    }

    public static String getDeviceId(Context context) {
        if (!deviceId.equals("")) {
            return deviceId;
        }
        if (context == null) {
            return "0000-0000-0000-0000";
        }
        if (SPUtils.getString(context, AtomString.ATOM_EXT_random).equals("")) {
            String strCreateRandom = createRandom();
            deviceId = strCreateRandom;
            SPUtils.putString(context, AtomString.ATOM_EXT_random, strCreateRandom);
        } else {
            deviceId = SPUtils.getString(context, AtomString.ATOM_EXT_random);
        }
        return deviceId;
    }

    public static String getImei(Context context) {
        String str = Common.imei;
        if (str == null || str.equals("")) {
            Common.imei = SPUtils.getString(context, "imei");
        }
        return Common.imei;
    }

    public static String getModel() {
        String str = model;
        if (str != null && str.equals("")) {
            try {
                model = Build.MODEL;
            } catch (Exception unused) {
                model = "unknown";
            }
        }
        return model;
    }

    public static String getOaid(Context context) {
        String str = Common.oaid;
        if (str == null || str.equals("")) {
            Common.oaid = SPUtils.getString(context, "oaid");
        }
        String str2 = Common.oaid;
        if (str2 != null && !str2.equals("")) {
            return Common.oaid;
        }
        if (Common.isCanGetOaid) {
            try {
                boolean z = WMAdSdk.dexq;
                String oaid = new WangMSDK().getOaid(context);
                if (oaid != null && !oaid.equals("")) {
                    Common.oaid = oaid;
                    setOaid(context, oaid);
                }
            } catch (Exception unused) {
            }
        }
        return Common.oaid;
    }

    public static String getOsVer() {
        String str = osVer;
        if (str == null || str.equals("")) {
            try {
                osVer = Build.VERSION.RELEASE;
            } catch (Exception unused) {
                osVer = "unknown";
            }
        }
        return osVer;
    }

    public static void setAndroidId(Context context, String str) {
        Common.androidId = str;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            stringBuffer.append(str.charAt(i));
            stringBuffer.append(str.charAt(i));
        }
        SPUtils.putString(context, "and_id", stringBuffer.toString());
    }

    public static void setImei(Context context, String str) {
        SPUtils.putString(context, "imei", str);
    }

    public static void setOaid(Context context, String str) {
        SPUtils.putString(context, "oaid", str);
        SPUtils.putString(context, "cj-oaid", str);
    }
}
