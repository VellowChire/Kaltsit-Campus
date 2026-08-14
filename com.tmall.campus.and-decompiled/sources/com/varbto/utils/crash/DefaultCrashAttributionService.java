package com.varbto.utils.crash;

import android.os.Process;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultCrashAttributionService implements CrashAttributionService {

    /* JADX INFO: renamed from: a */
    public static final String[] f75574a = {"com.anythink"};

    /* JADX INFO: renamed from: b */
    public static final String[] f75575b = {"com.google.gms.ads"};

    /* JADX INFO: renamed from: a */
    public static String m83341a(StackTraceElement[] stackTraceElementArr, String[] strArr) {
        int iMin = Math.min(stackTraceElementArr.length, 8);
        for (int i = 0; i < iMin; i++) {
            String className = stackTraceElementArr[i].getClassName();
            for (String str : strArr) {
                if (className != null && className.startsWith(str)) {
                    return str;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m83342b(StackTraceElement[] stackTraceElementArr, String[] strArr) {
        if (stackTraceElementArr != null && stackTraceElementArr.length != 0) {
            int iMin = Math.min(stackTraceElementArr.length, 8);
            for (int i = 0; i < iMin; i++) {
                String className = stackTraceElementArr[i].getClassName();
                for (String str : strArr) {
                    if (className != null && className.startsWith(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.varbto.utils.crash.CrashAttributionService
    public CrashReport process(Throwable th) {
        boolean z;
        boolean z2;
        String strM83341a;
        EnumC23966a enumC23966a;
        int i;
        String strM83341a2;
        EnumC23966a enumC23966a2;
        String str;
        int i2;
        if (th == null) {
            HashMap map = new HashMap();
            map.put("thread", Thread.currentThread().getName());
            return new CrashReport("CRASH-" + System.currentTimeMillis(), EnumC23966a.UNKNOWN, 0, null, "None", map);
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        String[] strArr = f75574a;
        boolean zM83342b = m83342b(stackTrace, strArr);
        String[] strArr2 = f75575b;
        boolean zM83342b2 = m83342b(stackTrace, strArr2);
        Throwable cause = th.getCause();
        while (true) {
            z = false;
            if (cause == null) {
                z2 = false;
                break;
            }
            if (m83342b(cause.getStackTrace(), strArr)) {
                z2 = true;
                break;
            }
            cause = cause.getCause();
        }
        Throwable cause2 = th.getCause();
        while (true) {
            if (cause2 == null) {
                break;
            }
            if (m83342b(cause2.getStackTrace(), strArr2)) {
                z = true;
                break;
            }
            cause2 = cause2.getCause();
        }
        String str2 = "SDK";
        if (zM83342b) {
            enumC23966a = EnumC23966a.S;
            strM83341a = m83341a(stackTrace, strArr);
            i = 90;
        } else {
            if (zM83342b2) {
                EnumC23966a enumC23966a3 = EnumC23966a.B;
                strM83341a2 = m83341a(stackTrace, strArr2);
                enumC23966a2 = enumC23966a3;
                str = "Network";
                i2 = 85;
                HashMap map2 = new HashMap();
                map2.put("thread", Thread.currentThread().getName());
                map2.put("process", Process.myUid() + "");
                map2.put("exception", th.getClass().getName());
                return new CrashReport("CRASH-" + System.currentTimeMillis(), enumC23966a2, i2, strM83341a2, str, map2);
            }
            strM83341a = null;
            if (z2) {
                enumC23966a = EnumC23966a.A;
                Throwable cause3 = th.getCause();
                while (true) {
                    if (cause3 == null) {
                        i = 70;
                        break;
                    }
                    String strM83341a3 = m83341a(cause3.getStackTrace(), strArr);
                    if (strM83341a3 != null) {
                        i = 70;
                        strM83341a = strM83341a3;
                        break;
                    }
                    cause3 = cause3.getCause();
                }
            } else if (z) {
                EnumC23966a enumC23966a4 = EnumC23966a.C;
                Throwable cause4 = th.getCause();
                while (true) {
                    if (cause4 == null) {
                        str2 = "Network";
                        break;
                    }
                    String strM83341a4 = m83341a(cause4.getStackTrace(), strArr2);
                    if (strM83341a4 != null) {
                        str2 = "Network";
                        strM83341a = strM83341a4;
                        break;
                    }
                    cause4 = cause4.getCause();
                }
                enumC23966a = enumC23966a4;
                i = 60;
            } else {
                enumC23966a = EnumC23966a.UNKNOWN;
                str2 = "None";
                i = 40;
            }
        }
        strM83341a2 = strM83341a;
        i2 = i;
        enumC23966a2 = enumC23966a;
        str = str2;
        HashMap map22 = new HashMap();
        map22.put("thread", Thread.currentThread().getName());
        map22.put("process", Process.myUid() + "");
        map22.put("exception", th.getClass().getName());
        return new CrashReport("CRASH-" + System.currentTimeMillis(), enumC23966a2, i2, strM83341a2, str, map22);
    }
}
