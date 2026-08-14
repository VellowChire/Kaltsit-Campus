package com.vivo.push.util;

import android.content.Context;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;

/* JADX INFO: renamed from: com.vivo.push.util.o */
/* JADX INFO: compiled from: LogUtil.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24077o {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC24076n f75832a = new C24075m();

    /* JADX INFO: renamed from: b */
    private static boolean f75833b;

    /* JADX INFO: renamed from: c */
    private static boolean f75834c;

    static {
        m83641b();
    }

    /* JADX INFO: renamed from: b */
    private static void m83641b() {
        f75833b = C24088z.m83688b("persist.sys.log.ctrl", BQCCameraParam.VALUE_NO).equals(BQCCameraParam.VALUE_YES);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83638a() {
        return f75833b;
    }

    /* JADX INFO: renamed from: a */
    public static void m83637a(boolean z) {
        m83641b();
        f75834c = z;
    }

    /* JADX INFO: renamed from: a */
    public static int m83632a(String str, String str2) {
        return f75832a.mo83620a(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static int m83634a(String str, Throwable th) {
        return f75832a.mo83622a(str, th);
    }

    /* JADX INFO: renamed from: a */
    public static int m83633a(String str, String str2, Throwable th) {
        return f75832a.mo83621a(str, str2, th);
    }

    /* JADX INFO: renamed from: b */
    public static int m83639b(String str, String str2) {
        return f75832a.mo83625b(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static int m83643c(String str, String str2) {
        return f75832a.mo83628c(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static int m83645d(String str, String str2) {
        return f75832a.mo83630d(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static int m83640b(String str, String str2, Throwable th) {
        return f75832a.mo83626b(str, str2, th);
    }

    /* JADX INFO: renamed from: e */
    public static int m83646e(String str, String str2) {
        return f75832a.mo83631e(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static String m83635a(Throwable th) {
        return f75832a.mo83623a(th);
    }

    /* JADX INFO: renamed from: a */
    public static void m83636a(Context context, String str) {
        f75832a.mo83624a(context, str);
    }

    /* JADX INFO: renamed from: b */
    public static void m83642b(Context context, String str) {
        f75832a.mo83627b(context, str);
    }

    /* JADX INFO: renamed from: c */
    public static void m83644c(Context context, String str) {
        f75832a.mo83629c(context, str);
    }
}
