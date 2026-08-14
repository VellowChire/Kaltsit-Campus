package com.taobao.orange.util;

import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.tlog.adapter.AdapterForTLog;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class OLog {
    public static volatile boolean isUseTlog = false;

    @Deprecated
    public static void setPrintLog(boolean z) {
    }

    @Deprecated
    public static void setUseTlog(boolean z) {
    }

    static {
        try {
            int i = AdapterForTLog.$r8$clinit;
            isUseTlog = true;
        } catch (ClassNotFoundException unused) {
            isUseTlog = false;
        }
    }

    public static class Level {
        public static int valueOf(String str) {
            char cCharAt = str.charAt(0);
            if (cCharAt == 'D') {
                return 1;
            }
            if (cCharAt == 'E') {
                return 4;
            }
            if (cCharAt == 'I') {
                return 2;
            }
            if (cCharAt != 'V') {
                return cCharAt != 'W' ? 5 : 3;
            }
            return 0;
        }
    }

    public static boolean isPrintLog(int i) {
        return !isUseTlog || i >= Level.valueOf(AdapterForTLog.getLogLevel());
    }

    /* JADX INFO: renamed from: v */
    public static void m78564v(String str, String str2, Object... objArr) {
        if (isPrintLog(0)) {
            if (isUseTlog) {
                AdapterForTLog.logv(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                Log.v(buildLogTag(str), buildLogMsg(str2, objArr));
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78560d(String str, String str2, Object... objArr) {
        if (isPrintLog(1)) {
            if (isUseTlog) {
                AdapterForTLog.logd(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                Log.d(buildLogTag(str), buildLogMsg(str2, objArr));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m78563i(String str, String str2, Object... objArr) {
        if (isPrintLog(2)) {
            if (isUseTlog) {
                AdapterForTLog.logi(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                Log.i(buildLogTag(str), buildLogMsg(str2, objArr));
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78566w(String str, String str2, Object... objArr) {
        if (isPrintLog(3)) {
            if (isUseTlog) {
                AdapterForTLog.logw(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                Log.w(buildLogTag(str), buildLogMsg(str2, objArr));
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78565w(String str, String str2, Throwable th, Object... objArr) {
        if (isPrintLog(3)) {
            if (isUseTlog) {
                AdapterForTLog.logw(buildLogTag(str), buildLogMsg(str2, objArr), th);
            } else {
                Log.w(buildLogTag(str), buildLogMsg(str2, objArr), th);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78562e(String str, String str2, Object... objArr) {
        if (isPrintLog(4)) {
            if (isUseTlog) {
                AdapterForTLog.loge(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                Log.e(buildLogTag(str), buildLogMsg(str2, objArr));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78561e(String str, String str2, Throwable th, Object... objArr) {
        if (isPrintLog(4)) {
            if (isUseTlog) {
                AdapterForTLog.loge(buildLogTag(str), buildLogMsg(str2, objArr), th);
            } else {
                Log.e(buildLogTag(str), buildLogMsg(str2, objArr), th);
            }
        }
    }

    public static String formatKv(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        if (obj == null) {
            obj = "";
        }
        sb.append(obj);
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        if (obj2 == null) {
            obj2 = "";
        }
        sb.append(obj2);
        return sb.toString();
    }

    public static String buildLogTag(String str) {
        return "NOrange." + str;
    }

    public static String buildLogMsg(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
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
                sb.append(formatKv(objArr[i], objArr[i2]));
                i += 2;
            }
            if (i == objArr.length - 1) {
                sb.append(TextNode.PADDING_TEXT);
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }
}
