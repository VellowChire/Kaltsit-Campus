package com.taobao.android.dinamic.log;

import android.util.Log;
import com.taobao.android.dinamic.DRegisterCenter;
import com.taobao.android.dinamic.Dinamic;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicLog {
    public static IDinamicRemoteDebugLog iDinamicRemoteDebugLog = null;
    public static boolean isOpen = false;

    public static void setDinamicRemoteDebugLog(IDinamicRemoteDebugLog iDinamicRemoteDebugLog2) {
        iDinamicRemoteDebugLog = iDinamicRemoteDebugLog2;
    }

    public static void remoteLogi(String str, String str2, String str3) {
        IDinamicRemoteDebugLog iDinamicRemoteDebugLog2 = iDinamicRemoteDebugLog;
        if (iDinamicRemoteDebugLog2 != null) {
            try {
                iDinamicRemoteDebugLog2.logi(str, str2, str3);
                return;
            } catch (Throwable unused) {
                Log.i(str2, str3);
                return;
            }
        }
        Log.i(str2, str3);
    }

    public static void remoteLoge(String str, String str2, String str3) {
        IDinamicRemoteDebugLog iDinamicRemoteDebugLog2 = iDinamicRemoteDebugLog;
        if (iDinamicRemoteDebugLog2 != null) {
            try {
                iDinamicRemoteDebugLog2.loge(str, str2, str3);
                return;
            } catch (Throwable unused) {
                Log.i(str2, str3);
                return;
            }
        }
        Log.i(str2, str3);
    }

    /* JADX INFO: renamed from: v */
    public static void m78467v(String str, String... strArr) {
        Log.v(str, joinString(strArr));
    }

    /* JADX INFO: renamed from: d */
    public static void m78462d(String str, String... strArr) {
        Log.d(str, joinString(strArr));
    }

    /* JADX INFO: renamed from: i */
    public static void m78466i(String str, String... strArr) {
        Log.i(str, joinString(strArr));
    }

    /* JADX INFO: renamed from: w */
    public static void m78469w(String str, String... strArr) {
        Log.w(str, joinString(strArr));
    }

    /* JADX INFO: renamed from: w */
    public static void m78468w(String str, Throwable th, String... strArr) {
        Log.w(str, joinString(strArr), th);
    }

    /* JADX INFO: renamed from: e */
    public static void m78465e(String str, String... strArr) {
        Log.e(str, joinString(strArr));
    }

    /* JADX INFO: renamed from: e */
    public static void m78464e(String str, Throwable th, String... strArr) {
        Log.e(str, joinString(strArr), th);
    }

    /* JADX INFO: renamed from: e */
    public static void m78463e(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    private static String joinString(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        if (strArr.length == 1) {
            return strArr[0];
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void print(String str) {
        if (isOpen) {
            m78462d("DinamicX", str);
        }
    }

    public static void logHandleEvent(final String str, final String str2, final long j) {
        if (DRegisterCenter.shareCenter().getPerformMonitor() == null || !DinamicLogThread.checkInit()) {
            return;
        }
        DinamicLogThread.threadHandler.postTask(new Runnable() { // from class: com.taobao.android.dinamic.log.DinamicLog.1
            @Override // java.lang.Runnable
            public void run() {
                if (Dinamic.isDebugable()) {
                    DinamicLog.m78462d(Dinamic.TAG, "handleEvent module=" + str + "identifier=" + str2 + "consuming=" + (j / 1000000.0d));
                }
                DRegisterCenter.shareCenter().getPerformMonitor().trackHandleEvent(str, str2, j / 1000000.0d);
            }
        });
    }
}
