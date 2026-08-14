package com.taobao.aranger.logs;

import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.tlog.adapter.AdapterForTLog;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class IPCLog {
    public static boolean isTlogValid = false;
    public static volatile boolean isUseTlog = true;

    static {
        try {
            int i = AdapterForTLog.$r8$clinit;
            isTlogValid = true;
        } catch (Exception unused) {
            isTlogValid = false;
        }
    }

    public static void setUseTlog(boolean z) {
        isUseTlog = z;
    }

    /* JADX INFO: renamed from: i */
    public static void m78547i(String str, String str2, Object... objArr) {
        if (isTlogValid && isUseTlog) {
            AdapterForTLog.logi(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            Log.i(buildLogTag(str), buildLogMsg(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78546e(String str, String str2, Object... objArr) {
        if (isTlogValid && isUseTlog) {
            AdapterForTLog.loge(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            Log.e(buildLogTag(str), buildLogMsg(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78545e(String str, String str2, Throwable th, Object... objArr) {
        if (isTlogValid && isUseTlog) {
            AdapterForTLog.loge(buildLogTag(str), buildLogMsg(str2, objArr), th);
        } else {
            Log.e(buildLogTag(str), buildLogMsg(str2, objArr), th);
        }
    }

    public static String buildLogTag(String str) {
        return "ARanger." + str;
    }

    public static String buildLogMsg(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(64);
        if (str != null) {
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
