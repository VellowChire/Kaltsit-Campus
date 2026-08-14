package com.xiaomi.push;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.xiaomi.push.ev */
/* JADX INFO: loaded from: classes8.dex */
public enum EnumC24286ev {
    COMMAND_REGISTER("register"),
    COMMAND_UNREGISTER("unregister"),
    COMMAND_SET_ALIAS("set-alias"),
    COMMAND_UNSET_ALIAS("unset-alias"),
    COMMAND_SET_ACCOUNT("set-account"),
    COMMAND_UNSET_ACCOUNT("unset-account"),
    COMMAND_SUBSCRIBE_TOPIC("subscribe-topic"),
    COMMAND_UNSUBSCRIBE_TOPIC("unsubscibe-topic"),
    COMMAND_SET_ACCEPT_TIME("accept-time"),
    COMMAND_CHK_VDEVID("check-vdeviceid");


    /* JADX INFO: renamed from: a */
    public final String f76528a;

    EnumC24286ev(String str) {
        this.f76528a = str;
    }

    /* JADX INFO: renamed from: a */
    public static int m84772a(String str) {
        int iM84698a = -1;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        for (EnumC24286ev enumC24286ev : values()) {
            if (enumC24286ev.f76528a.equals(str)) {
                iM84698a = C24277ek.m84698a(enumC24286ev);
            }
        }
        return iM84698a;
    }
}
