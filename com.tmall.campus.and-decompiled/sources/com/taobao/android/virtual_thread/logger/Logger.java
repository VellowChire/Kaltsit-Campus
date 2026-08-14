package com.taobao.android.virtual_thread.logger;

import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes6.dex */
public class Logger {
    private static final String TAG = "VThread";
    private static boolean isDebug = false;
    private static LogInterface sLog = new LogImpl();

    public interface LogInterface {
        /* JADX INFO: renamed from: d */
        void mo78514d(String str, Object... objArr);

        /* JADX INFO: renamed from: e */
        void mo78515e(String str, Object... objArr);

        /* JADX INFO: renamed from: i */
        void mo78516i(String str, Object... objArr);

        void printThrowable(Throwable th);

        void throwException(Throwable th);

        /* JADX INFO: renamed from: v */
        void mo78517v(String str, Object... objArr);

        /* JADX INFO: renamed from: w */
        void mo78518w(String str, Object... objArr);
    }

    private Logger() {
    }

    public static boolean isDebug() {
        return isDebug;
    }

    public static void setDebug(boolean z) {
        isDebug = z;
    }

    public static void setLog(LogInterface logInterface) {
        sLog = logInterface;
    }

    /* JADX INFO: renamed from: i */
    public static void m78511i(String str, Object... objArr) {
        if (isDebug) {
            sLog.mo78516i(str, objArr);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78508d(String str, Object... objArr) {
        if (isDebug) {
            sLog.mo78514d(str, objArr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78513w(String str, Object... objArr) {
        if (isDebug) {
            sLog.mo78518w(str, objArr);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m78512v(String str, Object... objArr) {
        if (isDebug) {
            sLog.mo78517v(str, objArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78509e(String str, Object... objArr) {
        sLog.mo78515e(str, objArr);
    }

    /* JADX INFO: renamed from: f */
    public static void m78510f(String str, Object... objArr) {
        sLog.mo78515e(str, objArr);
    }

    public static void throwException(Throwable th) {
        if (isDebug) {
            sLog.throwException(th);
        }
    }

    public static void printThrowable(Throwable th) {
        sLog.printThrowable(th);
    }

    public static String format2String(Object... objArr) {
        if (objArr != null) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                if (obj.getClass().isArray()) {
                    for (Object obj2 : (Object[]) obj) {
                        sb.append("->");
                        sb.append(obj2);
                    }
                } else {
                    sb.append("->");
                    sb.append(obj);
                }
            }
            return sb.toString();
        }
        return "";
    }

    public static class LogImpl implements LogInterface {
        private LogImpl() {
        }

        @Override // com.taobao.android.virtual_thread.logger.Logger.LogInterface
        /* JADX INFO: renamed from: i */
        public void mo78516i(String str, Object... objArr) {
            Log.i(Logger.TAG, format2String(str, objArr));
        }

        @Override // com.taobao.android.virtual_thread.logger.Logger.LogInterface
        /* JADX INFO: renamed from: d */
        public void mo78514d(String str, Object... objArr) {
            Log.d(Logger.TAG, format2String(str, objArr));
        }

        @Override // com.taobao.android.virtual_thread.logger.Logger.LogInterface
        /* JADX INFO: renamed from: w */
        public void mo78518w(String str, Object... objArr) {
            Log.w(Logger.TAG, format2String(str, objArr));
        }

        @Override // com.taobao.android.virtual_thread.logger.Logger.LogInterface
        /* JADX INFO: renamed from: e */
        public void mo78515e(String str, Object... objArr) {
            Log.e(Logger.TAG, format2String(str, objArr));
        }

        @Override // com.taobao.android.virtual_thread.logger.Logger.LogInterface
        /* JADX INFO: renamed from: v */
        public void mo78517v(String str, Object... objArr) {
            Log.v(Logger.TAG, format2String(str, objArr));
        }

        @Override // com.taobao.android.virtual_thread.logger.Logger.LogInterface
        public void throwException(Throwable th) {
            if (Logger.isDebug) {
                throw new RuntimeException(th);
            }
        }

        @Override // com.taobao.android.virtual_thread.logger.Logger.LogInterface
        public void printThrowable(Throwable th) {
            th.printStackTrace();
            if (th.getMessage() != null) {
                Logger.m78509e("exception", th.getClass().getSimpleName(), th.getMessage());
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    Logger.m78509e("exception", stackTraceElement.getClassName(), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
                }
                Logger.m78509e("exception", "-----------");
            }
        }

        private static String format2String(String str, Object... objArr) {
            StringBuilder sb = new StringBuilder();
            sb.append(TextNode.PADDING_TEXT);
            sb.append(str);
            if (objArr != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        sb.append("->");
                        sb.append(obj.toString());
                    }
                }
                return sb.toString();
            }
            return "";
        }
    }
}
