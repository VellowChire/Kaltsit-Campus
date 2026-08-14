package com.alipay.sdk.p048m.p080p0;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: renamed from: com.alipay.sdk.m.p0.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3756c {

    /* JADX INFO: renamed from: A */
    public static String f5442A = null;

    /* JADX INFO: renamed from: B */
    public static volatile C3756c f5443B = null;

    /* JADX INFO: renamed from: C */
    public static volatile C3755b f5444C = null;

    /* JADX INFO: renamed from: a */
    public static final String f5445a = "VMS_IDLG_SDK_Client";

    /* JADX INFO: renamed from: b */
    public static final String f5446b = "content://com.vivo.vms.IdProvider/IdentifierId";

    /* JADX INFO: renamed from: c */
    public static final String f5447c = "persist.sys.identifierid.supported";

    /* JADX INFO: renamed from: d */
    public static final String f5448d = "appid";

    /* JADX INFO: renamed from: e */
    public static final String f5449e = "type";

    /* JADX INFO: renamed from: f */
    public static final String f5450f = "OAID";

    /* JADX INFO: renamed from: g */
    public static final String f5451g = "VAID";

    /* JADX INFO: renamed from: h */
    public static final String f5452h = "AAID";

    /* JADX INFO: renamed from: i */
    public static final int f5453i = 0;

    /* JADX INFO: renamed from: j */
    public static final int f5454j = 1;

    /* JADX INFO: renamed from: k */
    public static final int f5455k = 2;

    /* JADX INFO: renamed from: l */
    public static final int f5456l = 4;

    /* JADX INFO: renamed from: m */
    public static final int f5457m = 11;

    /* JADX INFO: renamed from: n */
    public static final int f5458n = 2000;

    /* JADX INFO: renamed from: o */
    public static Context f5459o = null;

    /* JADX INFO: renamed from: p */
    public static boolean f5460p = false;

    /* JADX INFO: renamed from: q */
    public static C3757d f5461q;

    /* JADX INFO: renamed from: r */
    public static C3757d f5462r;

    /* JADX INFO: renamed from: s */
    public static C3757d f5463s;

    /* JADX INFO: renamed from: t */
    public static Object f5464t = new Object();

    /* JADX INFO: renamed from: u */
    public static HandlerThread f5465u;

    /* JADX INFO: renamed from: v */
    public static Handler f5466v;

    /* JADX INFO: renamed from: w */
    public static String f5467w;

    /* JADX INFO: renamed from: x */
    public static String f5468x;

    /* JADX INFO: renamed from: y */
    public static String f5469y;

    /* JADX INFO: renamed from: z */
    public static String f5470z;

    /* JADX INFO: renamed from: com.alipay.sdk.m.p0.c$a */
    public static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 11) {
                Log.e(C3756c.f5445a, "message type valid");
                return;
            }
            String unused = C3756c.f5467w = C3756c.f5444C.m2824a(message.getData().getInt("type"), message.getData().getString("appid"));
            synchronized (C3756c.f5464t) {
                C3756c.f5464t.notify();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3756c m2825a(Context context) {
        if (f5443B == null) {
            synchronized (C3756c.class) {
                f5459o = context.getApplicationContext();
                f5443B = new C3756c();
            }
        }
        if (f5444C == null) {
            synchronized (C3756c.class) {
                f5459o = context.getApplicationContext();
                m2833g();
                f5444C = new C3755b(f5459o);
                m2832f();
            }
        }
        return f5443B;
    }

    /* JADX INFO: renamed from: f */
    public static void m2832f() {
        f5460p = "1".equals(m2826a(f5447c, "0"));
    }

    /* JADX INFO: renamed from: g */
    public static void m2833g() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        f5465u = handlerThread;
        handlerThread.start();
        f5466v = new a(f5465u.getLooper());
    }

    /* JADX INFO: renamed from: b */
    public String m2838b(String str) {
        if (!m2839c()) {
            return null;
        }
        String str2 = f5469y;
        if (str2 != null) {
            return str2;
        }
        m2836a(1, str);
        if (f5462r == null && f5469y != null) {
            m2827a(f5459o, 1, str);
        }
        return f5469y;
    }

    /* JADX INFO: renamed from: c */
    public boolean m2839c() {
        return f5460p;
    }

    /* JADX INFO: renamed from: b */
    public String m2837b() {
        if (!m2839c()) {
            return null;
        }
        m2836a(4, (String) null);
        return f5442A;
    }

    /* JADX INFO: renamed from: b */
    private void m2828b(int i, String str) {
        Message messageObtainMessage = f5466v.obtainMessage();
        messageObtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        if (i == 1 || i == 2) {
            bundle.putString("appid", str);
        }
        messageObtainMessage.setData(bundle);
        f5466v.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: a */
    public String m2834a() {
        if (!m2839c()) {
            return null;
        }
        String str = f5468x;
        if (str != null) {
            return str;
        }
        m2836a(0, (String) null);
        if (f5461q == null) {
            m2827a(f5459o, 0, null);
        }
        return f5468x;
    }

    /* JADX INFO: renamed from: a */
    public String m2835a(String str) {
        if (!m2839c()) {
            return null;
        }
        String str2 = f5470z;
        if (str2 != null) {
            return str2;
        }
        m2836a(2, str);
        if (f5463s == null && f5470z != null) {
            m2827a(f5459o, 2, str);
        }
        return f5470z;
    }

    /* JADX INFO: renamed from: a */
    public void m2836a(int i, String str) {
        synchronized (f5464t) {
            m2828b(i, str);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                f5464t.wait(2000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (SystemClock.uptimeMillis() - jUptimeMillis >= 2000) {
                Log.d(f5445a, "query timeout");
            } else if (i == 0) {
                f5468x = f5467w;
                f5467w = null;
            } else if (i != 1) {
                if (i == 2) {
                    String str2 = f5467w;
                    if (str2 != null) {
                        f5470z = str2;
                        f5467w = null;
                    } else {
                        Log.e(f5445a, "get aaid failed");
                    }
                } else if (i != 4) {
                }
                f5442A = f5467w;
                f5467w = null;
            } else {
                String str3 = f5467w;
                if (str3 != null) {
                    f5469y = str3;
                    f5467w = null;
                } else {
                    Log.e(f5445a, "get vaid failed");
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2826a(String str, String str2) {
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
            } catch (Exception e) {
                e.printStackTrace();
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2827a(Context context, int i, String str) {
        if (i == 0) {
            f5461q = new C3757d(f5443B, 0, null);
            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, f5461q);
            return;
        }
        if (i == 1) {
            f5462r = new C3757d(f5443B, 1, str);
            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str), false, f5462r);
            return;
        }
        if (i != 2) {
            return;
        }
        f5463s = new C3757d(f5443B, 2, str);
        context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_" + str), false, f5463s);
    }
}
