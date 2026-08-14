package com.taobao.accs.utl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.taobao.accs.asp.APreferencesManager;
import com.taobao.accs.client.AccsConfig;
import com.taobao.accs.common.Constants;
import org.android.agoo.common.Config;

/* JADX INFO: loaded from: classes6.dex */
public class Utils {
    public static final String SP_AGOO_BIND_FILE_NAME = "AGOO_BIND";
    private static final String TAG = "Utils";
    private static final byte[] mLock = new byte[0];
    static int mode = -1;
    private static int targetSdkVersion = -1;

    public static boolean isTarget26(Context context) {
        if (context == null) {
            return false;
        }
        if (targetSdkVersion == -1) {
            targetSdkVersion = context.getApplicationInfo().targetSdkVersion;
        }
        return targetSdkVersion >= 26;
    }

    public static void setMode(Context context, int i) {
        try {
            synchronized (mLock) {
                mode = i;
                SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putInt(Constants.SP_KEY_DEBUG_MODE, i);
                editorEdit.apply();
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "setMode", th, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int getMode(Context context) {
        Context context2;
        int i;
        int i2 = mode;
        if (i2 != -1) {
            return i2;
        }
        try {
        } catch (Throwable th) {
            th = th;
            context2 = null;
        }
        try {
            synchronized (mLock) {
                try {
                    i = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getInt(Constants.SP_KEY_DEBUG_MODE, 0);
                    return i;
                } catch (Throwable th2) {
                    th = th2;
                    context2 = null;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        ALog.m78455e(TAG, "getMode", th, new Object[0]);
                        i = context2;
                        return i;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            context2 = context;
        }
    }

    public static void clearAllSharePreferences(Context context) {
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
                editorEdit.clear();
                editorEdit.apply();
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "clearAllSharePreferences", th, new Object[0]);
        }
    }

    public static void killService(Context context) {
        try {
            UtilityImpl.killService(context);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "killService", th, new Object[0]);
        }
    }

    public static boolean isMainProcess(Context context) {
        boolean zIsMainProcess;
        try {
            zIsMainProcess = UtilityImpl.isMainProcess(context);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "killservice", th, new Object[0]);
            th.printStackTrace();
            zIsMainProcess = true;
        }
        ALog.m78457i(TAG, "isMainProcess", "result", Boolean.valueOf(zIsMainProcess));
        return zIsMainProcess;
    }

    public static void setAgooAppkey(Context context, String str) {
        try {
            Config.setAgooAppKey(context, str);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "setAgooAppkey", th, new Object[0]);
            th.printStackTrace();
        }
    }

    @Deprecated
    public static void initConfig() {
        try {
            AccsConfig.build();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "initConfig", th, new Object[0]);
            th.printStackTrace();
        }
    }

    public static void setSpValue(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            ALog.m78456e(TAG, "setSpValue null", new Object[0]);
            return;
        }
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putString(str, str2);
                editorEdit.apply();
            }
            ALog.m78457i(TAG, "setSpValue", "key", str, "value", str2);
        } catch (Exception e) {
            ALog.m78455e(TAG, "setSpValue fail", e, new Object[0]);
        }
    }

    public static String getSpValue(Context context, String str, String str2) {
        String string = null;
        try {
            synchronized (mLock) {
                string = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getString(str, null);
            }
            ALog.m78457i(TAG, "getSpValue", "value", string);
            if (TextUtils.isEmpty(string)) {
                ALog.m78456e(TAG, "getSpValue use default!", new Object[0]);
                return str2;
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getSpValue fail", th, new Object[0]);
        }
        return string;
    }

    public static void clearAgooBindCache(Context context) {
        try {
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, SP_AGOO_BIND_FILE_NAME, 0).edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Exception e) {
            ALog.m78455e(TAG, "clearAgooBindCache", e, new Object[0]);
        }
    }

    public static Bundle getMetaInfo(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData;
            }
            return null;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getMetaInfo", th, new Object[0]);
            return null;
        }
    }

    public static boolean equals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
