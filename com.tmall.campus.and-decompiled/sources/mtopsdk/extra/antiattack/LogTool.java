package mtopsdk.extra.antiattack;

import android.util.Log;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: classes8.dex */
public final class LogTool {

    /* JADX INFO: renamed from: D */
    public static final int f78446D = 2;

    /* JADX INFO: renamed from: E */
    public static final int f78447E = 16;

    /* JADX INFO: renamed from: I */
    public static final int f78448I = 4;

    /* JADX INFO: renamed from: N */
    public static final int f78449N = 32;

    /* JADX INFO: renamed from: V */
    public static final int f78450V = 1;

    /* JADX INFO: renamed from: W */
    public static final int f78451W = 8;
    public static volatile boolean mEnableLog = true;
    public static volatile boolean mEnableTLog = true;
    public static volatile int mLogLevel = 4;

    private LogTool() {
    }

    public static int print(int i, String str, String str2, Throwable th) {
        if (!mEnableLog) {
            return 0;
        }
        try {
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (i == 1) {
            if (mEnableTLog) {
                AdapterForTLog.logv(str, str2);
                return 0;
            }
            return Log.v(str, str2);
        }
        if (i == 2) {
            if (mEnableTLog) {
                AdapterForTLog.logd(str, str2);
                return 0;
            }
            return Log.d(str, str2);
        }
        if (i == 4) {
            if (mEnableTLog) {
                AdapterForTLog.logi(str, str2);
                return 0;
            }
            return Log.i(str, str2);
        }
        if (i == 8) {
            if (mEnableTLog) {
                AdapterForTLog.logw(str, str2, th);
                return 0;
            }
            return Log.w(str, str2, th);
        }
        if (i == 16) {
            if (mEnableTLog) {
                AdapterForTLog.loge(str, str2, th);
                return 0;
            }
            return Log.e(str, str2, th);
        }
        return 0;
    }
}
