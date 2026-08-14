package com.alipay.sdk.tid;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p073m.C3732b;
import com.alipay.sdk.p048m.p079p.C3750b;
import com.alipay.sdk.p048m.p081q.C3761c;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p086t.C3772a;
import com.alipay.sdk.p048m.p087u.C3775c;
import com.alipay.sdk.p048m.p087u.C3777e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TidHelper {
    /* JADX INFO: renamed from: a */
    public static void m3157a(Context context) {
        if (context == null) {
            return;
        }
        C3771b.m2902d().m2905a(context);
    }

    /* JADX INFO: renamed from: b */
    public static Tid m3158b(Context context) throws Exception {
        try {
            C3750b c3750bM2813a = new C3761c().m2813a(C3770a.m2886h(), context);
            if (c3750bM2813a != null) {
                JSONObject jSONObject = new JSONObject(c3750bM2813a.m2796a());
                C3772a c3772aM2908a = C3772a.m2908a(context);
                String strOptString = jSONObject.optString("tid");
                String string = jSONObject.getString(C3772a.f5545j);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(string)) {
                    c3772aM2908a.m2919a(strOptString, string);
                }
                return m3156a(context, c3772aM2908a);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static void clearTID(Context context) {
        C3772a.m2908a(context).m2918a();
    }

    public static String getIMEI(Context context) {
        m3157a(context);
        return C3775c.m2943b(context).m2947b();
    }

    public static String getIMSI(Context context) {
        m3157a(context);
        return C3775c.m2943b(context).m2948c();
    }

    public static synchronized String getTIDValue(Context context) {
        Tid tidLoadOrCreateTID;
        try {
            tidLoadOrCreateTID = loadOrCreateTID(context);
        } finally {
        }
        return Tid.isEmpty(tidLoadOrCreateTID) ? "" : tidLoadOrCreateTID.getTid();
    }

    public static String getVirtualImei(Context context) {
        m3157a(context);
        C3732b.m2717b();
        return C3732b.m2722f();
    }

    public static String getVirtualImsi(Context context) {
        m3157a(context);
        C3732b.m2717b();
        return C3732b.m2723g();
    }

    public static Tid loadLocalTid(Context context) {
        C3772a c3772aM2908a = C3772a.m2908a(context);
        if (c3772aM2908a.m2926h()) {
            return null;
        }
        return new Tid(c3772aM2908a.m2922d(), c3772aM2908a.m2921c(), c3772aM2908a.m2923e().longValue());
    }

    public static synchronized Tid loadOrCreateTID(Context context) {
        C3777e.m2957b(C3721a.f5176A, "load_create_tid");
        m3157a(context);
        Tid tidLoadTID = loadTID(context);
        if (Tid.isEmpty(tidLoadTID)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return null;
            }
            try {
                tidLoadTID = m3158b(context);
            } catch (Throwable unused) {
            }
        }
        return tidLoadTID;
    }

    public static Tid loadTID(Context context) {
        m3157a(context);
        Tid tidM3156a = m3156a(context, C3772a.m2908a(context));
        if (tidM3156a == null) {
            C3777e.m2957b(C3721a.f5176A, "load_tid null");
        }
        return tidM3156a;
    }

    public static boolean resetTID(Context context) throws Exception {
        Tid tidM3158b;
        C3777e.m2957b(C3721a.f5176A, "reset_tid");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new Exception("Must be called on worker thread");
        }
        m3157a(context);
        clearTID(context);
        try {
            tidM3158b = m3158b(context);
        } catch (Throwable unused) {
            tidM3158b = null;
        }
        return !Tid.isEmpty(tidM3158b);
    }

    /* JADX INFO: renamed from: a */
    public static Tid m3156a(Context context, C3772a c3772a) {
        if (c3772a == null || c3772a.m2927i()) {
            return null;
        }
        return new Tid(c3772a.m2922d(), c3772a.m2921c(), c3772a.m2923e().longValue());
    }
}
