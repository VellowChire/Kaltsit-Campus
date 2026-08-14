package com.p1574uc.crashsdk.p1575a;

import android.os.Process;
import com.p1574uc.crashsdk.C23664a;
import com.p1574uc.crashsdk.C23673b;
import com.p1574uc.crashsdk.C23676e;
import com.p1574uc.crashsdk.C23678g;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.login4android.qrcode.data.QrCodeData;
import java.util.Locale;

/* JADX INFO: renamed from: com.uc.crashsdk.a.d */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class C23668d {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f73826a = true;

    /* JADX INFO: renamed from: b */
    private static boolean f73827b = true;

    /* JADX INFO: renamed from: d */
    private static boolean f73829d = false;

    /* JADX INFO: renamed from: e */
    private static String f73830e = "hsdk";

    /* JADX INFO: renamed from: f */
    private static String f73831f = "alid ";

    /* JADX INFO: renamed from: g */
    private static String f73832g;

    /* JADX INFO: renamed from: i */
    private static String f73834i;

    /* JADX INFO: renamed from: c */
    private static final Object f73828c = new Object();

    /* JADX INFO: renamed from: h */
    private static final Object f73833h = new Object();

    /* JADX INFO: renamed from: a */
    public static void m81054a() {
        C23670f.m81069a(0, new RunnableC23669e(500), C23673b.m81165H() ? QrCodeData.QR_CODE_VALID_PERIOD : 90000L);
    }

    /* JADX INFO: renamed from: a */
    public static void m81055a(int i) {
        if (i == 500) {
            synchronized (f73828c) {
                try {
                    f73832g = null;
                    m81056a(!C23673b.m81163F());
                    if (C23671g.m81092b(f73832g)) {
                        C23672h.m81117a(f73832g);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (!f73826a) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m81057b() {
        try {
            return "inv" + f73831f + "cras" + f73830e;
        } catch (Throwable th) {
            C23671g.m81091b(th);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m81056a(boolean z) throws Throwable {
        String str;
        long jM81093c;
        int iM81093c;
        String str2;
        if (f73829d) {
            return false;
        }
        f73829d = !z;
        if ((C23664a.f73796b.equals("2.0") && C23673b.m81204c(536870912)) || !C23673b.m81158A()) {
            return false;
        }
        String strM81218n = C23673b.m81218n();
        String strM81036a = C23666b.m81036a(strM81218n);
        if (C23671g.m81092b(strM81036a)) {
            String[] strArrSplit = strM81036a.split(TextNode.PADDING_TEXT, 4);
            if (strArrSplit.length == 3) {
                str = strArrSplit[0];
                jM81093c = C23671g.m81093c(strArrSplit[1]);
                iM81093c = (int) C23671g.m81093c(strArrSplit[2]);
            } else {
                str = null;
                jM81093c = 0;
                iM81093c = 0;
            }
        }
        f73827b = true;
        if (System.currentTimeMillis() - jM81093c >= 259200000) {
            if (!z) {
                if (iM81093c == Process.myPid()) {
                    return false;
                }
                f73832g = "per";
                String strM81062g = m81062g();
                if (strM81062g == null || !strM81062g.contains("retcode=")) {
                    if (strM81062g == null) {
                        f73832g = "ner";
                    } else {
                        f73832g = "ser";
                    }
                    return false;
                }
                if (strM81062g.contains("retcode=0")) {
                    f73827b = true;
                    str2 = "o";
                    f73832g = "aus";
                } else {
                    f73827b = false;
                    if ("1".equals(str)) {
                        str2 = "2";
                        f73832g = "auf2";
                    } else {
                        str2 = "1";
                        f73832g = "auf1";
                    }
                }
                C23666b.m81038a(strM81218n, String.format(Locale.US, "%s %d %d", str2, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(Process.myPid())));
                if (C23671g.m81092b(strM81062g)) {
                    for (String str3 : strM81062g.split("`", 30)) {
                        String[] strArrSplit2 = str3.split("=", 2);
                        if (strArrSplit2.length == 2) {
                            String strTrim = strArrSplit2[0].trim();
                            String strTrim2 = strArrSplit2[1].trim();
                            boolean z2 = C23671g.m81092b(strTrim2) && strTrim2.startsWith("http");
                            if ("logurl".equals(strTrim)) {
                                if (z2) {
                                    C23676e.m81309b(strTrim2);
                                }
                            } else if ("staturl".equals(strTrim)) {
                                if (z2) {
                                    C23672h.m81128b(strTrim2);
                                }
                            } else if ("policyurl".equals(strTrim)) {
                                if (z2) {
                                    synchronized (f73833h) {
                                        f73834i = strTrim2;
                                        C23666b.m81038a(C23673b.m81214j(), strTrim2 + "\n");
                                    }
                                } else {
                                    continue;
                                }
                            } else if ("logpolicy".equals(strTrim)) {
                                C23676e.m81318c(strTrim2);
                            }
                        }
                    }
                }
                return true;
            }
        } else if (!"o".equals(str)) {
            if ("2".equals(str)) {
                f73827b = false;
            } else {
                if ("1".equals(str)) {
                    f73827b = false;
                }
                if (!z) {
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private static String m81061f() {
        String strM81075a = f73834i;
        if (C23671g.m81087a(strM81075a)) {
            synchronized (f73833h) {
                try {
                    String str = "https://woodpecker.uc.cn";
                    if (C23678g.m81432P()) {
                        str = "https://wpk-auth.ucweb.com";
                    }
                    strM81075a = C23671g.m81075a(C23673b.m81214j(), str + "/api/crashsdk/validate", true);
                    f73834i = strM81075a;
                } finally {
                }
            }
        }
        return strM81075a;
    }

    /* JADX INFO: renamed from: c */
    public static void m81058c() {
        synchronized (f73833h) {
            f73834i = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m81059d() {
        return new byte[]{6, 0, 23, 8};
    }

    /* JADX INFO: renamed from: g */
    private static String m81062g() {
        byte[] bArrM81049a;
        String strM81061f;
        byte[] bArrM81046a;
        byte[] bArrM81049a2;
        StringBuilder sb = new StringBuilder();
        m81053a(sb, "platform", C23678g.m81455e());
        m81053a(sb, "pkgname", C23664a.f73795a);
        m81053a(sb, "process", C23676e.m81344h());
        m81053a(sb, "version", C23664a.m80997a());
        m81053a(sb, "cver", "3.3.0.0");
        m81053a(sb, "ctag", "release");
        m81053a(sb, "inter", C23678g.m81432P() ? "true" : "false");
        m81053a(sb, "os", "android");
        String string = sb.toString();
        byte[] bArr = new byte[16];
        C23667c.m81041a(bArr, 0, C23672h.m81143j());
        C23667c.m81041a(bArr, 4, C23667c.m81044a());
        C23667c.m81041a(bArr, 8, m81059d());
        C23667c.m81041a(bArr, 12, C23664a.m81018f());
        try {
            bArrM81049a = C23667c.m81049a(string.getBytes(), bArr, true);
        } catch (Throwable th) {
            C23671g.m81082a(th);
            bArrM81049a = null;
        }
        if (bArrM81049a == null || (strM81061f = m81061f()) == null || (bArrM81046a = C23667c.m81046a(strM81061f, bArrM81049a)) == null) {
            return null;
        }
        try {
            bArrM81049a2 = C23667c.m81049a(bArrM81046a, bArr, false);
        } catch (Throwable th2) {
            C23671g.m81082a(th2);
            bArrM81049a2 = null;
        }
        if (bArrM81049a2 != null) {
            return new String(bArrM81049a2);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static StringBuilder m81053a(StringBuilder sb, String str, String str2) {
        if (sb.length() > 0) {
            sb.append("`");
        }
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m81060e() {
        if (!C23676e.m81248F() && !C23673b.m81169L()) {
            m81056a(true);
            return f73827b;
        }
        return true;
    }
}
