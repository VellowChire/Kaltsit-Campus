package com.smartdigimkt.p1437y;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.smartdigimkt.y.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19207b {
    /* JADX INFO: renamed from: a */
    public static boolean m78169a(String str) {
        try {
            String str2 = Build.MANUFACTURER;
            String str3 = Build.FINGERPRINT;
            String str4 = Build.BRAND;
            if (!TextUtils.isEmpty(str4) && str4.toLowerCase().contains(str)) {
                return true;
            }
            if (!TextUtils.isEmpty(str2) && str2.toLowerCase().contains(str)) {
                return true;
            }
            if (TextUtils.isEmpty(str3)) {
                return false;
            }
            return str3.toLowerCase().contains(str);
        } catch (Throwable unused) {
            return false;
        }
    }
}
