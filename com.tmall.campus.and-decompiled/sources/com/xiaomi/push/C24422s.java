package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: renamed from: com.xiaomi.push.s */
/* JADX INFO: loaded from: classes8.dex */
public class C24422s {
    /* JADX INFO: renamed from: a */
    public static String m85874a(String str, String str2) {
        try {
            return (String) C24526t.m86352a(null, "android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            AbstractC24090b.m83710a("SystemProperties.get: " + e);
            return str2;
        }
    }
}
