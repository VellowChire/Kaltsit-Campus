package com.huawei.hms.framework.network.grs.p854d;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.Locale;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.d.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12597a {
    /* JADX INFO: renamed from: a */
    public static String m56635a() {
        return "4.0.20.301";
    }

    /* JADX INFO: renamed from: a */
    public static String m56636a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            Logger.m56462w("AgentUtil", "", e);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m56637a(Context context, String str, String str2) {
        if (context == null) {
            return String.format(Locale.ROOT, str + "/%s", m56635a());
        }
        String packageName = context.getPackageName();
        String strM56636a = m56636a(context);
        String str3 = Build.VERSION.RELEASE;
        String str4 = Build.MODEL;
        Locale locale = Locale.ROOT;
        String str5 = "%s/%s (Linux; Android %s; %s) " + str + "/%s %s";
        Object[] objArr = new Object[6];
        objArr[0] = packageName;
        objArr[1] = strM56636a;
        objArr[2] = str3;
        objArr[3] = str4;
        objArr[4] = m56635a();
        if (TextUtils.isEmpty(str2)) {
            str2 = "no_service_name";
        }
        objArr[5] = str2;
        return String.format(locale, str5, objArr);
    }

    /* JADX INFO: renamed from: b */
    public static String m56638b(Context context, String str, String str2) {
        return m56637a(context, str, str2);
    }
}
