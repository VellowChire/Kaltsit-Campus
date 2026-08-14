package com.taobao.android.weex_framework.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.AnyThread;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.tao.log.TLog;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSLog {
    public static final int LEVEL_DEBUG = 0;
    public static final int LEVEL_ERROR = 3;
    public static final int LEVEL_LOG = 1;
    public static final int LEVEL_WARN = 2;
    public static final String TAG = "[Weex]";
    private static volatile ErrorCallback sErrorCallback = null;
    private static boolean sOpen = MUSEnvironment.isDebuggable();
    public static boolean sPerfLog = false;
    private static volatile RemoteLogAdapter sRemoteAdapter;

    public interface ErrorCallback {
        @AnyThread
        void onError(String str, String str2, Throwable th);
    }

    public interface RemoteLogAdapter {
        void log(String str, String str2);

        void log(String str, String str2, Throwable th);
    }

    static {
        try {
            sRemoteAdapter = new RemoteLogAdapter() { // from class: com.taobao.android.weex_framework.util.MUSLog.1
                @Override // com.taobao.android.weex_framework.util.MUSLog.RemoteLogAdapter
                public void log(String str, String str2) {
                    try {
                        TLog.loge(MUSLog.TAG, str, str2);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }

                @Override // com.taobao.android.weex_framework.util.MUSLog.RemoteLogAdapter
                public void log(String str, String str2, Throwable th) {
                    try {
                        if (th != null) {
                            TLog.loge(MUSLog.TAG, str, str2, th);
                            RemoteException.getInstance().reportException(str + SymbolExpUtil.SYMBOL_COLON + str2, th);
                        } else {
                            TLog.loge(MUSLog.TAG, str, str2);
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            };
            Log.i(TAG, "has tlog");
        } catch (Throwable unused) {
            Log.e(TAG, "no tlog");
        }
    }

    public static void setErrorCallback(ErrorCallback errorCallback) {
        sErrorCallback = errorCallback;
    }

    /* JADX INFO: renamed from: d */
    public static void m78520d(String str) {
        m78521d("", str);
    }

    /* JADX INFO: renamed from: d */
    public static void m78519d(MUSInstance mUSInstance, String str) {
        m78521d(getInstTag(mUSInstance), str);
    }

    /* JADX INFO: renamed from: d */
    public static void m78521d(String str, String str2) {
        if (sOpen) {
            Log.d(TAG + str, str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m78530i(String str) {
        m78531i("", str);
    }

    /* JADX INFO: renamed from: i */
    public static void m78529i(MUSInstance mUSInstance, String str) {
        if (sOpen) {
            iInternal(getInstTag(mUSInstance), str);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m78531i(String str, String str2) {
        if (sOpen) {
            iInternal(str, str2);
        }
    }

    public static void iInternal(String str, String str2) {
        if (sOpen) {
            Log.i(TAG + str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78533w(String str) {
        m78534w("", str);
    }

    /* JADX INFO: renamed from: w */
    public static void m78532w(MUSInstance mUSInstance, String str) {
        if (sOpen) {
            wInternal(getInstTag(mUSInstance), str);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78534w(String str, String str2) {
        if (sOpen) {
            wInternal(str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78536w(String str, Throwable th) {
        if (sOpen) {
            wInternal(str, th);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78535w(String str, String str2, Throwable th) {
        if (sOpen) {
            wInternal(str, str2, th);
        }
    }

    public static void wInternal(String str, String str2) {
        wInternal(str, str2, null);
    }

    public static void wInternal(String str, String str2, Throwable th) {
        if (sOpen) {
            Log.w(TAG + str, str2, th);
        }
    }

    public static void wInternal(String str, Throwable th) {
        wInternal(str, "", th);
    }

    /* JADX INFO: renamed from: e */
    public static void m78524e(String str) {
        m78525e("", str);
    }

    /* JADX INFO: renamed from: e */
    public static void m78522e(MUSInstance mUSInstance, String str) {
        m78523e(mUSInstance, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: e */
    public static void m78523e(MUSInstance mUSInstance, String str, Throwable th) {
        eInternal(getInstTag(mUSInstance), str, th);
    }

    /* JADX INFO: renamed from: e */
    public static void m78528e(Throwable th) {
        m78527e("", th);
    }

    /* JADX INFO: renamed from: e */
    public static void m78525e(String str, String str2) {
        m78526e(str, str2, (Throwable) null);
    }

    /* JADX INFO: renamed from: e */
    public static void m78527e(String str, Throwable th) {
        m78526e(str, "", th);
    }

    /* JADX INFO: renamed from: e */
    public static void m78526e(String str, String str2, Throwable th) {
        eInternal(str, str2, th);
    }

    public static void eInternal(String str, String str2, Throwable th) {
        eInternal(str, str2, th, "Weex2 Java报错, 请查看adb logcat, 过滤'weex': \n");
    }

    public static void eInternal(String str, String str2, Throwable th, String str3) {
        Throwable targetException;
        if ((th instanceof InvocationTargetException) && (targetException = ((InvocationTargetException) th).getTargetException()) != null) {
            th = targetException;
        }
        ErrorCallback errorCallback = sErrorCallback;
        if (errorCallback != null) {
            errorCallback.onError(str, str2, th);
            return;
        }
        RemoteLogAdapter remoteLogAdapter = sRemoteAdapter;
        if (remoteLogAdapter != null) {
            remoteLogAdapter.log(str, str2, th);
        }
        if (!isOpen()) {
            errorLogcatOnly(str, str2, th);
        }
        if (th == null || !sOpen) {
            return;
        }
        makeToast(str3 + str2);
    }

    public static void errorLogcatOnly(String str, String str2, Throwable th) {
        Log.e(TAG + str, str2, th);
    }

    public static void makeToast(final String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Toast.makeText(MUSEnvironment.getApplication(), str, 0).show();
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.android.weex_framework.util.MUSLog.2
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(MUSEnvironment.getApplication(), str, 0).show();
                }
            });
        }
    }

    public static String exceptionToMsg(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static String getInstTag(MUSInstance mUSInstance) {
        return "[InstId " + mUSInstance.getInstanceId() + "]";
    }

    public static void setOpen(boolean z) {
        sOpen = z;
    }

    public static boolean isOpen() {
        return sOpen;
    }
}
