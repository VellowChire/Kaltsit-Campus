package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.p */
/* JADX INFO: compiled from: CommFun.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12692p {
    /* JADX INFO: renamed from: a */
    public static boolean m57140a() {
        int i = HwBuildEx.VERSION.EMUI_SDK_INT;
        HMSLog.m57334d("CommFun", "Emui Api Level:" + i);
        return i > 0;
    }

    /* JADX INFO: renamed from: b */
    public static long m57141b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.huawei.android.pushagent", 0).versionCode;
        } catch (Exception unused) {
            HMSLog.m57337e("CommFun", "get nc versionCode error");
            return -1L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m57142c(Context context) {
        return m57140a() && HwBuildEx.VERSION.EMUI_SDK_INT < 21 && m57141b(context) < 110001400;
    }

    /* JADX INFO: renamed from: a */
    public static String m57139a(Context context) {
        String str = context.createDeviceProtectedStorageContext().getDataDir() + "";
        if (TextUtils.isEmpty(str)) {
            HMSLog.m57337e("CommFun", "get storage root path of the current user failed.");
        }
        return str;
    }
}
