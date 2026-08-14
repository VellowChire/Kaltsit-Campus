package com.xiaomi.push;

import android.util.Log;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24296fe;

/* JADX INFO: renamed from: com.xiaomi.push.fb */
/* JADX INFO: loaded from: classes8.dex */
public class C24293fb {

    /* JADX INFO: renamed from: a */
    public static final boolean f76629a = Log.isLoggable("BCompressed", 3);

    /* JADX INFO: renamed from: a */
    public static byte[] m84842a(C24292fa c24292fa, byte[] bArr) {
        try {
            byte[] bArrM84860a = C24296fe.a.m84860a(bArr);
            if (f76629a) {
                AbstractC24090b.m83711a("BCompressed", "decompress " + bArr.length + " to " + bArrM84860a.length + " for " + c24292fa);
                if (c24292fa.f76624a == 1) {
                    AbstractC24090b.m83711a("BCompressed", "decompress not support upStream");
                }
            }
            return bArrM84860a;
        } catch (Exception e) {
            AbstractC24090b.m83711a("BCompressed", "decompress error " + e);
            return bArr;
        }
    }
}
