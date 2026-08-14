package com.ali.user.open.core.util;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.trace.SDKLogger;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceUtils {
    public static final String TAG = "ResourceUtils";

    public static String getString(Context context, String str) {
        Resources resources = KernelContext.resources;
        if (resources != null) {
            return resources.getString(getIdentifier(context, "string", str));
        }
        return context.getResources().getString(getIdentifier(context, "string", str));
    }

    public static String getString(String str) {
        return getString(KernelContext.getApplicationContext(), str);
    }

    public static int getIdentifier(Context context, String str, String str2) {
        String packageName;
        if (!TextUtils.isEmpty(KernelContext.packageName)) {
            packageName = KernelContext.packageName;
        } else {
            packageName = context.getPackageName();
        }
        SDKLogger.m1854i("resources", "resources = " + KernelContext.resources + " packageName = " + KernelContext.packageName);
        Resources resources = KernelContext.resources;
        if (resources != null) {
            return resources.getIdentifier(str2, str, packageName);
        }
        return context.getResources().getIdentifier(str2, str, packageName);
    }
}
