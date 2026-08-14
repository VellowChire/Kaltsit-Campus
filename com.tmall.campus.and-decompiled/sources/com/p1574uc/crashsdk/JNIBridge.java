package com.p1574uc.crashsdk;

import android.os.Looper;
import android.os.Process;
import com.p1574uc.crashsdk.export.LogType;
import com.p1574uc.crashsdk.p1575a.C23665a;
import com.p1574uc.crashsdk.p1575a.C23670f;
import com.p1574uc.crashsdk.p1575a.C23671g;
import com.p1574uc.crashsdk.p1575a.RunnableC23669e;
import java.io.File;
import java.util.Locale;

/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class JNIBridge {
    public static native boolean nativeAddCachedInfo(String str, String str2);

    public static native int nativeAddCallbackInfo(String str, int i, long j, int i2);

    public static native int nativeAddDumpFile(String str, String str2, boolean z, boolean z2, int i, boolean z3);

    public static native void nativeAddHeaderInfo(String str, String str2);

    public static native boolean nativeChangeState(String str, String str2, boolean z);

    public static native void nativeClientCloseConnection(long j);

    public static native long nativeClientCreateConnection(String str, String str2, String str3, int i);

    public static native int nativeClientWriteData(long j, String str);

    public static native void nativeCloseFile(int i);

    public static native long nativeCmd(int i, long j, String str, Object[] objArr);

    public static native void nativeCrash(int i, int i2);

    public static native int nativeCreateCachedInfo(String str, int i, int i2);

    public static native String nativeDumpThreads(String str, long j);

    public static native int nativeGenerateUnexpLog(long j, int i);

    public static native String nativeGet(int i, long j, String str);

    public static native String nativeGetCallbackInfo(String str, long j, int i, boolean z);

    public static native boolean nativeIsCrashing();

    public static native boolean nativeLockFile(int i, boolean z);

    public static native int nativeLog(int i, String str, String str2);

    public static native int nativeOpenFile(String str);

    public static native long nativeSet(int i, long j, String str, Object[] objArr);

    public static native void nativeSetForeground(boolean z);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static String onNativeEvent(int i, long j, Object[] objArr) {
        switch (i) {
            case 1:
                return String.valueOf(Runtime.getRuntime().maxMemory());
            case 2:
                return C23676e.m81322d();
            case 3:
                if (objArr != null && objArr.length == 2) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        Object obj2 = objArr[1];
                        if (obj2 instanceof String) {
                            return C23676e.m81275a((String) obj, (String) obj2);
                        }
                    }
                }
                return null;
            case 4:
                return C23676e.m81338g();
            case 5:
                C23664a.m81008a(true);
                return null;
            case 6:
                return C23671g.m81096d();
            case 7:
                C23670f.m81069a(2, new RunnableC23669e(102), 8000L);
                C23676e.m81364r();
                return null;
            default:
                return null;
        }
    }

    public static String getCallbackInfo(String str, boolean z) {
        return C23664a.m80999a(str, z);
    }

    private static String getJavaStackTrace(Thread thread, int i) {
        if (i != 0 && i == Process.myPid()) {
            thread = Looper.getMainLooper().getThread();
        }
        if (thread != null) {
            return C23676e.m81278a(thread.getStackTrace(), "getJavaStackTrace").toString();
        }
        return null;
    }

    private static void onCrashLogGenerated(String str, String str2, String str3, boolean z) {
        boolean zEquals = C23676e.m81344h().equals(str2);
        boolean zEquals2 = LogType.NATIVE_TYPE.equals(str3);
        if (!C23676e.m81248F()) {
            if (zEquals && zEquals2) {
                try {
                    C23677f.m81409c(true);
                } catch (Throwable th) {
                    C23671g.m81082a(th);
                }
            }
            str = C23676e.m81274a(str);
        }
        C23675d.m81237a(str, str2, str3);
        if (C23676e.m81248F()) {
            return;
        }
        if (z || (!zEquals && C23678g.m81469s())) {
            C23676e.m81299a(false, false);
        } else if (zEquals) {
            C23676e.m81312b(zEquals2);
        }
    }

    private static void onCrashRestarting() {
        C23675d.m81238a(false);
        C23673b.m81171N();
    }

    private static void addHeaderInfo(String str, String str2) {
        C23664a.m81005a(str, str2);
    }

    private static int registerCurrentThread(String str, int i) {
        return C23664a.m80993a(i, str);
    }

    private static int registerInfoCallback(String str, int i, long j, int i2) {
        return C23664a.m80995a(str, i, null, j, i2);
    }

    private static int addDumpFile(String str, String str2, boolean z, boolean z2, int i, boolean z3) {
        return C23664a.m80996a(str, str2, z, z2, i, z3);
    }

    private static int createCachedInfo(String str, int i, int i2) {
        return C23664a.m80994a(str, i, i2);
    }

    private static int addCachedInfo(String str, String str2) {
        return C23664a.m81009b(str, str2);
    }

    private static boolean generateCustomLog(String str, String str2, long j, String str3, String str4, String str5, String str6) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        return C23676e.m81298a(stringBuffer, str2, j, C23664a.m81015c(str3), C23664a.m81015c(str4), C23664a.m81015c(str5), str6);
    }

    private static void onKillProcess(String str, int i, int i2) {
        String str2 = "onKillProcess. SIG: " + i2;
        if (C23676e.m81292a()) {
            C23665a.m81033b("crashsdk", str2);
        } else {
            C23665a.m81030a("crashsdk", str2);
        }
        StringBuilder sbM81335f = C23676e.m81335f("onKillProcess");
        Locale locale = Locale.US;
        sbM81335f.insert(0, String.format(locale, "State in disk: '%s'\n", C23673b.m81220p()));
        sbM81335f.insert(0, String.format(locale, "SIG: %d, fg: %s, exiting: %s, main process: %s, time: %s\n", Integer.valueOf(i2), Boolean.valueOf(C23673b.m81159B()), Boolean.valueOf(C23673b.m81225u()), Boolean.valueOf(C23673b.m81163F()), C23676e.m81356n()));
        sbM81335f.insert(0, String.format(locale, "Kill PID: %d (%s) by pid: %d (%s) tid: %d (%s)\n", Integer.valueOf(i), C23676e.m81272a(i), Integer.valueOf(Process.myPid()), C23676e.m81272a(Process.myPid()), Integer.valueOf(Process.myTid()), Thread.currentThread().getName()));
        String string = sbM81335f.toString();
        if (C23676e.m81292a()) {
            C23665a.m81033b("crashsdk", string);
        } else {
            C23665a.m81030a("crashsdk", string);
        }
        if (C23673b.m81169L()) {
            return;
        }
        C23671g.m81086a(new File(str), string.getBytes());
    }

    private static String getDatasForClientJavaLog(int i, String str) {
        boolean zEquals = "$all$".equals(str);
        if (i == 1) {
            if (zEquals) {
                return C23664a.m81020h();
            }
            return C23664a.m80998a(str);
        }
        if (i == 2) {
            if (zEquals) {
                return C23664a.m81022j();
            }
            return C23664a.m80999a(str, true);
        }
        if (i == 3) {
            if (zEquals) {
                return C23664a.m81024l();
            }
            return C23664a.m81011b(str);
        }
        if (i == 4) {
            return C23676e.m81326d(str) ? "1" : "0";
        }
        return null;
    }

    private static int onPreClientCustomLog(String str, String str2, boolean z) {
        C23678g.m81445a();
        C23676e.m81291a(false);
        if (C23676e.m81297a(str, str2, z)) {
            return 0;
        }
        C23676e.m81311b(str, str2, z);
        return 1;
    }

    public static long set(int i, boolean z) {
        return nativeSet(i, z ? 1L : 0L, null, null);
    }

    public static long set(int i, long j) {
        return nativeSet(i, j, null, null);
    }

    public static long set(int i, String str) {
        return nativeSet(i, 0L, str, null);
    }

    public static long cmd(int i) {
        return nativeCmd(i, 0L, null, null);
    }

    public static long cmd(int i, String str) {
        return nativeCmd(i, 0L, str, null);
    }
}
