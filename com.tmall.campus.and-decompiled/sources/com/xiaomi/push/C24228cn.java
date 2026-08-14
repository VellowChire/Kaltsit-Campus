package com.xiaomi.push;

import android.system.Os;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.io.File;

/* JADX INFO: renamed from: com.xiaomi.push.cn */
/* JADX INFO: loaded from: classes8.dex */
public class C24228cn {
    /* JADX INFO: renamed from: a */
    public static long m84306a(String str) {
        try {
            if (new File(str).exists()) {
                return Os.stat(str).st_size;
            }
            return 0L;
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            return 0L;
        }
    }
}
