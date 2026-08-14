package com.ubix.ssp.p1504ad.p1509e.p1531v.p1548b0;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.b0.b */
/* JADX INFO: loaded from: classes7.dex */
final class C23310b {
    /* JADX INFO: renamed from: a */
    public static <T> ArrayList<T> m79955a(T... tArr) {
        if (tArr == null || tArr.length == 0) {
            return null;
        }
        ArrayList<T> arrayList = new ArrayList<>(tArr.length);
        for (T t : tArr) {
            arrayList.add(t);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79956a() {
        return Build.VERSION.SDK_INT >= 29;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79957a(Context context) {
        if (m79964d()) {
            return context.getPackageManager().canRequestPackageInstalls();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79958a(Context context, String str) {
        if (!m79962c()) {
            return true;
        }
        if ("android.permission.MANAGE_EXTERNAL_STORAGE".equals(str)) {
            return m79963c(context);
        }
        if ("android.permission.REQUEST_INSTALL_PACKAGES".equals(str)) {
            return m79957a(context);
        }
        if ("android.permission.SYSTEM_ALERT_WINDOW".equals(str)) {
            return m79965d(context);
        }
        if ("android.permission.WRITE_SETTINGS".equals(str)) {
            return m79961b(context);
        }
        if (!m79956a()) {
            if ("android.permission.ACCESS_BACKGROUND_LOCATION".equals(str)) {
                return context.checkSelfPermission(C12995g.f54646g) == 0;
            }
            if ("android.permission.ACTIVITY_RECOGNITION".equals(str)) {
                return context.checkSelfPermission("android.permission.BODY_SENSORS") == 0;
            }
            if ("android.permission.ACCESS_MEDIA_LOCATION".equals(str)) {
                return true;
            }
        }
        if (!m79966e() && "android.permission.ACCEPT_HANDOVER".equals(str)) {
            return true;
        }
        if (!m79964d()) {
            if ("android.permission.ANSWER_PHONE_CALLS".equals(str)) {
                return true;
            }
            if ("android.permission.READ_PHONE_NUMBERS".equals(str)) {
                return context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            }
        }
        return context.checkSelfPermission(str) == 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79959a(Context context, List<String> list) {
        if (!m79962c()) {
            return true;
        }
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!m79958a(context, it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m79960b() {
        return Build.VERSION.SDK_INT >= 30;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m79961b(Context context) {
        if (m79962c()) {
            return Settings.System.canWrite(context);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m79962c() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m79963c(Context context) {
        m79960b();
        return m79959a(context, m79955a("android.permission-group.STORAGE"));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m79964d() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m79965d(Context context) {
        if (m79962c()) {
            return Settings.canDrawOverlays(context);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m79966e() {
        return Build.VERSION.SDK_INT >= 28;
    }
}
