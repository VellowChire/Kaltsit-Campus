package com.huawei.hms.aaid.init;

import android.content.Context;
import android.content.pm.PackageManager;
import com.huawei.hms.opendevice.C12685i;
import com.huawei.hms.opendevice.RunnableC12682f;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class AutoInitHelper {
    public static void doAutoInit(Context context) {
        try {
            if (isAutoInitEnabled(context)) {
                HMSLog.m57339i("AutoInit", "Push init start");
                new Thread(new RunnableC12682f(context)).start();
            }
        } catch (Exception e) {
            HMSLog.m57338e("AutoInit", "Push init failed", e);
        }
    }

    public static boolean isAutoInitEnabled(Context context) {
        C12685i c12685iM57107a = C12685i.m57107a(context);
        if (c12685iM57107a.containsKey("push_kit_auto_init_enabled")) {
            return c12685iM57107a.getBoolean("push_kit_auto_init_enabled");
        }
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("push_kit_auto_init_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static void setAutoInitEnabled(Context context, boolean z) {
        C12685i c12685iM57107a = C12685i.m57107a(context);
        boolean z2 = c12685iM57107a.getBoolean("push_kit_auto_init_enabled");
        c12685iM57107a.saveBoolean("push_kit_auto_init_enabled", z);
        if (!z || z2) {
            return;
        }
        doAutoInit(context);
    }
}
