package com.octopus.p1218ad.internal.p1260c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.p1219a.C17091g;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1232d.p1256b.C17180i;
import com.octopus.p1218ad.utils.OctUtil;
import java.util.Calendar;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.a */
/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17233a {

    /* JADX INFO: renamed from: G */
    private static C17233a f63667G = null;

    /* JADX INFO: renamed from: a */
    public static String f63668a = "SDK_UID_KEY";

    /* JADX INFO: renamed from: b */
    public static String f63669b = "SDK_UID_KEY_NEW";

    /* JADX INFO: renamed from: o */
    public static String f63670o;

    /* JADX INFO: renamed from: p */
    public static String f63671p;

    /* JADX INFO: renamed from: u */
    public static String f63672u;

    /* JADX INFO: renamed from: v */
    public static String f63673v;

    /* JADX INFO: renamed from: A */
    public String f63674A;

    /* JADX INFO: renamed from: B */
    public String f63675B;

    /* JADX INFO: renamed from: C */
    public String f63676C;

    /* JADX INFO: renamed from: D */
    public String f63677D;

    /* JADX INFO: renamed from: E */
    public boolean f63678E;

    /* JADX INFO: renamed from: F */
    public String f63679F;

    /* JADX INFO: renamed from: e */
    public String f63682e;

    /* JADX INFO: renamed from: f */
    public boolean f63683f;

    /* JADX INFO: renamed from: g */
    public boolean f63684g;

    /* JADX INFO: renamed from: s */
    public String f63694s;

    /* JADX INFO: renamed from: t */
    public String f63695t;

    /* JADX INFO: renamed from: w */
    public String f63696w;

    /* JADX INFO: renamed from: x */
    public String f63697x;

    /* JADX INFO: renamed from: y */
    public String f63698y;

    /* JADX INFO: renamed from: z */
    public String f63699z;

    /* JADX INFO: renamed from: c */
    public String f63680c = null;

    /* JADX INFO: renamed from: d */
    public boolean f63681d = false;

    /* JADX INFO: renamed from: h */
    public final String f63685h = Build.VERSION.SDK_INT + " (" + Build.VERSION.RELEASE + ")";

    /* JADX INFO: renamed from: i */
    public C17091g.b f63686i = C17091g.b.DEVICE_OTHER;

    /* JADX INFO: renamed from: j */
    public final String f63687j = Build.BRAND;

    /* JADX INFO: renamed from: k */
    public final String f63688k = Build.MODEL;

    /* JADX INFO: renamed from: l */
    public final String f63689l = Build.MANUFACTURER;

    /* JADX INFO: renamed from: m */
    public String f63690m = null;

    /* JADX INFO: renamed from: n */
    public String f63691n = null;

    /* JADX INFO: renamed from: q */
    public final String f63692q = Locale.getDefault().getLanguage();

    /* JADX INFO: renamed from: r */
    public final String f63693r = Locale.getDefault().getCountry();

    /* JADX INFO: renamed from: a */
    public static C17233a m75046a() {
        C17233a c17233a;
        synchronized (C17233a.class) {
            try {
                if (f63667G == null) {
                    f63667G = new C17233a();
                    C17238f.m75095a(C17238f.f63732a, C17238f.m75089a(C17080R.string.init));
                    Context context = C17306q.m75560a().f64262t;
                    if (context != null) {
                        String strM75143b = C17247o.m75143b(context, "density");
                        f63670o = strM75143b;
                        if (TextUtils.isEmpty(strM75143b)) {
                            String str = context.getResources().getDisplayMetrics().density + "";
                            f63670o = str;
                            C17247o.m75138a(context, "density", str);
                        }
                        String strM75143b2 = C17247o.m75143b(context, "ppi");
                        f63671p = strM75143b2;
                        if (TextUtils.isEmpty(strM75143b2)) {
                            String str2 = context.getResources().getDisplayMetrics().densityDpi + "";
                            f63671p = str2;
                            C17247o.m75138a(context, "ppi", str2);
                        }
                        f63672u = C17180i.m74489j(context);
                        f63673v = C17180i.m74473c();
                    }
                }
                c17233a = f63667G;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17233a;
    }

    private C17233a() {
    }

    /* JADX INFO: renamed from: a */
    public void m75049a(Context context) {
        String strM75648b;
        try {
            int iM75141b = C17247o.m75141b(context, "SystemMarkStatus", 0);
            C17177f.m74453d("OctopusAd", "getMarks status= " + iM75141b);
            if (iM75141b == 1) {
                C17247o.m75137a(context, "SystemMarkStatus", 3);
                C17247o.m75138a(context, "SystemMarkStatusExpireTime", Long.valueOf(System.currentTimeMillis()));
                iM75141b = 3;
            }
            if (iM75141b == 0 || iM75141b == 2) {
                C17247o.m75137a(context, "SystemMarkStatus", 1);
            } else if (iM75141b == 3) {
                Long l = (Long) C17247o.m75142b(context, "SystemMarkStatusExpireTime", Long.valueOf(Long.parseLong("0")));
                if (l == null || l.longValue() == 0 || System.currentTimeMillis() - l.longValue() <= 2592000000L) {
                    return;
                }
                C17247o.m75137a(context, "SystemMarkStatus", 0);
                C17247o.m75138a(context, "SystemMarkStatusExpireTime", Long.valueOf(Long.parseLong("0")));
                C17177f.m74449a("OctopusAd", "bootMark expireTime= null and status = 0");
                return;
            }
            if (C17306q.m75560a().f64251f && (strM75648b = OctUtil.m75641a().m75648b()) != null) {
                this.f63694s = strM75648b.substring(0, Math.min(36, strM75648b.length()));
            }
            this.f63695t = OctUtil.m75641a().m75650c();
            C17247o.m75137a(context, "SystemMarkStatus", 2);
            C17177f.m74453d("OctopusAd", "bootMark = " + this.f63694s + ",updateMark = " + this.f63695t);
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m75050b(Context context) {
        String strM75048c = m75048c();
        String strM75047b = m75047b();
        String str = C17248p.m75149b(this.f63687j + "_" + this.f63688k + "_" + C17180i.m74477d(context) + "_1_" + strM75048c + "_" + strM75047b) + "_1_" + strM75048c + "_" + strM75047b;
        this.f63680c = str;
        C17247o.m75138a(context, f63669b, str);
    }

    /* JADX INFO: renamed from: b */
    private String m75047b() {
        Calendar calendar = Calendar.getInstance(Locale.CHINA);
        calendar.clear();
        calendar.set(2020, 0, 1, 0, 0, 0);
        return String.valueOf(System.currentTimeMillis() - calendar.getTimeInMillis());
    }

    /* JADX INFO: renamed from: c */
    private String m75048c() {
        Random random = new Random();
        return "" + random.nextInt(10) + random.nextInt(10) + random.nextInt(10) + random.nextInt(10);
    }
}
