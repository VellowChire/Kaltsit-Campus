package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.C24204bn;

/* JADX INFO: renamed from: com.xiaomi.push.service.au */
/* JADX INFO: loaded from: classes8.dex */
public class C24460au {

    /* JADX INFO: renamed from: a */
    public static long f77938a = 0;

    /* JADX INFO: renamed from: a */
    public static String f77939a = "";

    /* JADX INFO: renamed from: a */
    public static String m86117a() {
        if (TextUtils.isEmpty(f77939a)) {
            f77939a = C24204bn.m84193a(4);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f77939a);
        long j = f77938a;
        f77938a = 1 + j;
        sb.append(j);
        return sb.toString();
    }
}
