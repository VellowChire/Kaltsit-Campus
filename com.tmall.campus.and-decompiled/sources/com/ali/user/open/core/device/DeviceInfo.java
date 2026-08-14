package com.ali.user.open.core.device;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.ReflectionUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceInfo {
    private static DeviceInfo INSTANCE = null;
    private static final String TAG = "DeviceInfo";
    public static String deviceId;

    public static void init(Context context) {
        if (TextUtils.isEmpty(deviceId)) {
            initDeviceId(context);
        }
    }

    public static synchronized DeviceInfo getInstance() {
        try {
            if (INSTANCE == null) {
                INSTANCE = new DeviceInfo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    private static void initDeviceId(final Context context) {
        Class<?> clsLoadClassQuietly = ReflectionUtils.loadClassQuietly("com.ta.utdid2.device.UTDevice");
        String str = null;
        if (clsLoadClassQuietly != null) {
            try {
                Object objInvoke = clsLoadClassQuietly.getMethod("getUtdid", Context.class).invoke(null, context);
                if (objInvoke == null) {
                    SDKLogger.m1852e(TAG, "get utdid null");
                } else {
                    str = (String) objInvoke;
                }
            } catch (Exception unused) {
                SDKLogger.m1852e(TAG, "get utdid error");
            }
        }
        if (str == null) {
            KernelContext.executorService.postTask(new Runnable() { // from class: com.ali.user.open.core.device.DeviceInfo.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DeviceInfo.deviceId = context.getSharedPreferences("auth_sdk_device", 0).getString("deviceId", "");
                        SDKLogger.m1852e(DeviceInfo.TAG, "DeviceInfo.deviceId = " + DeviceInfo.deviceId);
                    } catch (Throwable unused2) {
                    }
                }
            });
            return;
        }
        deviceId = str;
        SDKLogger.m1852e(TAG, "utdid = " + str);
        KernelContext.executorService.postTask(new Runnable() { // from class: com.ali.user.open.core.device.DeviceInfo.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SharedPreferences.Editor editorEdit = context.getSharedPreferences("auth_sdk_device", 0).edit();
                    editorEdit.putString("deviceId", DeviceInfo.deviceId);
                    editorEdit.apply();
                } catch (Throwable unused2) {
                }
            }
        });
    }

    public static String getLocale(Context context) {
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        return locale.getLanguage() + "_" + locale.getCountry();
    }
}
