package com.p1574uc.webview.base;

import android.os.Bundle;
import com.p1574uc.crashsdk.export.CrashApi;
import com.p1574uc.webview.base.task.C23709d;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.uc.webview.base.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23688b {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f74064a;

    /* JADX INFO: renamed from: b */
    private static volatile Class f74065b;

    /* JADX INFO: renamed from: c */
    private static volatile Object f74066c;

    /* JADX INFO: renamed from: d */
    private static volatile Method f74067d;

    /* JADX INFO: renamed from: a */
    public static void m81543a() {
        try {
            m81550e();
        } catch (Throwable th) {
            Log.m81522w("CrashSdkHelper", "init failed", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81545a(final String str, final String str2) {
        C23709d.m81684b("addHeaderInfo", new Runnable() { // from class: com.uc.webview.base.b.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C23688b.m81550e();
                    C23688b.m81541a(C23688b.f74067d, new Object[]{str, str2});
                    Log.m81515d("CrashSdkHelper", "addHeaderInfo: " + str + "=" + str2);
                } catch (Throwable th) {
                    Log.m81522w("CrashSdkHelper", "addHeaderInfo failed", th);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m81544a(a aVar) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            Iterator<String> it = aVar.f74073d.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next());
                stringBuffer.append("\n");
            }
            stringBuffer.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\nException message:\nBack traces starts.\n");
            stringBuffer.append(Log.m81509a(aVar.f74072c));
            stringBuffer.append("Back traces ends.\n");
            for (String str : aVar.f74074e) {
                stringBuffer.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                stringBuffer.append(str);
                stringBuffer.append("\n");
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("mAddLogcat", aVar.f74070a);
            bundle.putBoolean("mUploadNow", aVar.f74071b);
            bundle.putBoolean("mAddThreadsDump", true);
            bundle.putBoolean("mAddBuildId", true);
            m81540a("generateCustomLog", new Class[]{StringBuffer.class, String.class, Bundle.class}, new Object[]{stringBuffer, "exception", bundle});
            Log.m81515d("CrashSdkHelper", "generateCustomLog size:" + stringBuffer.length());
        } catch (Throwable th) {
            Log.m81522w("CrashSdkHelper", "generateCustomLog failed", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81546a(String str, Callable<String> callable) {
        try {
            m81540a("registerInfoCallback", new Class[]{String.class, Integer.TYPE, Callable.class}, new Object[]{str, 1048593, callable});
            Log.m81515d("CrashSdkHelper", "registerInfoCallback category:" + str + ", logType:1048593");
        } catch (Throwable th) {
            Log.m81522w("CrashSdkHelper", "registerInfoCallback failed", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m81547b() {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) m81540a("getLastExitTypeEx", null, null)).intValue();
            Log.m81515d("CrashSdkHelper", "getLastExitTypeEx result:".concat(String.valueOf(iIntValue)));
            return iIntValue;
        } catch (Throwable th) {
            Log.m81522w("CrashSdkHelper", "getLastExitTypeEx failed", th);
            return iIntValue;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m81542a(String str) {
        Throwable th;
        String str2;
        try {
            str2 = (String) m81540a("getLastExitExtraInfo", new Class[]{String.class}, new Object[]{str});
            try {
                Log.m81515d("CrashSdkHelper", "getLastExitExtraInfo result:".concat(String.valueOf(str2)));
            } catch (Throwable th2) {
                th = th2;
                Log.m81522w("CrashSdkHelper", "getLastExitExtraInfo failed", th);
            }
        } catch (Throwable th3) {
            th = th3;
            str2 = null;
        }
        return str2;
    }

    /* JADX INFO: renamed from: com.uc.webview.base.b$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: c */
        Throwable f74072c;

        /* JADX INFO: renamed from: a */
        public boolean f74070a = true;

        /* JADX INFO: renamed from: b */
        boolean f74071b = false;

        /* JADX INFO: renamed from: d */
        ArrayList<String> f74073d = new ArrayList<>(9);

        /* JADX INFO: renamed from: e */
        ArrayList<String> f74074e = new ArrayList<>(5);

        public a(String str, Throwable th) {
            m81551a("k_ct", "exception");
            m81551a("k_ac", str);
            this.f74072c = th;
        }

        /* JADX INFO: renamed from: a */
        public final a m81551a(String str, String str2) {
            this.f74073d.add(str + ResponseProtocolType.COMMENT + str2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m81552b(String str, String str2) {
            this.f74074e.add(str + ":\n" + str2);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static void m81550e() throws Exception {
        if (f74064a) {
            return;
        }
        synchronized (C23688b.class) {
            try {
                if (f74064a) {
                    return;
                }
                f74064a = true;
                try {
                    int i = CrashApi.$r8$clinit;
                    f74065b = CrashApi.class;
                    f74066c = C23693f.m81556a((Class<?>) CrashApi.class, "getInstance", (Class[]) null, (Object[]) null);
                } catch (Throwable unused) {
                }
                if (f74066c == null) {
                    try {
                        Class<?> cls = Class.forName("com.uc2.crashsdk.export.CrashApi");
                        f74065b = cls;
                        f74066c = C23693f.m81556a(cls, "getInstance", (Class[]) null, (Object[]) null);
                    } catch (Throwable unused2) {
                    }
                }
                if (f74066c == null) {
                    f74065b = null;
                }
                f74067d = C23693f.m81564a((Class<?>) f74065b, "addHeaderInfo", (Class<?>[]) new Class[]{String.class, String.class});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static Object m81540a(String str, Class[] clsArr, Object[] objArr) throws Exception {
        m81550e();
        Method methodM81564a = C23693f.m81564a((Class<?>) f74065b, str, (Class<?>[]) clsArr);
        if (methodM81564a != null) {
            return methodM81564a.invoke(f74066c, objArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m81541a(Method method, Object[] objArr) throws Exception {
        if (method != null) {
            return method.invoke(f74066c, objArr);
        }
        return null;
    }
}
