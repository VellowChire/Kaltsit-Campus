package com.octopus.p1218ad.p1221c.p1231j;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.alipay.sdk.p048m.p080p0.C3756c;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.octopus.ad.c.j.b */
/* JADX INFO: compiled from: IdentifierIdClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17134b {

    /* JADX INFO: renamed from: A */
    private static int f62917A = 0;

    /* JADX INFO: renamed from: B */
    private static int f62918B = 0;

    /* JADX INFO: renamed from: C */
    private static int f62919C = 0;

    /* JADX INFO: renamed from: D */
    private static int f62920D = 0;

    /* JADX INFO: renamed from: E */
    private static int f62921E = 0;

    /* JADX INFO: renamed from: F */
    private static int f62922F = 0;

    /* JADX INFO: renamed from: a */
    private static Context f62923a = null;

    /* JADX INFO: renamed from: c */
    private static Object f62924c = new Object();

    /* JADX INFO: renamed from: d */
    private static boolean f62925d = false;

    /* JADX INFO: renamed from: e */
    private static int f62926e = 13;

    /* JADX INFO: renamed from: f */
    private static C17135c f62927f;

    /* JADX INFO: renamed from: g */
    private static C17135c f62928g;

    /* JADX INFO: renamed from: h */
    private static C17135c f62929h;

    /* JADX INFO: renamed from: i */
    private static C17135c f62930i;

    /* JADX INFO: renamed from: j */
    private static HandlerThread f62931j;

    /* JADX INFO: renamed from: k */
    private static Handler f62932k;

    /* JADX INFO: renamed from: l */
    private static String f62933l;

    /* JADX INFO: renamed from: m */
    private static String f62934m;

    /* JADX INFO: renamed from: n */
    private static String f62935n;

    /* JADX INFO: renamed from: o */
    private static String f62936o;

    /* JADX INFO: renamed from: p */
    private static String f62937p;

    /* JADX INFO: renamed from: q */
    private static String f62938q;

    /* JADX INFO: renamed from: r */
    private static String f62939r;

    /* JADX INFO: renamed from: s */
    private static volatile C17134b f62940s;

    /* JADX INFO: renamed from: t */
    private static volatile C17133a f62941t;

    /* JADX INFO: renamed from: u */
    private static int f62942u;

    /* JADX INFO: renamed from: v */
    private static int f62943v;

    /* JADX INFO: renamed from: w */
    private static int f62944w;

    /* JADX INFO: renamed from: x */
    private static int f62945x;

    /* JADX INFO: renamed from: y */
    private static int f62946y;

    /* JADX INFO: renamed from: z */
    private static int f62947z;

    /* JADX INFO: renamed from: b */
    private final int f62948b;

    private C17134b() {
        m74264u();
        f62941t = new C17133a(f62923a);
        this.f62948b = m74232c(f62923a);
    }

    /* JADX INFO: renamed from: c */
    private static int m74232c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.vivo.vms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m74263t() {
        Executors.newScheduledThreadPool(1).scheduleWithFixedDelay(new Runnable() { // from class: com.octopus.ad.c.j.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (C17134b.f62942u + C17134b.f62943v + C17134b.f62917A + C17134b.f62920D + C17134b.f62944w + C17134b.f62945x + C17134b.f62919C + C17134b.f62920D + C17134b.f62946y + C17134b.f62947z + C17134b.f62921E + C17134b.f62922F > 0) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("oaid", C17134b.this.m74266a(C17134b.f62942u, C17134b.f62943v, C17134b.f62917A, C17134b.f62918B));
                    contentValues.put("vaid", C17134b.this.m74266a(C17134b.f62944w, C17134b.f62945x, C17134b.f62919C, C17134b.f62920D));
                    contentValues.put("aaid", C17134b.this.m74266a(C17134b.f62946y, C17134b.f62947z, C17134b.f62921E, C17134b.f62922F));
                    C17134b.f62941t.m74219a(7, "vivo", new ContentValues[]{contentValues});
                    int unused = C17134b.f62942u = C17134b.f62943v = C17134b.f62944w = C17134b.f62945x = C17134b.f62946y = C17134b.f62947z = 0;
                    int unused2 = C17134b.f62917A = C17134b.f62918B = C17134b.f62919C = C17134b.f62920D = C17134b.f62921E = C17134b.f62922F = 0;
                }
            }
        }, 600L, 600L, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: a */
    public String m74266a(int i, int i2, int i3, int i4) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i);
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
        stringBuffer.append(i2);
        stringBuffer.append(";");
        stringBuffer.append(i3);
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
        stringBuffer.append(i4);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static C17134b m74221a(Context context) {
        if (f62923a == null) {
            if (context == null) {
                return null;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            f62923a = context;
        }
        if (f62940s == null) {
            synchronized (C17134b.class) {
                try {
                    if (f62940s == null) {
                        f62940s = new C17134b();
                        f62940s.m74263t();
                    }
                } finally {
                }
            }
        }
        return f62940s;
    }

    /* JADX INFO: renamed from: b */
    public static C17134b m74228b(Context context) {
        if (m74226a()) {
            return m74221a(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    private static void m74264u() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        f62931j = handlerThread;
        handlerThread.start();
        f62932k = new Handler(f62931j.getLooper()) { // from class: com.octopus.ad.c.j.b.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 11) {
                    int i = message.getData().getInt("type");
                    try {
                        String strM74218a = C17134b.f62941t.m74218a(i, message.getData().getString("appid"));
                        if (i == 0) {
                            String unused = C17134b.f62933l = strM74218a;
                            C17134b.m74224a(8, C17134b.f62933l);
                        } else if (i == 1) {
                            if (strM74218a != null) {
                                String unused2 = C17134b.f62934m = strM74218a;
                            } else {
                                C17177f.m74453d("VMS_SDK_Client", "get vaid failed");
                            }
                            C17134b.m74224a(9, C17134b.f62934m);
                        } else if (i == 2) {
                            if (strM74218a != null) {
                                String unused3 = C17134b.f62935n = strM74218a;
                            } else {
                                C17177f.m74453d("VMS_SDK_Client", "get aaid failed");
                            }
                            C17134b.m74224a(10, C17134b.f62935n);
                        } else if (i != 3) {
                            if (i == 4) {
                                String unused4 = C17134b.f62937p = strM74218a;
                            } else if (i == 5) {
                                if (strM74218a != null) {
                                    String unused5 = C17134b.f62938q = strM74218a;
                                } else {
                                    C17177f.m74453d("VMS_SDK_Client", "get guid failed");
                                }
                            }
                        } else if (strM74218a != null) {
                            String unused6 = C17134b.f62936o = strM74218a;
                        } else {
                            C17177f.m74453d("VMS_SDK_Client", "get udid failed");
                        }
                    } catch (Exception e) {
                        C17177f.m74453d("VMS_SDK_Client", "readException:" + e.toString());
                    }
                    synchronized (C17134b.f62924c) {
                        C17134b.f62924c.notify();
                    }
                    return;
                }
                C17177f.m74453d("VMS_SDK_Client", "message type valid");
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static boolean m74226a() {
        if (!f62925d) {
            m74265v();
        }
        return f62925d;
    }

    /* JADX INFO: renamed from: b */
    public String m74267b() {
        String str = f62933l;
        if (str != null) {
            m74224a(0, str);
            return f62933l;
        }
        m74234c(0, null);
        if (f62927f == null) {
            m74225a(f62923a, 0, null);
        }
        m74224a(0, f62933l);
        return f62933l;
    }

    /* JADX INFO: renamed from: a */
    public static void m74224a(int i, String str) {
        if (i == 0) {
            if (str == null) {
                f62943v++;
                return;
            } else {
                f62942u++;
                return;
            }
        }
        if (i == 1) {
            if (str == null) {
                f62945x++;
                return;
            } else {
                f62944w++;
                return;
            }
        }
        if (i == 2) {
            if (str == null) {
                f62947z++;
                return;
            } else {
                f62946y++;
                return;
            }
        }
        switch (i) {
            case 8:
                if (str == null) {
                    f62918B++;
                } else {
                    f62917A++;
                }
                break;
            case 9:
                if (str == null) {
                    f62920D++;
                } else {
                    f62919C++;
                }
                break;
            case 10:
                if (str == null) {
                    f62922F++;
                } else {
                    f62921E++;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m74234c(int i, String str) {
        synchronized (f62924c) {
            m74268b(i, str);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                f62924c.wait(2000L);
            } catch (InterruptedException unused) {
                C17177f.m74453d("VMS_SDK_Client", "queryId: lock error");
            }
            if (SystemClock.uptimeMillis() - jUptimeMillis >= 2000) {
                C17177f.m74449a("VMS_SDK_Client", "query timeout");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m74268b(int i, String str) {
        Message messageObtainMessage = f62932k.obtainMessage();
        messageObtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        if (i == 1 || i == 2 || i == 6) {
            bundle.putString("appid", str);
        }
        messageObtainMessage.setData(bundle);
        f62932k.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: v */
    private static void m74265v() {
        f62925d = "1".equals(m74223a(C3756c.f5447c, "0")) || "1".equals(m74223a("persist.sys.identifierid", "0"));
    }

    /* JADX INFO: renamed from: a */
    private static String m74223a(String str, String str2) {
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "0");
            } catch (Exception e) {
                C17177f.m74453d("VMS_SDK_Client", "getProperty: invoke is error" + e.getMessage());
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m74225a(Context context, int i, String str) {
        if (i == 0) {
            if (f62927f == null) {
                f62927f = new C17135c(f62940s, 0, null);
                context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, f62927f);
                return;
            }
            return;
        }
        if (i == 1) {
            if (f62928g == null) {
                f62928g = new C17135c(f62940s, 1, str);
                context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str), false, f62928g);
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        if (f62929h == null) {
            f62929h = new C17135c(f62940s, 2, str);
            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/" + context.getPackageName()), false, f62929h);
        }
    }
}
