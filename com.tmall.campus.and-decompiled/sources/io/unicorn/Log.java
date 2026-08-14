package io.unicorn;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class Log {
    private static int logLevel = 3;

    /* JADX INFO: renamed from: d */
    public static void m86425d(@NonNull String str, @NonNull String str2) {
    }

    /* JADX INFO: renamed from: d */
    public static void m86426d(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
    }

    /* JADX INFO: renamed from: i */
    public static void m86429i(@NonNull String str, @NonNull String str2) {
    }

    /* JADX INFO: renamed from: i */
    public static void m86430i(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
    }

    /* JADX INFO: renamed from: v */
    public static void m86431v(@NonNull String str, @NonNull String str2) {
    }

    /* JADX INFO: renamed from: v */
    public static void m86432v(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
    }

    public static void setLogLevel(int i) {
        logLevel = i;
    }

    /* JADX INFO: renamed from: w */
    public static void m86433w(@NonNull String str, @NonNull String str2) {
        android.util.Log.w(str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m86434w(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
        android.util.Log.w(str, str2, th);
    }

    /* JADX INFO: renamed from: e */
    public static void m86427e(@NonNull String str, @NonNull String str2) {
        android.util.Log.e(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m86428e(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
        android.util.Log.e(str, str2, th);
    }

    public static void wtf(@NonNull String str, @NonNull String str2) {
        android.util.Log.wtf(str, str2);
    }

    public static void wtf(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
        android.util.Log.wtf(str, str2, th);
    }
}
