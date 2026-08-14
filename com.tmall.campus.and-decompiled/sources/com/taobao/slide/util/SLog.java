package com.taobao.slide.util;

import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.tlog.adapter.AdapterForTLog;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class SLog {
    public static volatile boolean isUseTLog = false;

    public static void setUseTLog(boolean z) {
        if (z) {
            try {
                int i = AdapterForTLog.$r8$clinit;
            } catch (Throwable unused) {
                return;
            }
        }
        isUseTLog = z;
    }

    /* JADX INFO: renamed from: v */
    public static void m78586v(String str, String str2, Object... objArr) {
        if (isUseTLog) {
            AdapterForTLog.logv(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            Log.v(buildLogTag(str), buildLogMsg(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78582d(String str, String str2, Object... objArr) {
        if (isUseTLog) {
            AdapterForTLog.logd(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            Log.d(buildLogTag(str), buildLogMsg(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m78585i(String str, String str2, Object... objArr) {
        if (isUseTLog) {
            AdapterForTLog.logi(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            Log.i(buildLogTag(str), buildLogMsg(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78588w(String str, String str2, Object... objArr) {
        if (isUseTLog) {
            AdapterForTLog.logw(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            Log.w(buildLogTag(str), buildLogMsg(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78587w(String str, String str2, Throwable th, Object... objArr) {
        if (isUseTLog) {
            AdapterForTLog.logw(buildLogTag(str), buildLogMsg(str2, objArr), th);
        } else {
            Log.w(buildLogTag(str), buildLogMsg(str2, objArr), th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78584e(String str, String str2, Object... objArr) {
        if (isUseTLog) {
            AdapterForTLog.loge(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            Log.e(buildLogTag(str), buildLogMsg(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78583e(String str, String str2, Throwable th, Object... objArr) {
        if (isUseTLog) {
            AdapterForTLog.loge(buildLogTag(str), buildLogMsg(str2, objArr), th);
        } else {
            Log.e(buildLogTag(str), buildLogMsg(str2, objArr), th);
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
        return "NSlide." + str;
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
