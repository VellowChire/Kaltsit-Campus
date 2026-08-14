package com.octopus.p1218ad.p1221c.p1226e;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.octopus.ad.c.e.d */
/* JADX INFO: compiled from: OpenIdManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17116d {

    /* JADX INFO: renamed from: e */
    private static volatile C17116d f62874e = null;

    /* JADX INFO: renamed from: f */
    private static boolean f62875f = false;

    /* JADX INFO: renamed from: g */
    private BroadcastReceiver f62880g;

    /* JADX INFO: renamed from: a */
    C17114b f62876a = new C17114b("udid");

    /* JADX INFO: renamed from: b */
    C17114b f62877b = new C17114b("oaid");

    /* JADX INFO: renamed from: c */
    C17114b f62878c = new C17114b("vaid");

    /* JADX INFO: renamed from: d */
    C17114b f62879d = new C17114b("aaid");

    /* JADX INFO: renamed from: h */
    private C17117e f62881h = new C17117e();

    private C17116d() {
    }

    /* JADX INFO: renamed from: a */
    public static final C17116d m74179a() {
        if (f62874e == null) {
            synchronized (C17116d.class) {
                try {
                    if (f62874e == null) {
                        f62874e = new C17116d();
                    }
                } finally {
                }
            }
        }
        return f62874e;
    }

    /* JADX INFO: renamed from: a */
    private static C17118f m74180a(Cursor cursor) {
        C17118f c17118f = new C17118f(null, 0);
        if (cursor == null || cursor.isClosed()) {
            return c17118f;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex("value");
        if (columnIndex >= 0) {
            c17118f.f62884a = cursor.getString(columnIndex);
        }
        int columnIndex2 = cursor.getColumnIndex("code");
        if (columnIndex2 >= 0) {
            c17118f.f62885b = cursor.getInt(columnIndex2);
        }
        int columnIndex3 = cursor.getColumnIndex("expired");
        if (columnIndex3 >= 0) {
            c17118f.f62886c = cursor.getLong(columnIndex3);
        }
        return c17118f;
    }

    /* JADX INFO: renamed from: a */
    private static String m74181a(PackageManager packageManager, String str) {
        ProviderInfo providerInfoResolveContentProvider;
        if (packageManager == null || (providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0)) == null || (providerInfoResolveContentProvider.applicationInfo.flags & 1) == 0) {
            return null;
        }
        return providerInfoResolveContentProvider.packageName;
    }

    /* JADX INFO: renamed from: b */
    private static String m74184b(PackageManager packageManager, String str) {
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m74187a(Context context, boolean z) {
        if (!this.f62881h.m74189a() || z) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            String strM74181a = m74181a(packageManager, "com.meizu.flyme.openidsdk");
            if (TextUtils.isEmpty(strM74181a)) {
                return false;
            }
            String strM74184b = m74184b(packageManager, strM74181a);
            if (this.f62881h.m74189a() && this.f62881h.m74190a(strM74184b)) {
                return this.f62881h.m74192b();
            }
            this.f62881h.m74191b(strM74184b);
            boolean zM74182a = m74182a(context);
            this.f62881h.m74188a(zM74182a);
            return zM74182a;
        }
        return this.f62881h.m74192b();
    }

    /* JADX INFO: renamed from: a */
    public final String m74186a(Context context, C17114b c17114b) {
        if (c17114b == null) {
            return null;
        }
        if (c17114b.m74175a()) {
            return c17114b.f62870b;
        }
        if (m74187a(context, true)) {
            return m74183b(context, c17114b);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m74182a(Context context) {
        boolean z;
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
            C17118f c17118fM74180a = m74180a(cursorQuery);
            if (1000 == c17118fM74180a.f62885b) {
                z = "0".equals(c17118fM74180a.f62884a) ? false : true;
            }
            cursorQuery.close();
            return z;
        } catch (Exception unused) {
            if (0 != 0) {
                cursor.close();
            }
            return false;
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private String m74183b(Context context, C17114b c17114b) {
        String str = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{c17114b.f62871c}, null);
            if (cursorQuery != null) {
                C17118f c17118fM74180a = m74180a(cursorQuery);
                str = c17118fM74180a.f62884a;
                c17114b.m74174a(str);
                c17114b.m74173a(c17118fM74180a.f62886c);
                c17114b.m74172a(c17118fM74180a.f62885b);
                if (c17118fM74180a.f62885b != 1000) {
                    m74185b(context);
                    m74187a(context, false);
                }
            } else {
                m74187a(context, false);
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m74185b(Context context) {
        if (this.f62880g != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        C17119g c17119g = new C17119g();
        this.f62880g = c17119g;
        context.registerReceiver(c17119g, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }
}
