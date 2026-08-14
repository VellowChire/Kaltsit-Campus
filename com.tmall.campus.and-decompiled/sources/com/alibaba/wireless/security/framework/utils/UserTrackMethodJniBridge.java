package com.alibaba.wireless.security.framework.utils;

import android.content.Context;
import android.os.Process;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTTracker;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.taobao.accs.utl.UTMini;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class UserTrackMethodJniBridge {

    /* JADX INFO: renamed from: a */
    private static Context f4532a;

    /* JADX INFO: renamed from: b */
    private static String f4533b;

    /* JADX INFO: renamed from: c */
    private static volatile int f4534c;

    /* JADX INFO: renamed from: d */
    private static volatile int f4535d;

    /* JADX INFO: renamed from: e */
    private static volatile int f4536e;

    /* JADX INFO: renamed from: f */
    private static volatile int f4537f;

    /* JADX INFO: renamed from: g */
    private static Class f4538g;

    /* JADX INFO: renamed from: h */
    private static Class f4539h;

    /* JADX INFO: renamed from: i */
    private static Class f4540i;

    /* JADX INFO: renamed from: j */
    private static Constructor f4541j;

    /* JADX INFO: renamed from: k */
    private static Method f4542k;

    /* JADX INFO: renamed from: l */
    private static Method f4543l;

    /* JADX INFO: renamed from: m */
    private static Method f4544m;

    /* JADX INFO: renamed from: n */
    private static Method f4545n;

    /* JADX INFO: renamed from: o */
    private static final char[] f4546o = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: a */
    private static synchronized String m2064a() {
        String str;
        try {
            String str2 = f4533b;
            if (str2 == null || str2.length() == 0) {
                f4533b = m2066b();
            }
            str = f4533b;
        } catch (Throwable th) {
            throw th;
        }
        return str.substring(0, str.length() / 8);
    }

    /* JADX INFO: renamed from: a */
    private static String m2065a(String str) {
        if (str != null && str.length() != 0) {
            try {
                return URLEncoder.encode(str, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public static int addUtRecord(String str, int i, int i2, String str2, long j, String str3, String str4, String str5, String str6, String str7) {
        Map map;
        Object objInvoke;
        Object objInvoke2;
        if (utAvaiable() != 0 && str != null && str.length() != 0) {
            if (str2 == null) {
                str2 = "";
            }
            try {
                String strValueOf = String.valueOf(i % 100);
                HashMap map2 = new HashMap();
                map2.put("plugin", String.valueOf(i2));
                map2.put("pid", String.valueOf(Process.myPid()));
                map2.put("tid", String.valueOf(Thread.currentThread().getId()));
                map2.put("time", String.valueOf(j));
                if (f4535d == 0) {
                    f4534c = C3506e.m2091b(f4532a) ? 1 : 0;
                    f4535d = 1;
                }
                map2.put("ui", String.valueOf(f4534c));
                map2.put("sid", m2064a());
                map2.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, m2066b());
                map2.put("msg", m2065a(str3));
                map2.put("rsv1", m2065a(str4));
                map2.put("rsv2", m2065a(str5));
                map2.put("rsv3", m2065a(str6));
                map2.put("rsv4", m2065a(str7));
                Object objNewInstance = f4541j.newInstance("Page_SecurityGuardSDK", Integer.valueOf(UTMini.EVENTID_AGOO), str, str2, strValueOf, map2);
                if (objNewInstance != null && (map = (Map) f4542k.invoke(objNewInstance, new Object[0])) != null && map.size() != 0 && (objInvoke = f4543l.invoke(f4539h, new Object[0])) != null && (objInvoke2 = f4544m.invoke(objInvoke, new Object[0])) != null) {
                    f4545n.invoke(objInvoke2, map);
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private static String m2066b() {
        try {
            String string = UUID.randomUUID().toString();
            String strValueOf = String.valueOf(System.nanoTime());
            return bytesToHex(MessageDigest.getInstance("SHA-1").digest((string + strValueOf).getBytes("UTF-8")));
        } catch (Exception unused) {
            return "";
        }
    }

    public static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = f4546o;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static String getStackTrace(int i, int i2) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace == null || stackTrace.length <= 0 || i <= 0 || i2 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        for (int i4 = 0; i4 < stackTrace.length && i3 < i2 && sb.length() < i; i4++) {
            if (i4 > 1) {
                i3++;
                StackTraceElement stackTraceElement = stackTrace[i4];
                sb.append(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName());
                if (i4 < stackTrace.length - 1) {
                    sb.append("#");
                }
            }
        }
        return sb.toString();
    }

    public static void init(Context context) {
        if (context != null) {
            f4532a = context;
        }
    }

    public static int utAvaiable() {
        if (f4537f == 0) {
            synchronized (UserTrackMethodJniBridge.class) {
                try {
                    if (f4537f == 0) {
                        try {
                            f4538g = UTOriginalCustomHitBuilder.class;
                            int i = UTAnalytics.$r8$clinit;
                            f4539h = UTAnalytics.class;
                            int i2 = UTTracker.PAGE_STATUS_CODE_302;
                            f4540i = UTTracker.class;
                            f4541j = f4538g.getConstructor(String.class, Integer.TYPE, String.class, String.class, String.class, Map.class);
                            f4542k = f4538g.getMethod("build", new Class[0]);
                            f4543l = f4539h.getMethod("getInstance", new Class[0]);
                            f4544m = f4539h.getMethod("getDefaultTracker", new Class[0]);
                            f4545n = f4540i.getMethod("send", Map.class);
                            f4536e = 1;
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                        f4537f = 1;
                    }
                } finally {
                }
            }
        }
        return f4536e;
    }
}
