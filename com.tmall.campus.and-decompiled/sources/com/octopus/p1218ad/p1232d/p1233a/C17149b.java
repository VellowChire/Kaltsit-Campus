package com.octopus.p1218ad.p1232d.p1233a;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.internal.p1260c.C17247o;
import com.octopus.p1218ad.p1221c.C17112e;
import com.octopus.p1218ad.p1221c.InterfaceC17108d;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b */
/* JADX INFO: compiled from: DeviceIdentifier.java */
/* JADX INFO: loaded from: classes6.dex */
public final class C17149b {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f63020a = false;

    /* JADX INFO: renamed from: b */
    private static volatile String f63021b = null;

    /* JADX INFO: renamed from: c */
    private static volatile String f63022c = null;

    /* JADX INFO: renamed from: d */
    private static volatile String f63023d = null;

    /* JADX INFO: renamed from: e */
    private static volatile String f63024e = null;

    /* JADX INFO: renamed from: f */
    private static volatile String f63025f = "";

    /* JADX INFO: renamed from: g */
    private static volatile String f63026g = null;

    /* JADX INFO: renamed from: h */
    private static volatile String f63027h = null;

    /* JADX INFO: renamed from: i */
    private static volatile String f63028i = null;

    /* JADX INFO: renamed from: j */
    private static volatile String f63029j = null;

    /* JADX INFO: renamed from: k */
    private static boolean f63030k = true;

    /* JADX INFO: renamed from: l */
    private static boolean f63031l = true;

    /* JADX INFO: renamed from: m */
    private static boolean f63032m = true;

    private C17149b() {
    }

    /* JADX INFO: renamed from: a */
    public static void m74386a(Application application) {
        if (f63020a) {
            return;
        }
        synchronized (C17149b.class) {
            try {
                if (!f63020a) {
                    C17140a.m74318a(application);
                    f63020a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m74384a(Context context) {
        if (Octopus.getCustomController() != null && !Octopus.getCustomController().isCanUsePhoneState()) {
            f63022c = Octopus.getCustomController().getImei();
        } else if (f63022c == null) {
            synchronized (C17149b.class) {
                try {
                    if (f63022c == null) {
                        f63022c = C17140a.m74317a(context);
                    }
                } finally {
                }
            }
        }
        if (f63022c == null) {
            f63022c = "";
        }
        return f63022c;
    }

    /* JADX INFO: renamed from: b */
    public static String m74387b(Context context) {
        f63023d = C17247o.m75143b(context, "newOaid");
        if (TextUtils.isEmpty(f63023d) && f63031l) {
            f63031l = false;
            synchronized (C17149b.class) {
                try {
                    if (TextUtils.isEmpty(f63023d)) {
                        C17112e.m74171a(context, new InterfaceC17108d() { // from class: com.octopus.ad.d.a.b.1
                            @Override // com.octopus.p1218ad.p1221c.InterfaceC17108d
                            /* JADX INFO: renamed from: a */
                            public void mo74157a(String str) {
                                String unused = C17149b.f63023d = str;
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(f63023d)) {
                C17247o.m75138a(context, "newOaid", f63023d);
            }
        }
        if (f63023d == null) {
            f63023d = "";
        }
        C17169f.m74407b("Oaid is: " + f63023d);
        return f63023d;
    }

    /* JADX INFO: renamed from: c */
    public static String m74389c(Context context) {
        f63024e = C17247o.m75143b(context, "hoaid");
        if (TextUtils.isEmpty(f63024e) && f63032m) {
            f63032m = false;
            synchronized (C17149b.class) {
                try {
                    if (TextUtils.isEmpty(f63024e)) {
                        f63024e = C17140a.m74316a();
                        if (TextUtils.isEmpty(f63024e)) {
                            C17140a.m74319a(context, new InterfaceC17166c() { // from class: com.octopus.ad.d.a.b.2
                                @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c
                                /* JADX INFO: renamed from: a */
                                public void mo74331a(Exception exc) {
                                }

                                @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c
                                /* JADX INFO: renamed from: a */
                                public void mo74332a(String str) {
                                    String unused = C17149b.f63024e = str;
                                }
                            });
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(f63024e)) {
                C17247o.m75138a(context, "hoaid", f63024e);
            }
        }
        if (f63024e == null) {
            f63024e = "";
        }
        C17169f.m74407b("Hoaid is: " + f63024e);
        return f63024e;
    }

    /* JADX INFO: renamed from: d */
    public static String m74390d(Context context) {
        f63029j = C17247o.m75143b(context, "gaid");
        if (TextUtils.isEmpty(f63029j)) {
            if (f63029j != null) {
                C17247o.m75138a(context, "gaid", f63029j);
            } else {
                f63029j = "";
            }
        }
        C17169f.m74407b("Gaid is: " + f63029j);
        return f63029j;
    }

    /* JADX INFO: renamed from: e */
    public static String m74391e(Context context) {
        if (f63030k) {
            f63030k = false;
            if (Octopus.getCustomController() == null || Octopus.getCustomController().isCanUsePhoneState()) {
                synchronized (C17149b.class) {
                    f63025f = C17140a.m74322b(context);
                }
            }
        }
        return f63025f;
    }
}
