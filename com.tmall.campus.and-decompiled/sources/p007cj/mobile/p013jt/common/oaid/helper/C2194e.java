package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import p007cj.mobile.p013jt.common.utils.C2353v0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2194e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2193d f3092a;

    public C2194e(InterfaceC2193d interfaceC2193d) {
        this.f3092a = interfaceC2193d;
    }

    /* JADX INFO: renamed from: a */
    public final void m1384a(Context context) {
        String string;
        String upperCase = Build.MANUFACTURER.toUpperCase().toUpperCase();
        if ("ASUS".equals(upperCase) || "HUAWEI".equals(upperCase)) {
            m1385a(context, upperCase);
        } else if ("LENOVO".equals(upperCase) || "MOTOLORA".equals(upperCase)) {
            new C2198i(context).m1388a(this.f3092a);
        } else if ("MEIZU".equals(upperCase)) {
            C2199j c2199j = new C2199j(context);
            InterfaceC2193d interfaceC2193d = this.f3092a;
            try {
                c2199j.f3101a.getPackageManager().getPackageInfo("com.meizu.flyme.openidsdk", 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                Cursor cursorQuery = c2199j.f3101a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
                if (cursorQuery == null || cursorQuery.isClosed()) {
                    Log.d("MEIZU :", "oaid null");
                    string = null;
                } else {
                    cursorQuery.moveToFirst();
                    int columnIndex = cursorQuery.getColumnIndex("value");
                    string = columnIndex > 0 ? cursorQuery.getString(columnIndex) : null;
                    int columnIndex2 = cursorQuery.getColumnIndex("code");
                    if (columnIndex2 > 0) {
                        cursorQuery.getInt(columnIndex2);
                    }
                    int columnIndex3 = cursorQuery.getColumnIndex("expired");
                    if (columnIndex3 > 0) {
                        cursorQuery.getLong(columnIndex3);
                    }
                }
                try {
                    PackageManager packageManager = c2199j.f3101a.getPackageManager();
                    if (packageManager != null) {
                        packageManager.resolveContentProvider("com.meizu.flyme.openidsdk", 0);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (interfaceC2193d != null) {
                    ((C2353v0) interfaceC2193d).m1549a(string);
                }
                cursorQuery.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else if ("NUBIA".equals(upperCase)) {
            strM1393a = new C2200k(context).m1389a();
        } else if ("OPPO".equals(upperCase)) {
            m1385a(context, upperCase);
        } else if ("VIVO".equals(upperCase)) {
            Cursor cursorQuery2 = new C2207r(context).f3118a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            if (cursorQuery2 != null) {
                strM1393a = cursorQuery2.moveToNext() ? cursorQuery2.getString(cursorQuery2.getColumnIndex("value")) : null;
                cursorQuery2.close();
            }
        } else if ("XIAOMI".equals(upperCase) || "BLACKSHARK".equals(upperCase)) {
            strM1393a = new C2208s(context).m1393a();
        } else if ("ONEPLUS".equals(upperCase) || "ZTE".equals(upperCase) || "FERRMEOS".equals(upperCase) || m1383a() || "SAMSUNG".equals(upperCase)) {
            m1385a(context, upperCase);
        }
        InterfaceC2193d interfaceC2193d2 = this.f3092a;
        if (interfaceC2193d2 != null) {
            ((C2353v0) interfaceC2193d2).m1549a(strM1393a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1383a() {
        String str;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.build.freeme.label", "unknown");
        } catch (Exception unused) {
            str = null;
        }
        return !TextUtils.isEmpty(str) && str.equalsIgnoreCase("FREEMEOS");
    }

    /* JADX INFO: renamed from: a */
    public final void m1385a(Context context, String str) {
        new Thread(new RunnableC2192c(this, str, context)).start();
    }
}
