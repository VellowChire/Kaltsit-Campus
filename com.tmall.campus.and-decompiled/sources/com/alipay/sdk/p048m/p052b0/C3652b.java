package com.alipay.sdk.p048m.p052b0;

import com.alipay.sdk.p048m.p092z.C3799a;
import java.io.File;

/* JADX INFO: renamed from: com.alipay.sdk.m.b0.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3652b {
    /* JADX INFO: renamed from: a */
    public static String m2466a(String str) {
        String strM2472a;
        try {
            strM2472a = C3656f.m2472a(str);
        } catch (Throwable unused) {
            strM2472a = "";
        }
        if (!C3799a.m3146a(strM2472a)) {
            return strM2472a;
        }
        return C3653c.m2467a(".SystemConfig" + File.separator + str);
    }
}
