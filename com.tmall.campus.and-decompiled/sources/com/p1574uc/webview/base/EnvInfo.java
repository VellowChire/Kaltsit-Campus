package com.p1574uc.webview.base;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.p1574uc.webview.base.C23695h;
import com.p1574uc.webview.base.annotations.Reflection;
import com.p1574uc.webview.base.build.CoreType;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.UUID;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class EnvInfo {

    /* JADX INFO: renamed from: a */
    private static final Object f74034a = new Object();

    /* JADX INFO: renamed from: b */
    private static volatile Context f74035b;

    /* JADX INFO: renamed from: c */
    private static volatile Context f74036c;

    /* JADX INFO: renamed from: d */
    private static volatile Boolean f74037d;

    /* JADX INFO: renamed from: e */
    private static volatile Pair<Boolean, String> f74038e;

    /* JADX INFO: renamed from: a */
    public static boolean m81478a() {
        return GlobalSettings.getBoolValue(96);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81481b() {
        return !GlobalSettings.getBoolValue(13);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m81483c() {
        int i = CoreType.CORE_THICK;
        int i2 = CoreType.Type;
        return i == i2 || CoreType.CORE_THICK_7Z == i2 || CoreType.CORE_THICK_ZIP == i2;
    }

    /* JADX INFO: renamed from: a */
    public static void m81477a(Context context) {
        if (f74035b != null || context == null) {
            return;
        }
        f74035b = context.getApplicationContext();
        if (f74036c == null || f74035b.equals(f74036c)) {
            return;
        }
        Log.e("EnvInfo", "setContext(" + f74035b + "), it is != " + f74036c);
    }

    @Reflection
    public static Context getContext() {
        if (f74035b == null) {
            if (f74036c == null) {
                try {
                    f74036c = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
                } catch (Throwable unused) {
                }
            }
            Log.w("EnvInfo", "call getContext() before setContext(), return context from ActivityThread - " + f74036c);
            return f74036c;
        }
        return f74035b;
    }

    /* JADX INFO: renamed from: d */
    public static String m81484d() {
        return getContext().getApplicationInfo().nativeLibraryDir;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81482b(Context context) {
        return context == null || (context.getApplicationInfo().flags & 268435456) != 0;
    }

    /* JADX INFO: renamed from: e */
    public static String m81485e() {
        return GlobalSettings.getStringValue(212);
    }

    /* JADX INFO: renamed from: f */
    public static String m81486f() {
        if (f74035b != null) {
            return f74035b.getPackageName();
        }
        return null;
    }

    @Reflection
    public static boolean isSupportedCoreVersion(String str, String str2, String str3, String str4, String str5) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        try {
            Log.m81515d(str, "sdkVer: " + str2 + " (minSupportCoreVer: " + str3 + ")");
            Log.m81515d(str, "coreVer: " + str4 + " (minSupportSdkVer: " + str5 + ")");
            int[] iArrM81479a = m81479a(str4);
            int[] iArrM81479a2 = m81479a(str3);
            if (iArrM81479a != null && iArrM81479a2 != null) {
                int i9 = iArrM81479a[0];
                int i10 = iArrM81479a2[0];
                if (i9 >= i10 && (i9 != i10 || ((i5 = iArrM81479a[1]) >= (i6 = iArrM81479a2[1]) && (i5 != i6 || ((i7 = iArrM81479a[2]) >= (i8 = iArrM81479a2[2]) && (i7 != i8 || iArrM81479a[3] >= iArrM81479a2[3])))))) {
                    int[] iArrM81479a3 = m81479a(str2);
                    int[] iArrM81479a4 = m81479a(str5);
                    if (iArrM81479a3 != null && iArrM81479a4 != null) {
                        int i11 = iArrM81479a3[0];
                        int i12 = iArrM81479a4[0];
                        if (i11 >= i12 && (i11 != i12 || ((i = iArrM81479a3[1]) >= (i2 = iArrM81479a4[1]) && (i != i2 || ((i3 = iArrM81479a3[2]) >= (i4 = iArrM81479a4[2]) && (i3 != i4 || iArrM81479a3[3] >= iArrM81479a4[3])))))) {
                            return true;
                        }
                        Log.m81515d(str, "minSupportSdkVer failed");
                    }
                    return false;
                }
                Log.m81515d(str, "minSupportCoreVer failed");
            }
            return false;
        } catch (Throwable th) {
            Log.m81522w(str, "parseVer failed", th);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m81488h() {
        boolean zBooleanValue;
        if (f74038e != null) {
            return ((Boolean) f74038e.first).booleanValue();
        }
        synchronized (f74034a) {
            try {
                if (f74038e == null) {
                    boolean z = false;
                    z = false;
                    z = false;
                    z = false;
                    C23679a c23679a = new C23679a(z ? (byte) 1 : (byte) 0);
                    if ("1".equals(c23679a.m81500b("ro.kernel.qemu")) || "1".equals(c23679a.m81500b("ro.boot.qemu"))) {
                        c23679a.f74039a = "qemu";
                    } else if (C23679a.m81498a("vbox")) {
                        c23679a.f74039a = "vbox";
                    } else if (!GlobalSettings.getBoolValue(92)) {
                        z = true;
                    } else if (C23679a.m81498a("x86")) {
                        c23679a.f74039a = "hf-x86";
                    } else {
                        String[] strArrM81499a = c23679a.m81499a();
                        if (strArrM81499a != null && strArrM81499a.length > 0) {
                            for (String str : strArrM81499a) {
                                if (!TextUtils.isEmpty(str) && str.contains("x86")) {
                                    c23679a.f74039a = "abi-x86";
                                    break;
                                }
                            }
                            z = true;
                        }
                    }
                    f74038e = new Pair<>(Boolean.valueOf(z), c23679a.f74039a);
                }
                zBooleanValue = ((Boolean) f74038e.first).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: i */
    public static String m81489i() {
        if (f74038e != null) {
            return (String) f74038e.second;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static int[] m81479a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 3) {
            return new int[]{Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3])};
        }
        return null;
    }

    @Reflection
    public static boolean is64Bit() {
        boolean zBooleanValue;
        if (f74037d != null) {
            return f74037d.booleanValue();
        }
        synchronized (f74034a) {
            try {
                if (f74037d == null) {
                    f74037d = Boolean.valueOf(m81497q());
                    StringBuilder sb = new StringBuilder("runningIn: ");
                    sb.append(f74037d.booleanValue() ? "64" : "32");
                    sb.append("bit");
                    Log.m81515d("EnvInfo", sb.toString());
                }
                zBooleanValue = f74037d.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: a */
    public static String[][] m81480a(ClassLoader classLoader) {
        StringBuilder sb = new StringBuilder("com.uc.webview.base.build.NativeLibrariesArm");
        sb.append(is64Bit() ? "64" : "32");
        try {
            return (String[][]) C23693f.m81557a(classLoader, sb.toString(), "LIBRARIES");
        } catch (Throwable th) {
            ErrorCode.NATIVE_LIBRARIES_MISSING.report(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    private static boolean m81497q() {
        return Process.is64Bit();
    }

    /* JADX INFO: renamed from: j */
    public static boolean m81490j() {
        if (f74035b == null) {
            return false;
        }
        switch (f74035b.getPackageName().hashCode()) {
            case -2086095549:
            case 270694045:
            case 1191029559:
            case 1335515207:
            case 1855462465:
            case 2049668591:
                break;
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static String m81491k() {
        String str = Build.MODEL;
        return !TextUtils.isEmpty(str) ? str.trim().replaceAll("[`|=]", "") : str;
    }

    /* JADX INFO: renamed from: l */
    public static String m81492l() {
        String str = Build.BRAND;
        return !TextUtils.isEmpty(str) ? str.trim().replaceAll("[`|=]", "") : str;
    }

    /* JADX INFO: renamed from: m */
    public static String m81493m() {
        return C23681c.m81503a();
    }

    /* JADX INFO: renamed from: n */
    public static String m81494n() {
        return C23682d.m81504a();
    }

    /* JADX INFO: renamed from: com.uc.webview.base.EnvInfo$c */
    /* JADX INFO: compiled from: U4Source */
    public static class C23681c {

        /* JADX INFO: renamed from: a */
        private static volatile String f74043a;

        private C23681c() {
        }

        /* JADX INFO: renamed from: a */
        public static String m81503a() {
            if (TextUtils.isEmpty(f74043a) && EnvInfo.f74035b != null) {
                synchronized (C23681c.class) {
                    try {
                        if (TextUtils.isEmpty(f74043a)) {
                            String strM81581c = C23695h.m81581c(AlipayConstant.SSO_ALIPAY_UUID_KEY);
                            if (TextUtils.isEmpty(strM81581c)) {
                                strM81581c = UUID.randomUUID().toString();
                                C23695h.a aVarM81572a = C23695h.m81572a();
                                if (aVarM81572a != null) {
                                    aVarM81572a.mo81589a(AlipayConstant.SSO_ALIPAY_UUID_KEY, strM81581c).mo81591a();
                                }
                            }
                            f74043a = strM81581c;
                        }
                    } finally {
                    }
                }
            }
            return f74043a;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.EnvInfo$d */
    /* JADX INFO: compiled from: U4Source */
    public static class C23682d {

        /* JADX INFO: renamed from: a */
        private static volatile String f74044a;

        private C23682d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0094 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:6:0x000b, B:8:0x0013, B:12:0x0019, B:14:0x0025, B:15:0x0027, B:17:0x002a, B:19:0x0030, B:21:0x0032, B:23:0x0050, B:32:0x0068, B:34:0x0094, B:35:0x0099, B:29:0x0061, B:38:0x009c, B:39:0x009f, B:22:0x0036, B:28:0x005a), top: B:44:0x000b, inners: #1, #2 }] */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static String m81504a() {
            String str;
            if (TextUtils.isEmpty(f74044a)) {
                synchronized (C23682d.class) {
                    try {
                        if (TextUtils.isEmpty(f74044a)) {
                            String stringValue = GlobalSettings.getStringValue(183);
                            if (TextUtils.isEmpty(stringValue)) {
                                if (EnvInfo.f74035b != null) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    try {
                                        str = (String) C23693f.m81570b("com.ta.utdid2.device.UTDevice", "getUtdid", new Class[]{Context.class}, new Object[]{EnvInfo.f74035b});
                                    } catch (Throwable unused) {
                                        str = null;
                                        try {
                                            Log.m81515d("EnvInfo", "initUtdid reflect failed");
                                            if (TextUtils.isEmpty(null)) {
                                            }
                                            Log.m81515d("EnvInfo", "initUtdid:" + str + " cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                            f74044a = str;
                                            if (!"null".equals(f74044a)) {
                                            }
                                        } finally {
                                            TextUtils.isEmpty(null);
                                        }
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        str = "null";
                                    }
                                    Log.m81515d("EnvInfo", "initUtdid:" + str + " cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                    f74044a = str;
                                    if (!"null".equals(f74044a)) {
                                        GlobalSettings.setValue(183, f74044a);
                                    }
                                }
                            } else {
                                f74044a = stringValue;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f74044a;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.EnvInfo$a */
    /* JADX INFO: compiled from: U4Source */
    public static class C23679a {

        /* JADX INFO: renamed from: a */
        String f74039a;

        /* JADX INFO: renamed from: b */
        private String[] f74040b;

        /* JADX INFO: renamed from: c */
        private Method f74041c;

        private C23679a() {
        }

        public /* synthetic */ C23679a(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static boolean m81498a(String str) {
            String str2 = Build.HARDWARE;
            if (!TextUtils.isEmpty(str2) && str2.contains(str)) {
                return true;
            }
            String str3 = Build.FINGERPRINT;
            return !TextUtils.isEmpty(str3) && str3.contains(str);
        }

        /* JADX INFO: renamed from: a */
        public final String[] m81499a() {
            String[] strArrSplit;
            String[] strArr = this.f74040b;
            if (strArr != null) {
                return strArr;
            }
            HashSet hashSet = new HashSet();
            String property = System.getProperty("os.arch");
            if (!TextUtils.isEmpty(property)) {
                hashSet.add(property.toLowerCase());
            }
            String str = Build.CPU_ABI;
            if (!TextUtils.isEmpty(str)) {
                hashSet.add(str.toLowerCase());
            }
            try {
                strArrSplit = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            } catch (Throwable unused) {
                strArrSplit = null;
            }
            String strM81500b = m81500b("ro.product.cpu.abi");
            if (!TextUtils.isEmpty(strM81500b)) {
                hashSet.add(strM81500b.toLowerCase());
            }
            if (strArrSplit == null) {
                String strM81500b2 = m81500b("ro.product.cpu.abilist");
                if (!TextUtils.isEmpty(strM81500b2)) {
                    strArrSplit = strM81500b2.toLowerCase().split(SymbolExpUtil.SYMBOL_COMMA);
                }
            }
            if (strArrSplit != null) {
                try {
                    if (strArrSplit.length != 0) {
                        for (String str2 : strArrSplit) {
                            hashSet.add(str2.toLowerCase());
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            String[] strArr2 = hashSet.isEmpty() ? null : (String[]) hashSet.toArray(new String[0]);
            this.f74040b = strArr2;
            return strArr2;
        }

        /* JADX INFO: renamed from: b */
        public final String m81500b(String str) {
            try {
                if (this.f74041c == null) {
                    this.f74041c = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
                }
                return (String) this.f74041c.invoke(null, str);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.EnvInfo$b */
    /* JADX INFO: compiled from: U4Source */
    public static class C23680b {

        /* JADX INFO: renamed from: a */
        private static final String f74042a = m81502b();

        /* JADX INFO: renamed from: b */
        private static String m81502b() {
            if (Build.VERSION.SDK_INT < 28) {
                try {
                    try {
                        return (String) Class.forName("android.app.ActivityThread").getMethod("currentProcessName", new Class[0]).invoke(null, new Object[0]);
                    } catch (Throwable unused) {
                        Class<?> cls = Class.forName("android.app.ActivityThread");
                        return (String) cls.getMethod("getProcessName", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]), new Object[0]);
                    }
                } catch (Throwable unused2) {
                    Context context = EnvInfo.getContext();
                    if (context != null) {
                        int iMyPid = Process.myPid();
                        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                            if (runningAppProcessInfo.pid == iMyPid) {
                                return runningAppProcessInfo.processName;
                            }
                        }
                        return "";
                    }
                    return "";
                }
            }
            return Application.getProcessName();
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m81495o() {
        return !C23680b.f74042a.contains(SymbolExpUtil.SYMBOL_COLON);
    }

    @Reflection
    public static String getProcessName() {
        return C23680b.f74042a;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m81487g() {
        String strM81486f = m81486f();
        return !TextUtils.isEmpty(strM81486f) && 1855462465 == strM81486f.hashCode();
    }
}
