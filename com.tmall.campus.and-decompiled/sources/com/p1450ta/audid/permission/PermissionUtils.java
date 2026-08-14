package com.p1450ta.audid.permission;

import android.content.Context;
import android.os.Binder;

/* JADX INFO: loaded from: classes6.dex */
public class PermissionUtils {
    public static boolean checkStoragePermissionGranted(Context context) {
        try {
            return selfPermissionGranted(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean selfPermissionGranted(Context context, String str) {
        return context != null && context.checkPermission(str, Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }
}
