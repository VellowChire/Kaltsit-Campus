package com.p1265qm.advlib.trdparty.identifier.utils.p1270q;

import android.content.Context;
import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17349f;
import com.p1265qm.advlib.trdparty.identifier.utils.C17369o;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.q.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17371a {

    /* JADX INFO: renamed from: a */
    private static Map<String, Long> f64566a;

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.q.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f64567a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f64568b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String[] f64569c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f64570d;

        public a(Context context, String str, String[] strArr, String str2) {
            this.f64567a = context;
            this.f64568b = str;
            this.f64569c = strArr;
            this.f64570d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C17371a.m76052a(this.f64567a, this.f64568b, this.f64569c, this.f64570d);
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.q.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f64571a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f64572b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f64573c;

        public b(String str, Context context, String str2) {
            this.f64571a = str;
            this.f64572b = context;
            this.f64573c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(this.f64571a) && this.f64571a.equals("ncuid")) {
                if (C17369o.m76042b(this.f64572b, "inno_cuidSour", "").equals(this.f64573c)) {
                    return;
                }
                C17369o.m76045d(this.f64572b, "inno_cuidSour", this.f64573c);
            } else {
                if (TextUtils.isEmpty(this.f64571a) || !this.f64571a.equals("acid") || C17369o.m76042b(this.f64572b, "inno_acidSour", "").equals(this.f64573c)) {
                    return;
                }
                C17369o.m76045d(this.f64572b, "inno_acidSour", this.f64573c);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76053a(Context context, String[] strArr, String str, String str2) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(strArr[0]);
            sb.append(str2);
            C17369o.m76044c(context, sb.toString(), str);
            for (String str3 : strArr) {
                try {
                    C17372b.m76065a(str3, "." + str3 + "." + str2, str);
                } catch (Exception e) {
                    C17373a.m76069a((Throwable) e);
                }
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m76059b(String str) {
        int length;
        if (TextUtils.isEmpty(str) || (length = str.length()) > 100 || length < 10 || str.contains("UUUUUUUUUUUUUUUUUU")) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < 'A' || cCharAt > 'Z') && !((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-' || cCharAt == '_'))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m76060c(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile() ? m76062e(str) : m76061d(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m76061d(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = str + str2;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        boolean zM76061d = true;
        for (File file2 : file.listFiles()) {
            if (!file2.isFile()) {
                if (file2.isDirectory() && !(zM76061d = m76061d(file2.getAbsolutePath()))) {
                    break;
                }
            } else {
                zM76061d = m76062e(file2.getAbsolutePath());
                if (!zM76061d) {
                    break;
                }
            }
        }
        if (zM76061d) {
            return file.delete();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m76062e(String str) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return file.delete();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m76054a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76055a(Process process) {
        if (process != null) {
            try {
                process.exitValue();
            } catch (IllegalThreadStateException unused) {
                process.destroy();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76057a(String str, String str2) throws Throwable {
        Throwable th;
        Exception e;
        FileOutputStream fileOutputStream;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            byte[] bytes = str2.getBytes(SymbolExpUtil.CHARSET_UTF8);
            FileOutputStream fileOutputStream2 = null;
            try {
                fileOutputStream = new FileOutputStream(new File(str), false);
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                fileOutputStream.write(bytes);
                m76054a(fileOutputStream);
                return;
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                try {
                    C17373a.m76069a((Throwable) e);
                    m76054a(fileOutputStream2);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    m76054a(fileOutputStream2);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = fileOutputStream;
                m76054a(fileOutputStream2);
                throw th;
            }
        }
        throw new IOException("file or bytes empty");
    }

    /* JADX INFO: renamed from: a */
    public static void m76056a(String str, Context context, String str2, String[] strArr, String str3) {
        C17349f.f64390a.execute(new a(context, str2, strArr, str3));
    }

    /* JADX INFO: renamed from: a */
    public static void m76052a(Context context, String str, String[] strArr, String str2) {
        Map<String, Long> map;
        try {
            try {
                m76053a(context, strArr, str, str2);
                C17372b.m76064a(str, str2);
                if (f64566a == null) {
                    f64566a = new HashMap(16);
                }
            } catch (Exception e) {
                C17373a.m76069a((Throwable) e);
                map = f64566a;
                if (map == null) {
                    return;
                }
            }
            if (f64566a.get(str2) != null && System.currentTimeMillis() - f64566a.get(str2).longValue() < 30000) {
                Map<String, Long> map2 = f64566a;
                if (map2 != null) {
                    map2.remove(str2);
                    return;
                }
                return;
            }
            f64566a.put(str2, Long.valueOf(System.currentTimeMillis()));
            map = f64566a;
            if (map == null) {
                return;
            }
            map.remove(str2);
        } catch (Throwable th) {
            Map<String, Long> map3 = f64566a;
            if (map3 != null) {
                map3.remove(str2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76049a(String str, Context context, String[] strArr, String str2, String str3) {
        String strM76038a;
        String strM76038a2 = null;
        try {
            strM76038a = C17369o.m76038a(context, strArr[0] + str2, "");
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        if (m76059b(strM76038a)) {
            m76051a(context, str, BiddingConst.ADN_ID.OTHER);
            return strM76038a;
        }
        strM76038a2 = C17369o.m76038a(context, str3, "");
        if (m76059b(strM76038a2)) {
            m76051a(context, str, "-4");
            return strM76038a2;
        }
        return strM76038a2;
    }

    /* JADX INFO: renamed from: a */
    private static void m76051a(Context context, String str, String str2) {
        C17349f.f64390a.execute(new b(str, context, str2));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m76058a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int length = str.length();
        if (length == 24) {
            return str.startsWith("R");
        }
        if (length == 32) {
            return str.startsWith("T");
        }
        if (length != 34) {
            return false;
        }
        return str.startsWith("a");
    }

    /* JADX INFO: renamed from: a */
    public static void m76050a(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(context.getFilesDir().getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append("inno");
            m76060c(sb.toString());
            m76060c(context.getFilesDir().getParent() + str + "shared_prefs");
        } catch (Exception e) {
            C17373a.m76069a((Throwable) e);
        }
    }
}
