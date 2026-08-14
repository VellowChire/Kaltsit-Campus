package com.ubix.ssp.p1504ad.core.util.myoaid.impl.huawei;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.ubix.ssp.p1504ad.core.util.myoaid.impl.huawei.AbstractC23155e;
import com.ubix.ssp.p1504ad.core.util.myoaid.impl.huawei.AdvertisingIdClient;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.io.Closeable;

/* JADX INFO: renamed from: com.ubix.ssp.ad.core.util.myoaid.impl.huawei.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23153c {

    /* JADX INFO: renamed from: a */
    private static final Uri f71738a = new Uri.Builder().scheme("content").authority("com.huawei.hwid.pps.apiprovider").path("/oaid_scp/get").build();

    /* JADX INFO: renamed from: b */
    private static final Uri f71739b = new Uri.Builder().scheme("content").authority("com.huawei.hwid.pps.apiprovider").path("/oaid/query").build();

    /* JADX INFO: renamed from: com.ubix.ssp.ad.core.util.myoaid.impl.huawei.c$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC23155e.b f71740a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f71741b;

        public a(AbstractC23155e.b bVar, Context context) {
            this.f71740a = bVar;
            this.f71741b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f71740a.m78950c()) {
                Log.d("InfoProviderUtil", "within key update interval.");
                return;
            }
            this.f71740a.m78947b();
            this.f71740a.m78946a(C23153c.m78908e(this.f71741b));
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.core.util.myoaid.impl.huawei.c$b */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f71742a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC23155e.b f71743b;

        public b(Context context, AbstractC23155e.b bVar) {
            this.f71742a = context;
            this.f71743b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f71743b.m78946a(C23153c.m78908e(this.f71742a));
        }
    }

    /* JADX INFO: renamed from: a */
    public static AdvertisingIdClient.Info m78903a(Context context) {
        if (context == null || !m78904a(context, f71738a)) {
            return null;
        }
        String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid_c");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        AbstractC23155e.b bVarM78944a = AbstractC23155e.b.m78944a(context);
        String strM78945a = bVarM78944a.m78945a();
        if (TextUtils.isEmpty(strM78945a)) {
            Log.d("InfoProviderUtil", "scp is empty");
            AbstractC23156f.f71759a.execute(new a(bVarM78944a, context));
            if (bVarM78944a.m78953e()) {
                return new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
            }
            bVarM78944a.m78951d();
            return null;
        }
        String strM78914a = AbstractC23155e.m78914a(string, strM78945a);
        if (!TextUtils.isEmpty(strM78914a)) {
            return new AdvertisingIdClient.Info(strM78914a, "00000000-0000-0000-0000-000000000000".equalsIgnoreCase(strM78914a));
        }
        Log.d("InfoProviderUtil", "decrypt oaid failed.");
        AbstractC23156f.f71759a.execute(new b(context, bVarM78944a));
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m78904a(Context context, Uri uri) {
        Integer numM78961b;
        if (context == null || uri == null || (numM78961b = AbstractC23156f.m78961b(context)) == null || 30462100 > numM78961b.intValue()) {
            return false;
        }
        return AbstractC23156f.m78960a(context, uri);
    }

    /* JADX INFO: renamed from: c */
    public static AdvertisingIdClient.Info m78906c(Context context) {
        if (context == null || !m78907d(context)) {
            return new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(f71739b, null, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                AdvertisingIdClient.Info info = new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
                AbstractC23156f.m78958a(cursorQuery);
                return info;
            }
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("oaid");
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("limit_track");
            String string = cursorQuery.getString(columnIndexOrThrow);
            AdvertisingIdClient.Info info2 = new AdvertisingIdClient.Info(string, "00000000-0000-0000-0000-000000000000".equalsIgnoreCase(string) ? true : Boolean.valueOf(cursorQuery.getString(columnIndexOrThrow2)).booleanValue());
            AbstractC23156f.m78958a(cursorQuery);
            return info2;
        } catch (Throwable th) {
            try {
                Log.w("InfoProviderUtil", "query oaid via provider ex: " + th.getClass().getSimpleName());
                AbstractC23156f.m78958a((Closeable) null);
                return new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
            } catch (Throwable th2) {
                AbstractC23156f.m78958a((Closeable) null);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m78907d(Context context) {
        return m78904a(context, f71739b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static String m78908e(Context context) {
        if (context == null) {
            return "";
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(f71738a, null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("op_wk"));
                C23329t.m80223e("InfoProviderUtil", " op_wk=" + string);
                return string;
            }
            return "";
        } catch (Throwable th) {
            try {
                Log.w("InfoProviderUtil", "get remote key ex: " + th.getClass().getSimpleName());
                return "";
            } finally {
                AbstractC23156f.m78958a(cursorQuery);
            }
        }
    }
}
