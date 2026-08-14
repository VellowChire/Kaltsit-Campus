package com.bytedance.pangle.log;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.byazt.p335du.C7565w;
import com.bytedance.pangle.GlobalParam;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class ZeusLogger {
    public static final String TAG = "Zeus_pangle";
    public static final String TAG_ACTIVITY = "Zeus/activity_pangle";
    public static final String TAG_DOWNLOAD = "Zeus/download_pangle";
    public static final String TAG_INIT = "Zeus/init_pangle";
    public static final String TAG_INSTALL = "Zeus/install_pangle";
    public static final String TAG_LOAD = "Zeus/load_pangle";
    public static final String TAG_PAM = "Zeus/pam_pangle";
    public static final String TAG_PPM = "Zeus/ppm_pangle";
    public static final String TAG_PROVIDER = "Zeus/provider_pangle";
    public static final String TAG_RECEIVER = "Zeus/receiver_pangle";
    public static final String TAG_REPORTER = "Zeus/reporter_pangle";
    public static final String TAG_RESOURCES = "Zeus/resources_pangle";
    public static final String TAG_SERVER = "Zeus/server_pangle";
    public static final String TAG_SERVICE = "Zeus/service_pangle";
    public static final String TAG_SO = "Zeus/so_pangle";
    public static boolean sDebug = true;
    public static boolean sEnableTrace = false;

    public static void setDebug(boolean z) {
        sDebug = z;
    }

    public static boolean isDebug() {
        return sDebug;
    }

    public static void setEnableTrace(boolean z) {
        sEnableTrace = z;
    }

    public static boolean isEnableTrace() {
        return sEnableTrace;
    }

    /* JADX INFO: renamed from: v */
    public static void m55331v(String str) {
        m55332v(null, str);
    }

    /* JADX INFO: renamed from: v */
    public static void m55332v(String str, String str2) {
        String strPrefixTraceInfo = prefixTraceInfo(str2);
        GlobalParam.getInstance().getReporter().mo43014vf(str, strPrefixTraceInfo);
        if (sDebug) {
            C7565w.m32363vf(str, strPrefixTraceInfo);
        } else if (GlobalParam.getInstance().getLogger() != null) {
            GlobalParam.getInstance().getLogger().mo43020v(str, strPrefixTraceInfo);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m55327d(String str) {
        m55328d(null, str);
    }

    /* JADX INFO: renamed from: d */
    public static void m55328d(String str, String str2) {
        m55330i(str, str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m55329i(String str) {
        m55330i(null, str);
    }

    /* JADX INFO: renamed from: i */
    public static void m55330i(String str, String str2) {
        String strPrefixTraceInfo = prefixTraceInfo(str2);
        GlobalParam.getInstance().getReporter().mo43014vf(str, strPrefixTraceInfo);
        if (sDebug) {
            C7565w.m32357t(str, strPrefixTraceInfo);
        } else if (GlobalParam.getInstance().getLogger() != null) {
            GlobalParam.getInstance().getLogger().mo43019i(str, strPrefixTraceInfo);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m55333w(String str) {
        m55334w(null, str);
    }

    /* JADX INFO: renamed from: w */
    public static void m55334w(String str, String str2) {
        String strPrefixTraceInfo = prefixTraceInfo(str2);
        GlobalParam.getInstance().getReporter().mo43014vf(str, strPrefixTraceInfo);
        if (sDebug) {
            C7565w.m32353dt(str, strPrefixTraceInfo);
        } else if (GlobalParam.getInstance().getLogger() != null) {
            GlobalParam.getInstance().getLogger().mo43021w(str, strPrefixTraceInfo);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m55335w(String str, String str2, Throwable th) {
        String strPrefixTraceInfo = prefixTraceInfo(str2);
        GlobalParam.getInstance().getReporter().mo43014vf(str, strPrefixTraceInfo + " ; " + th);
        if (sDebug) {
            C7565w.m32354dt(str, strPrefixTraceInfo, th);
        } else if (GlobalParam.getInstance().getLogger() != null) {
            GlobalParam.getInstance().getLogger().mo43022w(str, strPrefixTraceInfo, th);
        }
    }

    public static void errReport(String str, String str2) {
        RuntimeException runtimeException = new RuntimeException();
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, 1, stackTrace.length - 1));
        errReport(str, str2, runtimeException, false);
    }

    public static void errReport(String str, String str2, @NonNull Throwable th) {
        errReport(str, str2, th, true);
    }

    private static void errReport(String str, String str2, @NonNull Throwable th, boolean z) {
        GlobalParam.getInstance().getReporter().mo43014vf(str, str2 + " ; " + th);
        if (sDebug) {
            if (!z) {
                th = null;
            }
            C7565w.m32356i(str, str2, th);
        } else if (GlobalParam.getInstance().getLogger() != null) {
            IZeusLogger logger = GlobalParam.getInstance().getLogger();
            if (!z) {
                th = null;
            }
            logger.mo43018e(str, str2, th);
        }
    }

    private static String prefixTraceInfo(String str) {
        if (!sEnableTrace) {
            return str;
        }
        return str + getTraceInfo();
    }

    private static String getTraceInfo() {
        StackTraceElement stackTraceElement;
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int i = 1;
            while (true) {
                if (i >= stackTrace.length) {
                    stackTraceElement = null;
                    break;
                }
                if (!TextUtils.equals(stackTrace[i].getClassName(), ZeusLogger.class.getName())) {
                    stackTraceElement = stackTrace[i];
                    break;
                }
                i++;
            }
            if (stackTraceElement == null) {
                return "\t\t[No Trace Info]";
            }
            return "\t\t[" + stackTraceElement.toString() + "]";
        } catch (Exception e) {
            C7565w.m32366vf(e);
            return "\t\t[No Trace Info]";
        }
    }
}
