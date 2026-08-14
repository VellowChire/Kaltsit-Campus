package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes5.dex */
public class LogsUtil {

    /* JADX INFO: renamed from: k */
    private static final Pattern f53933k = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    /* JADX INFO: renamed from: l */
    private static final char f53934l = '*';

    /* JADX INFO: renamed from: m */
    private static final int f53935m = 2;

    /* JADX INFO: renamed from: a */
    private static String m57565a(String str, boolean z) {
        StringBuilder sb = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            if (z) {
                sb.append(m57563a(str));
            } else {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static String m57564a(String str, String str2) {
        StringBuilder sb = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(m57563a(str2));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static void m57573d(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(str, m57565a(str2, z));
    }

    /* JADX INFO: renamed from: d */
    public static void m57569d(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.d(str, m57564a(str2, str3));
    }

    /* JADX INFO: renamed from: d */
    public static void m57570d(String str, String str2, String str3, Throwable th) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.d(str, m57564a(str2, str3), m57566a(th));
    }

    /* JADX INFO: renamed from: d */
    public static void m57568d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(str, m57565a(str2, false));
    }

    /* JADX INFO: renamed from: d */
    public static void m57572d(String str, String str2, Throwable th, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(str, m57565a(str2, z), m57566a(th));
    }

    /* JADX INFO: renamed from: d */
    public static void m57571d(String str, String str2, Throwable th) {
        if (TextUtils.isEmpty(str2) && th == null) {
            return;
        }
        Log.d(str, m57565a(str2, false), m57566a(th));
    }

    /* JADX INFO: renamed from: i */
    public static void m57585i(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, m57565a(str2, z));
    }

    /* JADX INFO: renamed from: i */
    public static void m57581i(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.i(str, m57564a(str2, str3));
    }

    /* JADX INFO: renamed from: i */
    public static void m57582i(String str, String str2, String str3, Throwable th) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.i(str, m57564a(str2, str3), m57566a(th));
    }

    /* JADX INFO: renamed from: i */
    public static void m57580i(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, m57565a(str2, false));
    }

    /* JADX INFO: renamed from: i */
    public static void m57584i(String str, String str2, Throwable th, boolean z) {
        if (TextUtils.isEmpty(str2) && th == null) {
            return;
        }
        Log.i(str, m57565a(str2, z), m57566a(th));
    }

    /* JADX INFO: renamed from: i */
    public static void m57583i(String str, String str2, Throwable th) {
        if (TextUtils.isEmpty(str2) && th == null) {
            return;
        }
        Log.i(str, m57565a(str2, false), m57566a(th));
    }

    /* JADX INFO: renamed from: w */
    public static void m57591w(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, m57565a(str2, z));
    }

    /* JADX INFO: renamed from: w */
    public static void m57587w(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.w(str, m57564a(str2, str3));
    }

    /* JADX INFO: renamed from: w */
    public static void m57588w(String str, String str2, String str3, Throwable th) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.w(str, m57564a(str2, str3), m57566a(th));
    }

    /* JADX INFO: renamed from: w */
    public static void m57586w(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, m57565a(str2, false));
    }

    /* JADX INFO: renamed from: w */
    public static void m57590w(String str, String str2, Throwable th, boolean z) {
        if (TextUtils.isEmpty(str2) && th == null) {
            return;
        }
        Log.w(str, m57565a(str2, z), m57566a(th));
    }

    /* JADX INFO: renamed from: w */
    public static void m57589w(String str, String str2, Throwable th) {
        if (TextUtils.isEmpty(str2) && th == null) {
            return;
        }
        Log.w(str, m57565a(str2, false), m57566a(th));
    }

    /* JADX INFO: renamed from: e */
    public static void m57579e(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, m57565a(str2, z));
    }

    /* JADX INFO: renamed from: e */
    public static void m57575e(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.e(str, m57564a(str2, str3));
    }

    /* JADX INFO: renamed from: e */
    public static void m57576e(String str, String str2, String str3, Throwable th) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.e(str, m57564a(str2, str3), m57566a(th));
    }

    /* JADX INFO: renamed from: e */
    public static void m57574e(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, m57565a(str2, false));
    }

    /* JADX INFO: renamed from: e */
    public static void m57578e(String str, String str2, Throwable th, boolean z) {
        if (TextUtils.isEmpty(str2) && th == null) {
            return;
        }
        Log.e(str, m57565a(str2, z), m57566a(th));
    }

    /* JADX INFO: renamed from: e */
    public static void m57577e(String str, String str2, Throwable th) {
        if (TextUtils.isEmpty(str2) && th == null) {
            return;
        }
        Log.e(str, m57565a(str2, false), m57566a(th));
    }

    /* JADX INFO: renamed from: a */
    private static String m57563a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i = 1;
        if (1 == length) {
            return String.valueOf(f53934l);
        }
        StringBuilder sb = new StringBuilder(length);
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (f53933k.matcher(String.valueOf(cCharAt)).matches()) {
                if (i % 2 == 0) {
                    cCharAt = '*';
                }
                i++;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static Throwable m57566a(Throwable th) {
        if (th == null) {
            return null;
        }
        C12781a c12781a = new C12781a(th);
        c12781a.setStackTrace(th.getStackTrace());
        c12781a.setMessage(m57567b(th.getMessage()));
        Throwable cause = th.getCause();
        C12781a c12781a2 = c12781a;
        while (cause != null) {
            C12781a c12781a3 = new C12781a(cause);
            c12781a3.setStackTrace(cause.getStackTrace());
            c12781a3.setMessage(m57567b(cause.getMessage()));
            c12781a2.m57592b(c12781a3);
            cause = cause.getCause();
            c12781a2 = c12781a3;
        }
        return c12781a;
    }

    /* JADX INFO: renamed from: b */
    private static String m57567b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (i % 2 == 0) {
                charArray[i] = f53934l;
            }
        }
        return new String(charArray);
    }

    /* JADX INFO: renamed from: com.huawei.secure.android.common.util.LogsUtil$a */
    public static class C12781a extends Throwable {
        private static final long serialVersionUID = 7129050843360571879L;

        /* JADX INFO: renamed from: n */
        private String f53936n;

        /* JADX INFO: renamed from: o */
        private Throwable f53937o;

        /* JADX INFO: renamed from: p */
        private Throwable f53938p;

        public C12781a(Throwable th) {
            this.f53938p = th;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            Throwable th = this.f53937o;
            if (th == this) {
                return null;
            }
            return th;
        }

        /* JADX INFO: renamed from: b */
        public void m57592b(Throwable th) {
            this.f53937o = th;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.f53936n;
        }

        public void setMessage(String str) {
            this.f53936n = str;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable th = this.f53938p;
            if (th == null) {
                return "";
            }
            String name = th.getClass().getName();
            if (this.f53936n == null) {
                return name;
            }
            String str = name + ResponseProtocolType.COMMENT;
            if (this.f53936n.startsWith(str)) {
                return this.f53936n;
            }
            return str + this.f53936n;
        }
    }
}
