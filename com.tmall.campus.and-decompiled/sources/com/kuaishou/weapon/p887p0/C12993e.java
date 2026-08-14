package com.kuaishou.weapon.p887p0;

import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.e */
/* JADX INFO: loaded from: classes5.dex */
public class C12993e {

    /* JADX INFO: renamed from: a */
    public static final int f54631a = 0;

    /* JADX INFO: renamed from: b */
    public static final int f54632b = 1;

    /* JADX INFO: renamed from: c */
    public static final int f54633c = 2;

    /* JADX INFO: renamed from: d */
    public static final int f54634d = 3;

    /* JADX INFO: renamed from: e */
    public static final int f54635e = -1;

    /* JADX INFO: renamed from: f */
    public static int f54636f = -1;

    /* JADX INFO: renamed from: g */
    static ThreadLocal<StringBuilder> f54637g = new ThreadLocal<>();

    /* JADX INFO: renamed from: h */
    private static int f54638h;

    /* JADX INFO: renamed from: d */
    public static void m58580d(String str) {
    }

    /* JADX INFO: renamed from: a */
    private static void m58573a(int i, String str) {
        String string;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length < 3) {
            if (i == 0) {
                Log.i("WeaponSDK", str);
                return;
            } else if (i == 1) {
                Log.d("WeaponSDK", str);
                return;
            } else {
                if (i != 2) {
                    return;
                }
                Log.e("WeaponSDK", str);
                return;
            }
        }
        String fileName = stackTrace[2].getFileName();
        int lineNumber = stackTrace[2].getLineNumber();
        String methodName = stackTrace[2].getMethodName();
        if (fileName.length() > 5) {
            fileName = fileName.substring(0, fileName.length() - 5);
        }
        StringBuilder sb = f54637g.get();
        if (sb == null) {
            sb = new StringBuilder();
            f54637g.set(sb);
        }
        synchronized (sb) {
            sb.setLength(0);
            sb.append("[");
            sb.append(f54638h);
            sb.append("][");
            sb.append(fileName);
            sb.append(':');
            sb.append(lineNumber);
            sb.append('.');
            sb.append(methodName);
            sb.append("] ");
            sb.append(str);
            string = sb.toString();
            f54638h++;
        }
        if (i == 0) {
            Log.i("WeaponSDK", string);
        } else if (i == 1) {
            Log.d("WeaponSDK", string);
        } else {
            if (i != 2) {
                return;
            }
            Log.e("WeaponSDK", string);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58574a(String str) {
        int i = f54636f;
        if (i == -1 || i == 0) {
            m58573a(0, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58575a(String str, Throwable th) {
        int i = f54636f;
        if (i == -1 || i == 0) {
            m58573a(0, str + "\n" + m58572a(th));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m58576b(String str) {
        int i = f54636f;
        if (i == -1 || i == 0 || i == 1) {
            m58573a(1, str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m58577b(String str, Throwable th) {
        int i = f54636f;
        if (i == -1 || i == 0 || i == 1) {
            m58573a(1, str + "\n" + m58572a(th));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m58578c(String str) {
        int i = f54636f;
        if (i == -1 || i == 0 || i == 1 || i == 2) {
            m58573a(2, str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m58579c(String str, Throwable th) {
        int i = f54636f;
        if (i == -1 || i == 0 || i == 1 || i == 2) {
            m58573a(2, str + "\n" + m58572a(th));
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m58572a(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
