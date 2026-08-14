package mtopsdk.common.util;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.log.LogAdapter;

/* JADX INFO: loaded from: classes8.dex */
public class TBSdkLog {
    private static final String TAG = "mtopsdk.TBSdkLog";
    private static boolean printLog = true;
    private static boolean tLogEnabled = true;
    private static LogEnable logEnable = LogEnable.DebugEnable;
    private static Map<String, LogEnable> logEnabaleMap = new HashMap(5);
    private static volatile LogAdapter mLogAdapter = null;

    static {
        for (LogEnable logEnable2 : LogEnable.values()) {
            logEnabaleMap.put(logEnable2.getLogEnable(), logEnable2);
        }
    }

    public enum LogEnable {
        VerboseEnable("V"),
        DebugEnable("D"),
        InfoEnable("I"),
        WarnEnable(ExifInterface.LONGITUDE_WEST),
        ErrorEnable(ExifInterface.LONGITUDE_EAST),
        NoneEnable("L");

        private String logEnable;

        public String getLogEnable() {
            return this.logEnable;
        }

        LogEnable(String str) {
            this.logEnable = str;
        }
    }

    public static void setLogAdapter(LogAdapter logAdapter) {
        if (logAdapter != null) {
            try {
                mLogAdapter = logAdapter;
            } catch (Throwable unused) {
                Log.e(TAG, "setLogAdapter error");
            }
        }
        if (mLogAdapter == null) {
            Log.e(TAG, "Invalid log adapter is provided");
        }
        Log.d(TAG, "[setLogAdapter] logAdapter=" + logAdapter);
    }

    public static void setPrintLog(boolean z) {
        printLog = z;
        Log.d(TAG, "[setPrintLog] printLog=" + z);
    }

    public static boolean isPrintLog() {
        return printLog;
    }

    public static void setTLogEnabled(boolean z) {
        tLogEnabled = z;
        Log.d(TAG, "[setTLogEnabled] tLogEnabled=" + z);
    }

    public static void setLogEnable(LogEnable logEnable2) {
        if (logEnable2 != null) {
            logEnable = logEnable2;
            Log.d(TAG, "[setLogEnable] logEnable=" + logEnable2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m86607d(String str, String str2) {
        m86608d(str, (String) null, str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m86608d(String str, String str2, String str3) {
        if (isLogEnable(LogEnable.DebugEnable)) {
            if (tLogEnabled) {
                LogAdapter logAdapter = mLogAdapter;
                if (logAdapter != null) {
                    logAdapter.printLog(2, str, append(str2, str3), null);
                    return;
                }
                return;
            }
            if (printLog) {
                Log.d(str, append(str2, str3));
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m86609d(String str, String str2, String... strArr) {
        if (isLogEnable(LogEnable.DebugEnable)) {
            if (tLogEnabled) {
                LogAdapter logAdapter = mLogAdapter;
                if (logAdapter != null) {
                    logAdapter.printLog(2, str, append(str2, strArr), null);
                    return;
                }
                return;
            }
            if (printLog) {
                Log.d(str, append(str2, strArr));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m86614i(String str, String str2) {
        m86615i(str, (String) null, str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m86615i(String str, String str2, String str3) {
        if (isLogEnable(LogEnable.InfoEnable)) {
            if (tLogEnabled) {
                LogAdapter logAdapter = mLogAdapter;
                if (logAdapter != null) {
                    logAdapter.printLog(4, str, append(str2, str3), null);
                    return;
                }
                return;
            }
            if (printLog) {
                Log.i(str, append(str2, str3));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m86616i(String str, String str2, String... strArr) {
        if (isLogEnable(LogEnable.InfoEnable)) {
            if (tLogEnabled) {
                LogAdapter logAdapter = mLogAdapter;
                if (logAdapter != null) {
                    logAdapter.printLog(4, str, append(str2, strArr), null);
                    return;
                }
                return;
            }
            if (printLog) {
                Log.i(str, append(str2, strArr));
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m86617w(String str, String str2) {
        m86618w(str, (String) null, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m86618w(String str, String str2, String str3) {
        if (isLogEnable(LogEnable.WarnEnable)) {
            if (tLogEnabled) {
                LogAdapter logAdapter = mLogAdapter;
                if (logAdapter != null) {
                    logAdapter.printLog(8, str, append(str2, str3), null);
                    return;
                }
                return;
            }
            if (printLog) {
                Log.w(str, append(str2, str3));
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m86620w(String str, String str2, Throwable th) {
        m86619w(str, null, str2, th);
    }

    /* JADX INFO: renamed from: w */
    public static void m86619w(String str, String str2, String str3, Throwable th) {
        if (isLogEnable(LogEnable.WarnEnable)) {
            if (tLogEnabled) {
                LogAdapter logAdapter = mLogAdapter;
                if (logAdapter != null) {
                    logAdapter.printLog(8, str, append(str2, str3), th);
                    return;
                }
                return;
            }
            if (printLog) {
                Log.w(str, append(str2, str3), th);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m86610e(String str, String str2) {
        m86611e(str, (String) null, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m86611e(String str, String str2, String str3) {
        if (isLogEnable(LogEnable.ErrorEnable)) {
            if (tLogEnabled) {
                LogAdapter logAdapter = mLogAdapter;
                if (logAdapter != null) {
                    logAdapter.printLog(16, str, append(str2, str3), null);
                    return;
                }
                return;
            }
            if (printLog) {
                Log.e(str, append(str2, str3));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m86613e(String str, String str2, Throwable th) {
        m86612e(str, null, str2, th);
    }

    /* JADX INFO: renamed from: e */
    public static void m86612e(String str, String str2, String str3, Throwable th) {
        if (isLogEnable(LogEnable.ErrorEnable)) {
            if (tLogEnabled) {
                LogAdapter logAdapter = mLogAdapter;
                if (logAdapter != null) {
                    logAdapter.printLog(16, str, append(str2, str3), th);
                    return;
                }
                return;
            }
            if (printLog) {
                Log.e(str, append(str2, str3), th);
            }
        }
    }

    private static String append(String str, String... strArr) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append("[seq:");
            sb.append(str);
            sb.append("]|");
        }
        if (strArr != null) {
            for (int i = 0; i < strArr.length; i++) {
                sb.append(strArr[i]);
                if (i < strArr.length - 1) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
            }
        }
        return sb.toString();
    }

    public static boolean isLogEnable(LogEnable logEnable2) {
        LogAdapter logAdapter;
        LogEnable logEnable3;
        if (tLogEnabled && (logAdapter = mLogAdapter) != null && (logEnable3 = logEnabaleMap.get(logAdapter.getLogLevel())) != null && logEnable.ordinal() != logEnable3.ordinal()) {
            setLogEnable(logEnable3);
        }
        return logEnable2.ordinal() >= logEnable.ordinal();
    }

    public static void logTraceId(String str, String str2) {
        try {
            if (mLogAdapter != null) {
                mLogAdapter.traceLog(str, str2);
            }
        } catch (Throwable unused) {
            Log.w(TAG, "[logTraceId] call LogAdapter.traceLog error");
        }
    }
}
