package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.providers.C24419a;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.gq */
/* JADX INFO: loaded from: classes8.dex */
public class C24335gq {

    /* JADX INFO: renamed from: a */
    public static C24176am f76834a = new C24176am(true);

    /* JADX INFO: renamed from: a */
    public static volatile int f76832a = -1;

    /* JADX INFO: renamed from: a */
    public static long f76833a = System.currentTimeMillis();

    /* JADX INFO: renamed from: a */
    public static final Object f76836a = new Object();

    /* JADX INFO: renamed from: a */
    public static List<a> f76838a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: a */
    public static String f76837a = "";

    /* JADX INFO: renamed from: a */
    public static C24419a f76835a = null;

    /* JADX INFO: renamed from: com.xiaomi.push.gq$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f76839a;

        /* JADX INFO: renamed from: a */
        public long f76840a;

        /* JADX INFO: renamed from: a */
        public String f76841a;

        /* JADX INFO: renamed from: b */
        public int f76842b;

        /* JADX INFO: renamed from: b */
        public long f76843b;

        /* JADX INFO: renamed from: b */
        public String f76844b;

        public a(String str, long j, int i, int i2, String str2, long j2) {
            this.f76841a = str;
            this.f76840a = j;
            this.f76839a = i;
            this.f76842b = i2;
            this.f76844b = str2;
            this.f76843b = j2;
        }

        /* JADX INFO: renamed from: a */
        public boolean m85072a(a aVar) {
            return TextUtils.equals(aVar.f76841a, this.f76841a) && TextUtils.equals(aVar.f76844b, this.f76844b) && aVar.f76839a == this.f76839a && aVar.f76842b == this.f76842b && Math.abs(aVar.f76840a - this.f76840a) <= 5000;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m85057a(Context context) {
        if (f76832a == -1) {
            f76832a = m85070b(context);
        }
        return f76832a;
    }

    /* JADX INFO: renamed from: a */
    public static int m85058a(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m85059a(int i, long j, boolean z, long j2, boolean z2) {
        if (z && z2) {
            long j3 = f76833a;
            f76833a = j2;
            if (j2 - j3 > 30000 && j > 1024) {
                return j * 2;
            }
        }
        return (j * ((long) (i == 0 ? 13 : 11))) / 10;
    }

    /* JADX INFO: renamed from: a */
    public static C24419a m85060a(Context context) {
        C24419a c24419a = f76835a;
        if (c24419a != null) {
            return c24419a;
        }
        C24419a c24419a2 = new C24419a(context);
        f76835a = c24419a2;
        return c24419a2;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m85062a(Context context) {
        if (TextUtils.isEmpty(f76837a)) {
            return "";
        }
        return f76837a;
    }

    /* JADX INFO: renamed from: a */
    public static void m85064a(Context context) {
        f76832a = m85070b(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m85065a(Context context, String str, long j, boolean z, long j2) {
        int iM85057a;
        boolean zIsEmpty;
        if (context == null || TextUtils.isEmpty(str) || !"com.xiaomi.xmsf".equals(context.getPackageName()) || "com.xiaomi.xmsf".equals(str) || -1 == (iM85057a = m85057a(context))) {
            return;
        }
        synchronized (f76836a) {
            try {
                zIsEmpty = f76838a.isEmpty();
                m85068a(new a(str, j2, iM85057a, z ? 1 : 0, iM85057a == 0 ? m85062a(context) : "", j));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zIsEmpty) {
            f76834a.m84051a(new C24336gr(context), 5000L);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85066a(Context context, String str, long j, boolean z, boolean z2, long j2) {
        m85065a(context, str, m85059a(m85057a(context), j, z, j2, z2), z, j2);
    }

    /* JADX INFO: renamed from: a */
    public static void m85068a(a aVar) {
        for (a aVar2 : f76838a) {
            if (aVar2.m85072a(aVar)) {
                aVar2.f76843b += aVar.f76843b;
                return;
            }
        }
        f76838a.add(aVar);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m85069a(String str) {
        if (!C24414l.m85860d() && !TextUtils.isEmpty(str)) {
            f76837a = str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m85070b(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return -1;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return -1;
            }
            return activeNetworkInfo.getType();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m85071b(Context context, List<a> list) {
        SQLiteDatabase writableDatabase;
        try {
            synchronized (C24419a.f77802a) {
                try {
                    writableDatabase = m85060a(context).getWritableDatabase();
                    writableDatabase.beginTransaction();
                    for (a aVar : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("package_name", aVar.f76841a);
                        contentValues.put("message_ts", Long.valueOf(aVar.f76840a));
                        contentValues.put("network_type", Integer.valueOf(aVar.f76839a));
                        contentValues.put("bytes", Long.valueOf(aVar.f76843b));
                        contentValues.put("rcv", Integer.valueOf(aVar.f76842b));
                        contentValues.put("imsi", aVar.f76844b);
                        writableDatabase.insert("traffic", null, contentValues);
                    }
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                } finally {
                }
            }
        } catch (SQLiteException e) {
            AbstractC24090b.m83713a(e);
        }
    }
}
