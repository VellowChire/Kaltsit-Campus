package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.File;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.t */
/* JADX INFO: loaded from: classes7.dex */
public class C23329t {

    /* JADX INFO: renamed from: a */
    public static boolean f73004a = false;

    /* JADX INFO: renamed from: b */
    public static String f73005b = "------UBiX_SSP: ";

    /* JADX INFO: renamed from: c */
    public static boolean f73006c = false;

    /* JADX INFO: renamed from: d */
    public static boolean f73007d = false;

    /* JADX INFO: renamed from: e */
    public static boolean f73008e = false;

    /* JADX INFO: renamed from: a */
    private static synchronized String m80211a(StackTraceElement[] stackTraceElementArr, String str) {
        return String.format("--->%s(L:%d)  %s", stackTraceElementArr[1].getMethodName(), Integer.valueOf(stackTraceElementArr[1].getLineNumber()), str);
    }

    /* JADX INFO: renamed from: a */
    public static void m80212a(String str) {
        if (f73004a || f73008e) {
            Log.d(f73005b, m80211a(new Throwable().getStackTrace(), str));
        } else if (f73006c) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            System.out.println(f73005b + TextNode.PADDING_TEXT + m80211a(stackTrace, str));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m80213a(String str, String str2) {
        if (f73004a || f73008e) {
            Log.d(f73005b + str, m80211a(new Throwable().getStackTrace(), str2));
            return;
        }
        if (f73006c) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            System.out.println(f73005b + TextNode.PADDING_TEXT + m80211a(stackTrace, str2));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80214a() {
        return f73008e || f73006c;
    }

    /* JADX INFO: renamed from: b */
    public static void m80215b() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(C23319j.m80106d(C23312c.m80008e()).getPath());
            String str = File.separator;
            sb.append(str);
            sb.append("@logopen@");
            File file = new File(sb.toString());
            File file2 = new File(C23319j.m80106d(C23312c.m80008e()).getPath() + str + "@logfullopen@");
            File file3 = new File(C23319j.m80106d(C23312c.m80008e()).getPath() + str + "@ulogopen@");
            if (file2.exists()) {
                System.out.println(f73005b + " 强制开启log");
                f73006c = true;
                f73007d = true;
            } else if (file.exists()) {
                f73007d = false;
                f73006c = true;
            } else if (file3.exists()) {
                f73007d = false;
                f73008e = true;
            } else {
                f73006c = false;
                f73007d = false;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m80216b(String str) {
        if (f73008e) {
            Log.d(f73005b, str);
            return;
        }
        if (f73006c) {
            System.out.println(f73005b + TextNode.PADDING_TEXT + str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m80217b(String str, String str2) {
        if (f73008e) {
            Log.d(str, str2);
            return;
        }
        if (f73006c) {
            System.out.println(f73005b + TextNode.PADDING_TEXT + str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m80218c(String str) {
        if (f73004a || f73008e) {
            Log.e(f73005b, m80211a(new Throwable().getStackTrace(), str));
        } else if (f73006c) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            System.out.println(f73005b + TextNode.PADDING_TEXT + m80211a(stackTrace, str));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m80219c(String str, String str2) {
        if (f73004a || f73008e) {
            Log.e(f73005b + str, m80211a(new Throwable().getStackTrace(), str2));
            return;
        }
        if (f73006c) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            System.out.println(f73005b + TextNode.PADDING_TEXT + m80211a(stackTrace, str2));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m80220d(String str) {
        if (f73008e) {
            Log.e(f73005b, str);
            return;
        }
        if (f73006c) {
            System.out.println(f73005b + TextNode.PADDING_TEXT + str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m80221d(String str, String str2) {
        if (f73008e) {
            Log.e(str, str2);
            return;
        }
        if (f73006c) {
            System.out.println(f73005b + TextNode.PADDING_TEXT + str + TextNode.PADDING_TEXT + str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m80222e(String str) {
        if (f73004a || f73008e) {
            Log.i(f73005b, m80211a(new Throwable().getStackTrace(), str));
        } else if (f73006c) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            System.out.println(f73005b + TextNode.PADDING_TEXT + m80211a(stackTrace, str));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m80223e(String str, String str2) {
        if (f73004a || f73008e) {
            Log.i(f73005b + str, m80211a(new Throwable().getStackTrace(), str2));
            return;
        }
        if (f73006c) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            System.out.println(f73005b + TextNode.PADDING_TEXT + m80211a(stackTrace, str2));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m80224f(String str) {
        if (f73006c || f73008e) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            while (str.length() > 6001) {
                Log.i(f73005b + stackTrace[1].getClassName(), m80211a(stackTrace, str.substring(0, 6001)));
                str = str.substring(6001);
            }
            if (!f73006c) {
                Log.i(f73005b, m80211a(stackTrace, str));
                return;
            }
            System.out.println(f73005b + m80211a(stackTrace, str));
        }
    }
}
