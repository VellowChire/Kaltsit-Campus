package com.anythink.odopt.p225b;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.odopt.p222a.C5575b;
import com.anythink.odopt.p222a.InterfaceC5547a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.anythink.odopt.b.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5577a {

    /* JADX INFO: renamed from: a */
    public static volatile long f20296a = 0;

    /* JADX INFO: renamed from: c */
    private static String f20298c = "";

    /* JADX INFO: renamed from: d */
    private static boolean f20299d = false;

    /* JADX INFO: renamed from: e */
    private static boolean f20300e = false;

    /* JADX INFO: renamed from: f */
    private static final long f20301f = 5000;

    /* JADX INFO: renamed from: g */
    private static final int f20302g = 10;

    /* JADX INFO: renamed from: h */
    private static AtomicInteger f20303h = new AtomicInteger(0);

    /* JADX INFO: renamed from: i */
    private static AtomicLong f20304i = new AtomicLong(0);

    /* JADX INFO: renamed from: j */
    private static Object f20305j = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile boolean f20297b = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m17151a(Context context, String str, boolean z) {
        f20298c = str;
        C5198l.m14529d(str);
        if (!TextUtils.isEmpty(str)) {
            f20303h.set(11);
        }
        if (z) {
            C5173ad.m14315b(context, C4570t.b.f11855a, "oaid", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17149a(final Context context) {
        String strM14317c = C5173ad.m14317c(context, C4570t.b.f11855a, "oaid", "");
        m17151a(context, strM14317c, false);
        f20304i.set(System.currentTimeMillis());
        if (!TextUtils.isEmpty(strM14317c) || C4569s.m8182b().m8303c("oaid")) {
            return;
        }
        C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.odopt.b.a.1
            @Override // java.lang.Runnable
            public final void run() {
                C5577a.m17156c(context);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static String m17153b(Context context) {
        String strM17156c = m17156c(context);
        return !TextUtils.isEmpty(strM17156c) ? strM17156c : "";
    }

    /* JADX INFO: renamed from: c */
    public static String m17156c(final Context context) {
        if (!C4569s.m8182b().m8303c("oaid")) {
            if (!TextUtils.isEmpty(f20298c)) {
                return f20298c;
            }
            synchronized (f20305j) {
                try {
                    if (!f20300e) {
                        f20300e = true;
                        f20298c = C5173ad.m14317c(context, C4570t.b.f11855a, "oaid", "");
                    }
                    if (!TextUtils.isEmpty(f20298c)) {
                        return f20298c;
                    }
                    if (!ATSDKGlobalSetting.enableGetDeviceInfoInBg) {
                        C4569s.m8182b();
                        C4569s.m8182b().m8317g();
                        if (!C4569s.m8223z()) {
                            m17148a(ATSDKGlobalSetting.isDenyApi_getRunningAppProcesses() ? 2 : 3, "");
                            return "";
                        }
                    }
                    if (f20299d) {
                        return f20298c;
                    }
                    f20299d = true;
                    f20296a = System.currentTimeMillis();
                    final Object obj = new Object();
                    final boolean[] zArr = {false};
                    m17157c();
                    C5575b.m17134a(context, new InterfaceC5547a() { // from class: com.anythink.odopt.b.a.2
                        @Override // com.anythink.odopt.p222a.InterfaceC5547a
                        /* JADX INFO: renamed from: a */
                        public final void mo17049a(String str, boolean z) {
                            if (!C5577a.m17152a(str)) {
                                C5577a.m17151a(context, str, true);
                            }
                            try {
                                C4569s.m8182b().m8320h(str);
                                synchronized (obj) {
                                    obj.notifyAll();
                                }
                            } catch (Throwable unused) {
                            }
                            zArr[0] = true;
                        }

                        @Override // com.anythink.odopt.p222a.InterfaceC5547a
                        /* JADX INFO: renamed from: a */
                        public final void mo17048a(String str) {
                            zArr[0] = true;
                            try {
                                synchronized (obj) {
                                    obj.notifyAll();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    if (!zArr[0]) {
                        try {
                            synchronized (obj) {
                                obj.wait(1500L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (!zArr[0] && TextUtils.isEmpty(f20298c)) {
                        m17148a(4, "");
                    }
                    String str = f20298c;
                    if (str == null) {
                        str = "";
                    }
                    return str;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        m17148a(1, "");
        return "";
    }

    /* JADX INFO: renamed from: b */
    private static boolean m17155b(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return Pattern.matches("^[0-]+$", str);
    }

    /* JADX INFO: renamed from: a */
    public static String m17147a() {
        if (C4569s.m8182b().m8303c("oaid")) {
            return "";
        }
        if (TextUtils.isEmpty(f20298c) && System.currentTimeMillis() - f20304i.get() > 5000 && f20303h.get() < 10 && C4569s.m8182b().m8247Y()) {
            m17157c();
            C4569s.m8182b();
            C4569s.m8195c(new Runnable() { // from class: com.anythink.odopt.b.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    final Context contextM8317g = C4569s.m8182b().m8317g();
                    if (contextM8317g != null) {
                        C5575b.m17134a(contextM8317g, new InterfaceC5547a() { // from class: com.anythink.odopt.b.a.3.1
                            @Override // com.anythink.odopt.p222a.InterfaceC5547a
                            /* JADX INFO: renamed from: a */
                            public final void mo17049a(String str, boolean z) {
                                if (!C5577a.m17152a(str)) {
                                    C5577a.m17151a(contextM8317g, str, true);
                                }
                                try {
                                    C4569s.m8182b().m8320h(str);
                                } catch (Throwable unused) {
                                }
                            }

                            @Override // com.anythink.odopt.p222a.InterfaceC5547a
                            /* JADX INFO: renamed from: a */
                            public final void mo17048a(String str) {
                                if (C5577a.f20303h.get() == 10) {
                                    C5577a.m17148a(6, str);
                                }
                            }
                        });
                    }
                }
            });
        }
        return f20298c;
    }

    /* JADX INFO: renamed from: a */
    public static void m17148a(final int i, final String str) {
        if (!f20297b || i == 6) {
            f20297b = true;
            final long jCurrentTimeMillis = f20296a > 0 ? System.currentTimeMillis() - f20296a : 0L;
            C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.odopt.b.a.4
                @Override // java.lang.Runnable
                public final void run() {
                    if (C4569s.m8182b().m8317g() == null) {
                        return;
                    }
                    int iM14311b = C5173ad.m14311b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, "oaid_fail_count", 0);
                    if (i != 6) {
                        if (iM14311b >= 3) {
                            return;
                        }
                        iM14311b++;
                        C5173ad.m14307a(C4569s.m8182b().m8317g(), C4570t.b.f11855a, "oaid_fail_count", iM14311b);
                    }
                    C5160f.m14063a(iM14311b, i, str, jCurrentTimeMillis);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m17157c() {
        f20303h.incrementAndGet();
        f20304i.set(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m17152a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return Pattern.matches("^[0-]+$", str);
    }
}
