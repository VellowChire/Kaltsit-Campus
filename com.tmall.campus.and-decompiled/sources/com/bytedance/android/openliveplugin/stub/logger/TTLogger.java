package com.bytedance.android.openliveplugin.stub.logger;

import com.byazt.p335du.C7565w;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes4.dex */
public class TTLogger {
    private static boolean DEBUG = false;
    private static final String TAG = "TTLiveLogger";
    private static int sLevel = 4;

    /* JADX INFO: renamed from: d */
    public static void m55301d(String str) {
        if (DEBUG) {
            m55302d(TAG, str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m55302d(String str, String str2) {
        if (DEBUG && str2 != null && sLevel <= 3) {
            C7565w.m32350a(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m55303d(String str, String str2, Throwable th) {
        if (DEBUG) {
            if (!(str2 == null && th == null) && sLevel <= 3) {
                C7565w.m32351a(str, str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m55304d(String str, Object... objArr) {
        if (DEBUG && objArr != null && sLevel <= 3) {
            C7565w.m32350a(str, formatMsgs(objArr));
        }
    }

    public static boolean debug() {
        return sLevel <= 3;
    }

    /* JADX INFO: renamed from: e */
    public static void m55305e(String str) {
        if (DEBUG) {
            m55306e(TAG, str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m55306e(String str, String str2) {
        if (DEBUG && str2 != null && sLevel <= 6) {
            C7565w.m32355i(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m55307e(String str, String str2, Throwable th) {
        if (DEBUG) {
            if (!(str2 == null && th == null) && sLevel <= 6) {
                C7565w.m32356i(str, str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m55308e(String str, Object... objArr) {
        if (DEBUG && objArr != null && sLevel <= 6) {
            C7565w.m32363vf(str, formatMsgs(objArr));
        }
    }

    private static String formatMsgs(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            sb.append(obj != null ? obj.toString() : " null ");
            sb.append(TextNode.PADDING_TEXT);
        }
        return sb.toString();
    }

    public static int getLogLevel() {
        return sLevel;
    }

    private static String getSimpleClassName(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf < 0 ? str : str.substring(iLastIndexOf + 1);
    }

    /* JADX INFO: renamed from: i */
    public static void m55309i(String str) {
        if (DEBUG) {
            m55310i(TAG, str);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m55310i(String str, String str2) {
        if (DEBUG && str2 != null && sLevel <= 4) {
            C7565w.m32357t(str, str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m55311i(String str, String str2, Throwable th) {
        if (DEBUG) {
            if (!(str2 == null && th == null) && sLevel <= 4) {
                C7565w.m32358t(str, str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m55312i(String str, Object... objArr) {
        if (DEBUG && objArr != null && sLevel <= 4) {
            C7565w.m32363vf(str, formatMsgs(objArr));
        }
    }

    public static boolean isDebug() {
        return DEBUG;
    }

    public static void logDirect(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (str == null) {
            str = TAG;
        }
        C7565w.m32357t(str, str2);
    }

    public static void openDebugMode() {
        DEBUG = true;
        setLogLevel(3);
    }

    public static void setLogLevel(int i) {
        sLevel = i;
    }

    /* JADX INFO: renamed from: st */
    public static void m55313st(String str, int i) {
        try {
            throw new Exception();
        } catch (Exception e) {
            StackTraceElement[] stackTrace = e.getStackTrace();
            StringBuilder sb = new StringBuilder();
            for (int i2 = 1; i2 < Math.min(i, stackTrace.length); i2++) {
                if (i2 > 1) {
                    sb.append("\n");
                }
                sb.append(getSimpleClassName(stackTrace[i2].getClassName()));
                sb.append(".");
                sb.append(stackTrace[i2].getMethodName());
            }
            m55315v(str, sb.toString());
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m55314v(String str) {
        m55315v(TAG, str);
    }

    /* JADX INFO: renamed from: v */
    public static void m55315v(String str, String str2) {
        if (DEBUG && str2 != null && sLevel <= 2) {
            C7565w.m32363vf(str, str2);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m55316v(String str, String str2, Throwable th) {
        if (DEBUG) {
            if (!(str2 == null && th == null) && sLevel <= 2) {
                C7565w.m32364vf(str, str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m55317v(String str, Object... objArr) {
        if (DEBUG && objArr != null && sLevel <= 2) {
            C7565w.m32363vf(str, formatMsgs(objArr));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m55318w(String str) {
        if (DEBUG) {
            m55319w(TAG, str);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m55319w(String str, String str2) {
        if (DEBUG && str2 != null && sLevel <= 5) {
            C7565w.m32353dt(str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m55320w(String str, String str2, Throwable th) {
        if (DEBUG) {
            if (!(str2 == null && th == null) && sLevel <= 5) {
                C7565w.m32354dt(str, str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m55321w(String str, Object... objArr) {
        if (DEBUG && objArr != null && sLevel <= 5) {
            C7565w.m32363vf(str, formatMsgs(objArr));
        }
    }
}
