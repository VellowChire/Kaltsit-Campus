package com.alipay.sdk.p048m.p066i0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: renamed from: com.alipay.sdk.m.i0.f */
/* JADX INFO: loaded from: classes2.dex */
public class C3711f {

    /* JADX INFO: renamed from: g */
    public static volatile C3711f f5042g = null;

    /* JADX INFO: renamed from: h */
    public static boolean f5043h = false;

    /* JADX INFO: renamed from: f */
    public BroadcastReceiver f5049f;

    /* JADX INFO: renamed from: a */
    public C3706a f5044a = new C3706a("udid");

    /* JADX INFO: renamed from: b */
    public C3706a f5045b = new C3706a("oaid");

    /* JADX INFO: renamed from: d */
    public C3706a f5047d = new C3706a("vaid");

    /* JADX INFO: renamed from: c */
    public C3706a f5046c = new C3706a("aaid");

    /* JADX INFO: renamed from: e */
    public C3708c f5048e = new C3708c();

    /* JADX INFO: renamed from: a */
    public static C3709d m2561a(Cursor cursor) {
        String str;
        C3709d c3709d = new C3709d(null, 0);
        if (cursor == null) {
            str = "parseValue fail, cursor is null.";
        } else {
            if (!cursor.isClosed()) {
                cursor.moveToFirst();
                int columnIndex = cursor.getColumnIndex("value");
                if (columnIndex >= 0) {
                    c3709d.f5039a = cursor.getString(columnIndex);
                } else {
                    m2564a("parseValue fail, index < 0.");
                }
                int columnIndex2 = cursor.getColumnIndex("code");
                if (columnIndex2 >= 0) {
                    c3709d.f5040b = cursor.getInt(columnIndex2);
                } else {
                    m2564a("parseCode fail, index < 0.");
                }
                int columnIndex3 = cursor.getColumnIndex("expired");
                if (columnIndex3 >= 0) {
                    c3709d.f5041c = cursor.getLong(columnIndex3);
                } else {
                    m2564a("parseExpired fail, index < 0.");
                }
                return c3709d;
            }
            str = "parseValue fail, cursor is closed.";
        }
        m2564a(str);
        return c3709d;
    }

    /* JADX INFO: renamed from: a */
    public static final C3711f m2562a() {
        if (f5042g == null) {
            synchronized (C3711f.class) {
                try {
                    if (f5042g == null) {
                        f5042g = new C3711f();
                    }
                } finally {
                }
            }
        }
        return f5042g;
    }

    /* JADX INFO: renamed from: a */
    public static String m2563a(PackageManager packageManager, String str) {
        ProviderInfo providerInfoResolveContentProvider;
        if (packageManager == null || (providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0)) == null || (providerInfoResolveContentProvider.applicationInfo.flags & 1) == 0) {
            return null;
        }
        return providerInfoResolveContentProvider.packageName;
    }

    /* JADX INFO: renamed from: a */
    public static void m2564a(String str) {
        if (f5043h) {
            Log.d("OpenIdManager", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2565a(boolean z) {
        f5043h = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059 A[PHI: r7
  0x0059: PHI (r7v3 android.database.Cursor) = (r7v1 android.database.Cursor), (r7v4 android.database.Cursor) binds: [B:22:0x0057, B:19:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m2566a(Context context) {
        boolean z;
        m2564a("querySupport version : 1.0.8");
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
            } catch (Exception e) {
                m2564a("querySupport, Exception : " + e.getMessage());
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
            C3709d c3709dM2561a = m2561a(cursorQuery);
            if (1000 == c3709dM2561a.f5040b) {
                z = "0".equals(c3709dM2561a.f5039a);
            }
            cursorQuery.close();
            return z;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m2567b(Context context, C3706a c3706a) throws Throwable {
        String str;
        Cursor cursorQuery;
        String str2;
        String strValueOf;
        m2564a("queryId : " + c3706a.f5033c);
        Cursor cursor = null;
        str = null;
        str = null;
        String str3 = null;
        cursor = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{c3706a.f5033c}, null);
            } catch (Exception e) {
                e = e;
                str = null;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (cursorQuery != null) {
                C3709d c3709dM2561a = m2561a(cursorQuery);
                str3 = c3709dM2561a.f5039a;
                c3706a.m2547a(str3);
                c3706a.m2546a(c3709dM2561a.f5041c);
                c3706a.m2545a(c3709dM2561a.f5040b);
                m2564a(c3706a.f5033c + " errorCode : " + c3706a.f5034d);
                if (c3709dM2561a.f5040b != 1000) {
                    m2569b(context);
                    if (!m2571a(context, false)) {
                        str2 = "not support, forceQuery isSupported: ";
                        strValueOf = String.valueOf(m2571a(context, true));
                        m2564a(str2.concat(strValueOf));
                    }
                }
                if (cursorQuery == null) {
                    return str3;
                }
            } else {
                if (m2571a(context, false)) {
                    str2 = "forceQuery isSupported : ";
                    strValueOf = String.valueOf(m2571a(context, true));
                    m2564a(str2.concat(strValueOf));
                }
                if (cursorQuery == null) {
                }
            }
        } catch (Exception e2) {
            e = e2;
            str = str3;
            cursor = cursorQuery;
            m2564a("queryId, Exception : " + e.getMessage());
            if (cursor == null) {
                return str;
            }
            cursorQuery = cursor;
            str3 = str;
        } catch (Throwable th2) {
            th = th2;
            cursor = cursorQuery;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        cursorQuery.close();
        return str3;
    }

    /* JADX INFO: renamed from: b */
    public static String m2568b(PackageManager packageManager, String str) {
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            m2564a("getAppVersion, Exception : " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m2569b(Context context) {
        if (this.f5049f != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        C3710e c3710e = new C3710e();
        this.f5049f = c3710e;
        context.registerReceiver(c3710e, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }

    /* JADX INFO: renamed from: a */
    public final String m2570a(Context context, C3706a c3706a) {
        String str;
        if (c3706a == null) {
            str = "getId, openId = null.";
        } else {
            if (c3706a.m2548a()) {
                return c3706a.f5032b;
            }
            if (m2571a(context, true)) {
                return m2567b(context, c3706a);
            }
            str = "getId, isSupported = false.";
        }
        m2564a(str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2571a(Context context, boolean z) {
        if (this.f5048e.m2557a() && !z) {
            return this.f5048e.m2560b();
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        String strM2563a = m2563a(packageManager, "com.meizu.flyme.openidsdk");
        if (TextUtils.isEmpty(strM2563a)) {
            return false;
        }
        String strM2568b = m2568b(packageManager, strM2563a);
        if (this.f5048e.m2557a() && this.f5048e.m2558a(strM2568b)) {
            m2564a("use same version cache, safeVersion : ".concat(String.valueOf(strM2568b)));
            return this.f5048e.m2560b();
        }
        this.f5048e.m2559b(strM2568b);
        boolean zM2566a = m2566a(context);
        m2564a("query support, result : ".concat(String.valueOf(zM2566a)));
        this.f5048e.m2556a(zM2566a);
        return zM2566a;
    }
}
