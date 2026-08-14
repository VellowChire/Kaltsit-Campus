package mtopsdk.common.log;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public interface LogAdapter {

    /* JADX INFO: renamed from: D */
    public static final int f78440D = 2;

    /* JADX INFO: renamed from: E */
    public static final int f78441E = 16;

    /* JADX INFO: renamed from: I */
    public static final int f78442I = 4;

    /* JADX INFO: renamed from: N */
    public static final int f78443N = 32;

    /* JADX INFO: renamed from: V */
    public static final int f78444V = 1;

    /* JADX INFO: renamed from: W */
    public static final int f78445W = 8;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Definition {
    }

    String getLogLevel();

    void printLog(int i, String str, String str2, Throwable th);

    void traceLog(String str, String str2);
}
