package anet.channel.util;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class ALog {
    public static Object LOG_BREAK;
    public static boolean canUseTlog;
    public static boolean isPrintLog;
    public static volatile ILog log;
    public static Logcat logcat;

    public interface ILog {
        /* JADX INFO: renamed from: d */
        void mo348d(String str, String str2);

        /* JADX INFO: renamed from: e */
        void mo349e(String str, String str2);

        /* JADX INFO: renamed from: e */
        void mo350e(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: i */
        void mo351i(String str, String str2);

        boolean isPrintLog(int i);

        boolean isValid();

        /* JADX INFO: renamed from: w */
        void mo352w(String str, String str2);

        /* JADX INFO: renamed from: w */
        void mo353w(String str, String str2, Throwable th);
    }

    public static String buildLogTag(String str) {
        return str;
    }

    @Deprecated
    public static void setUseTlog(boolean z) {
    }

    public static class Logcat implements ILog {
        public int defaultLevel = 1;

        @Override // anet.channel.util.ALog.ILog
        public boolean isValid() {
            return true;
        }

        @Override // anet.channel.util.ALog.ILog
        /* JADX INFO: renamed from: d */
        public void mo348d(String str, String str2) {
            Log.d(str, str2);
        }

        @Override // anet.channel.util.ALog.ILog
        /* JADX INFO: renamed from: i */
        public void mo351i(String str, String str2) {
            Log.i(str, str2);
        }

        @Override // anet.channel.util.ALog.ILog
        /* JADX INFO: renamed from: w */
        public void mo352w(String str, String str2) {
            Log.w(str, str2);
        }

        @Override // anet.channel.util.ALog.ILog
        /* JADX INFO: renamed from: w */
        public void mo353w(String str, String str2, Throwable th) {
            Log.w(str, str2, th);
        }

        @Override // anet.channel.util.ALog.ILog
        /* JADX INFO: renamed from: e */
        public void mo349e(String str, String str2) {
            Log.e(str, str2);
        }

        @Override // anet.channel.util.ALog.ILog
        /* JADX INFO: renamed from: e */
        public void mo350e(String str, String str2, Throwable th) {
            Log.e(str, str2, th);
        }

        @Override // anet.channel.util.ALog.ILog
        public boolean isPrintLog(int i) {
            return i >= this.defaultLevel;
        }
    }

    static {
        Logcat logcat2 = new Logcat();
        logcat = logcat2;
        log = logcat2;
        LOG_BREAK = "|";
        isPrintLog = true;
        canUseTlog = true;
    }

    public static void setLog(ILog iLog) {
        if (iLog == null) {
            return;
        }
        if ((canUseTlog || !iLog.getClass().getSimpleName().toLowerCase().contains("tlog")) && iLog.isValid()) {
            log = iLog;
        }
    }

    public static boolean isPrintLog(int i) {
        if (isPrintLog && log != null) {
            return log.isPrintLog(i);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static void m354d(String str, String str2, String str3, Object... objArr) {
        if (!isPrintLog(1) || log == null) {
            return;
        }
        log.mo348d(buildLogTag(str), buildLogMsg(str2, str3, objArr));
    }

    /* JADX INFO: renamed from: i */
    public static void m357i(String str, String str2, String str3, Object... objArr) {
        if (!isPrintLog(2) || log == null) {
            return;
        }
        log.mo351i(buildLogTag(str), buildLogMsg(str2, str3, objArr));
    }

    /* JADX INFO: renamed from: w */
    public static void m359w(String str, String str2, String str3, Object... objArr) {
        if (!isPrintLog(3) || log == null) {
            return;
        }
        log.mo352w(buildLogTag(str), buildLogMsg(str2, str3, objArr));
    }

    /* JADX INFO: renamed from: w */
    public static void m358w(String str, String str2, String str3, Throwable th, Object... objArr) {
        if (!isPrintLog(3) || log == null) {
            return;
        }
        log.mo353w(buildLogTag(str), buildLogMsg(str2, str3, objArr), th);
    }

    /* JADX INFO: renamed from: e */
    public static void m356e(String str, String str2, String str3, Object... objArr) {
        if (!isPrintLog(4) || log == null) {
            return;
        }
        log.mo349e(buildLogTag(str), buildLogMsg(str2, str3, objArr));
    }

    /* JADX INFO: renamed from: e */
    public static void m355e(String str, String str2, String str3, Throwable th, Object... objArr) {
        if (!isPrintLog(4) || log == null) {
            return;
        }
        log.mo350e(buildLogTag(str), buildLogMsg(str2, str3, objArr), th);
    }

    public static String buildLogMsg(String str, String str2, Object... objArr) {
        if (str == null && str2 == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(64);
        if (!TextUtils.isEmpty(str2)) {
            sb.append(LOG_BREAK);
            sb.append("[seq:");
            sb.append(str2);
            sb.append("]");
        }
        if (str != null) {
            sb.append(TextNode.PADDING_TEXT);
            sb.append(str);
        }
        if (objArr != null) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i2 >= objArr.length) {
                    break;
                }
                sb.append(TextNode.PADDING_TEXT);
                Object obj = objArr[i];
                if (obj == null) {
                    obj = "";
                }
                sb.append(obj);
                sb.append(SymbolExpUtil.SYMBOL_COLON);
                Object obj2 = objArr[i2];
                if (obj2 == null) {
                    obj2 = "";
                }
                sb.append(obj2);
                i += 2;
            }
            if (i < objArr.length) {
                sb.append(TextNode.PADDING_TEXT);
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }
}
