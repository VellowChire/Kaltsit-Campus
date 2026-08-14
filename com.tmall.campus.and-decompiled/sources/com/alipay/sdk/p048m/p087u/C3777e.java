package com.alipay.sdk.p048m.p087u;

import com.alipay.sdk.interior.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.e */
/* JADX INFO: loaded from: classes2.dex */
public class C3777e {

    /* JADX INFO: renamed from: a */
    public static Log.ISdkLogCallback f5564a = null;

    /* JADX INFO: renamed from: b */
    public static final String f5565b = "alipaysdk";

    /* JADX INFO: renamed from: a */
    public static void m2952a(Log.ISdkLogCallback iSdkLogCallback) {
        f5564a = iSdkLogCallback;
    }

    /* JADX INFO: renamed from: b */
    public static void m2957b(String str, String str2) {
        m2953a(m2951a(str, str2));
    }

    /* JADX INFO: renamed from: c */
    public static void m2958c(String str, String str2) {
        m2953a(m2951a(str, str2));
    }

    /* JADX INFO: renamed from: d */
    public static void m2959d(String str, String str2) {
        m2953a(m2951a(str, str2));
    }

    /* JADX INFO: renamed from: e */
    public static void m2960e(String str, String str2) {
        m2953a(m2951a(str, str2));
    }

    /* JADX INFO: renamed from: a */
    public static void m2953a(String str) {
        try {
            Log.ISdkLogCallback iSdkLogCallback = f5564a;
            if (iSdkLogCallback != null) {
                iSdkLogCallback.onLogLine(String.format("[AlipaySDK] %s %s", new SimpleDateFormat("hh:mm:ss.SSS", Locale.getDefault()).format(new Date()), str));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m2956b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m2954a(String str, String str2, Throwable th) {
        m2953a(m2951a(str, str2) + TextNode.PADDING_TEXT + m2956b(th));
    }

    /* JADX INFO: renamed from: a */
    public static void m2955a(Throwable th) {
        if (th == null) {
            return;
        }
        try {
            m2953a(m2956b(th));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2951a(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return String.format("[%s][%s]", str, str2);
    }
}
