package com.yxcorp.kuaishou.addfp.android.p1587b;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: com.yxcorp.kuaishou.addfp.android.b.f */
/* JADX INFO: loaded from: classes8.dex */
public class C24571f {

    /* JADX INFO: renamed from: a */
    private static boolean f78209a = false;

    /* JADX INFO: renamed from: a */
    public static String m86409a(String str) {
        return TextUtils.isEmpty(str) ? "KWE_N" : str;
    }

    /* JADX INFO: renamed from: a */
    public static String m86410a(Throwable th) {
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "UnknownHostException";
            }
            try {
            } catch (Throwable th2) {
                th2.printStackTrace();
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        String string = stringWriter.toString();
        printWriter.close();
        return string;
    }

    /* JADX INFO: renamed from: a */
    public static void m86411a(boolean z) {
        f78209a = z;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86412a(Context context, String[] strArr) {
        try {
            for (String str : strArr) {
                if (context.checkPermission(str, Process.myPid(), Process.myUid()) == 0) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
