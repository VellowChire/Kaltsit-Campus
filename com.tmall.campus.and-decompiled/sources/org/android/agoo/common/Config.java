package org.android.agoo.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.asp.APreferencesManager;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.OrangeAdapter;

/* JADX INFO: loaded from: classes8.dex */
public class Config {
    public static String DEVICETOKEN;
    public static String DEVICETOKENV2;
    public static String mAccsConfigTag;
    public static String mAgooAppkey;

    public static SharedPreferences getAgooPreferences(Context context) {
        return APreferencesManager.getSharedPreferences(context, "Agoo_AppStore", 4);
    }

    public static void setAgooAppKey(Context context, String str) {
        try {
        } catch (Throwable th) {
            ALog.m78455e("Config", "setAgooAppKey", th, new Object[0]);
        }
        if (TextUtils.isEmpty(str)) {
            ALog.m78456e("Config", "setAgooAppKey appkey null", new Object[0]);
            return;
        }
        mAgooAppkey = str;
        SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
        editorEdit.putString("agoo_app_key", str);
        editorEdit.apply();
        ALog.m78454d("Config", "setAgooAppKey", "appkey", str);
    }

    public static String getAgooAppKey(Context context) {
        String string = mAgooAppkey;
        try {
            string = getAgooPreferences(context).getString("agoo_app_key", mAgooAppkey);
        } catch (Throwable th) {
            ALog.m78455e("Config", "getAgooAppKey", th, new Object[0]);
        }
        if (TextUtils.isEmpty(string)) {
            ALog.m78456e("Config", "getAgooAppKey null!!", new Object[0]);
        }
        ALog.m78454d("Config", "getAgooAppKey", "appkey", string);
        return string;
    }

    public static String getAccsConfigTag(Context context) {
        if (TextUtils.isEmpty(mAccsConfigTag)) {
            return ACCSManager.getDefaultConfig(context);
        }
        return mAccsConfigTag;
    }

    public static void setReportTimes(Context context, int i) {
        try {
            SharedPreferences agooPreferences = getAgooPreferences(context);
            SharedPreferences.Editor editorEdit = agooPreferences.edit();
            editorEdit.putInt("agoo_UnReport_times", agooPreferences.getInt("agoo_UnReport_times", 0) + i);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static boolean isReportCacheMsg(Context context) {
        try {
            return getAgooPreferences(context).getInt("agoo_UnReport_times", 0) > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void clearReportTimes(Context context) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putInt("agoo_UnReport_times", 0);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static int getReportCacheMsg(Context context) {
        try {
            return getAgooPreferences(context).getInt("agoo_UnReport_times", 0);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void setClearTimes(Context context, long j) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putLong("agoo_clear_time", j);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static boolean isClearTime(Context context, long j) {
        try {
            long j2 = getAgooPreferences(context).getLong("agoo_clear_time", 0L);
            StringBuilder sb = new StringBuilder();
            sb.append("now=");
            sb.append(j);
            sb.append(",now - lastTime=");
            long j3 = j - j2;
            sb.append(j3);
            sb.append(",istrue=");
            sb.append(j3 > 86400000);
            ALog.m78454d("isClearTime", sb.toString(), new Object[0]);
            return j != 0 && j3 > 86400000;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void setDeviceToken(Context context, String str) {
        boolean zIsRegIdSwitchEnableAndValid = OrangeAdapter.isRegIdSwitchEnableAndValid(context);
        ALog.m78457i("Config", "setDeviceToken", "token", str, "isRegIdValid", Boolean.valueOf(zIsRegIdSwitchEnableAndValid));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (zIsRegIdSwitchEnableAndValid) {
            DEVICETOKENV2 = str;
        } else {
            DEVICETOKEN = str;
        }
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putString(zIsRegIdSwitchEnableAndValid ? "deviceIdV2" : "deviceId", str);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.m78455e("Config", "setDeviceToken", th, new Object[0]);
        }
    }

    public static String getDeviceToken(Context context) {
        boolean zIsRegIdSwitchEnableAndValid = OrangeAdapter.isRegIdSwitchEnableAndValid(context);
        String str = zIsRegIdSwitchEnableAndValid ? "deviceIdV2" : "deviceId";
        String string = zIsRegIdSwitchEnableAndValid ? DEVICETOKENV2 : DEVICETOKEN;
        try {
            string = getAgooPreferences(context).getString(str, string);
        } catch (Throwable th) {
            ALog.m78455e("Config", "getDeviceToken", th, new Object[0]);
        }
        ALog.m78457i("Config", "getDeviceToken", "token", string, "isRegIdValid", Boolean.valueOf(zIsRegIdSwitchEnableAndValid));
        return string;
    }

    public static String getPushAliasToken(Context context) {
        try {
            return getAgooPreferences(context).getString("app_push_user_token", "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void setPushAliasToken(Context context, String str) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            if (!TextUtils.isEmpty(str)) {
                editorEdit.putString("app_push_user_token", str);
            }
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }
}
