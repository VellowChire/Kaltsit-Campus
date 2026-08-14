package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: renamed from: com.huawei.hms.hatool.p0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12655p0 {
    /* JADX INFO: renamed from: a */
    public static boolean m56958a(Context context) {
        return System.currentTimeMillis() - C12630g0.m56799a(context, "Privacy_MY", "flashKeyTime", -1L) > 43200000;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56959a(Context context, String str) {
        if (context == null) {
            return true;
        }
        if (context.checkSelfPermission(str) == 0) {
            return false;
        }
        C12672y.m57060f("hmsSdk", "not have read phone permission!");
        return true;
    }

    @SuppressLint({"DefaultLocale"})
    /* JADX INFO: renamed from: a */
    public static boolean m56960a(Context context, String str, int i) {
        String str2 = C12630g0.m56806c(context, str) + ".xml";
        long length = new File(context.getFilesDir(), "../shared_prefs/" + str2).length();
        if (length <= i) {
            return false;
        }
        C12672y.m57055c("hmsSdk", String.format("reach local file limited size - file len: %d limitedSize: %d", Long.valueOf(length), Integer.valueOf(i)));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56961a(String str, long j, long j2) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return j - Long.parseLong(str) > j2;
        } catch (NumberFormatException unused) {
            C12672y.m57060f("hmsSdk", "isTimeExpired(): Data type conversion error : number format !");
            return true;
        }
    }
}
