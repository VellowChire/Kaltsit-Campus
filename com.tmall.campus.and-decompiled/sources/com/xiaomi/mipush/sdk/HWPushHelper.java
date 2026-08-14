package com.xiaomi.mipush.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
public class HWPushHelper {

    /* JADX INFO: renamed from: a */
    public static boolean f75907a = false;

    public static boolean needConnect() {
        return f75907a;
    }

    public static void registerHuaWeiAssemblePush(Context context) {
        AbstractPushManager abstractPushManagerM83960a = C24142f.m83957a(context).m83960a(EnumC24141e.ASSEMBLE_PUSH_HUAWEI);
        if (abstractPushManagerM83960a != null) {
            abstractPushManagerM83960a.register();
        }
    }

    public static synchronized void setConnectTime(Context context) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_connect_time", System.currentTimeMillis()).commit();
    }

    public static synchronized boolean shouldTryConnect(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_connect_time", -1L)) > 5000;
    }
}
