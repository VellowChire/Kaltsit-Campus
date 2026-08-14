package android.taobao.windvane.util;

import android.taobao.windvane.extra.log.TLogImpl;
import android.taobao.windvane.util.log.ILog;

/* JADX INFO: loaded from: classes.dex */
public final class TaoLog {
    public static final ILog impl = new TLogImpl();

    public static boolean getLogStatus() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static void m18d(String str, String str2, Object... objArr) {
        impl.mo4d(str, format(str2, objArr));
    }

    /* JADX INFO: renamed from: v */
    public static void m24v(String str, String str2) {
        impl.mo8v(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m17d(String str, String str2) {
        impl.mo4d(str, str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m22i(String str, String str2) {
        impl.mo7i(str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m25w(String str, String str2) {
        impl.mo9w(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m19e(String str, String str2) {
        impl.mo5e(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m21e(String str, String str2, Object... objArr) {
        impl.mo5e(str, format(str2, objArr));
    }

    /* JADX INFO: renamed from: e */
    public static void m20e(String str, String str2, Throwable th, Object... objArr) {
        impl.mo6e(str, format(str2, objArr), th);
    }

    /* JADX INFO: renamed from: i */
    public static void m23i(String str, String str2, Object... objArr) {
        impl.mo7i(str, format(str2, objArr));
    }

    /* JADX INFO: renamed from: w */
    public static void m27w(String str, String str2, Object... objArr) {
        impl.mo9w(str, format(str2, objArr));
    }

    /* JADX INFO: renamed from: w */
    public static void m26w(String str, String str2, Throwable th, Object... objArr) {
        impl.mo10w(str, format(str2, objArr), th);
    }

    public static String format(String str, Object[] objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(str, objArr);
    }
}
