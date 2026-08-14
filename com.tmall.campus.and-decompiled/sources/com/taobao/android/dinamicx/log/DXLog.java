package com.taobao.android.dinamicx.log;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXLog {
    public static final String TAG = "DinamicX";
    public static final String TAG_BASELINE = "DinamicX_Baseline";
    public static final String TAG_SCRIPT_EXPR = "DinamicX_ScriptExpr";
    public static boolean isOpen = false;

    /* JADX INFO: renamed from: v */
    public static void m78481v(String str, String... strArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.v(str, joinString(strArr));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78471d(String str) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.d("DinamicX", joinString(str));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78473e(String str) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.e("DinamicX", joinString(str));
        }
    }

    public static void errorScriptExpr(String str) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.e(TAG_SCRIPT_EXPR, joinString(str));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78472d(String str, String... strArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.d(str, joinString(strArr));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m78478i(String str, String... strArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.i(str, joinString(strArr));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78483w(String str, String... strArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.w(str, joinString(strArr));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78482w(String str, Throwable th, String... strArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.w(str, joinString(strArr), th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78477e(String str, String... strArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            String strJoinString = joinString(strArr);
            if (TextUtils.isEmpty(str)) {
                Log.e("DinamicX", strJoinString);
            } else {
                Log.e(str, strJoinString);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78476e(String str, Object... objArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            String strJoinObject = joinObject(objArr);
            if (TextUtils.isEmpty(str)) {
                Log.e("DinamicX", strJoinObject);
            } else {
                Log.e(str, strJoinObject);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78475e(String str, Throwable th, String... strArr) {
        if (DinamicXEngine.isDebug() || isOpen) {
            Log.e(str, joinString(strArr), th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78474e(String str, String str2, Throwable th) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.e(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m78479p(String str, long j) {
        if (DinamicXEngine.isDebug() || isOpen) {
            Log.e("DinamicX_perform", str + " : " + ((System.nanoTime() - j) / 1000000.0d) + " ms");
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m78480p(Object... objArr) {
        if (DinamicXEngine.isDebug() || isOpen) {
            longLogE("DinamicX_perform", TextUtils.join(TextNode.PADDING_TEXT, objArr));
        }
    }

    public static void longLogE(String str, String str2) {
        if ((!DinamicXEngine.isDebug() && !isOpen) || str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        if (str2.length() <= 3072) {
            Log.e(str, str2);
            return;
        }
        while (str2.length() > 3072) {
            String strSubstring = str2.substring(0, 3072);
            str2 = str2.replace(strSubstring, "");
            Log.e(str, strSubstring);
        }
        Log.e(str, str2);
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

    private static String joinObject(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        if (objArr.length == 1) {
            return JSON.toJSONString(objArr[0]);
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(JSON.toJSONString(obj));
            sb.append(TextNode.PADDING_TEXT);
        }
        return sb.toString();
    }

    public static void print(String str) {
        if (isOpen || DinamicXEngine.isDebug()) {
            m78472d("DinamicX", str);
        }
    }

    public static void printE(String str) {
        if (isOpen || DinamicXEngine.isDebug()) {
            m78477e("DinamicX", str);
        }
    }

    public static void performLog(String str, String str2) {
        if (DinamicXEngine.isDebug() || isOpen) {
            if (!TextUtils.isEmpty(str)) {
                Log.i("DinamicX_perform_" + str, str2);
                return;
            }
            Log.i("DinamicX_perform", str2);
        }
    }

    public static void logdBindingX(String... strArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.d("DXAnimationProcess", joinString(strArr));
        }
    }

    public static void logeBindingX(String... strArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.e("DXAnimationProcess", joinString(strArr));
        }
    }

    public static void logdBindingXUpdate(String... strArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.d("DXAnimationUpdate", joinString(strArr));
        }
    }

    public static void logBaseLine(String... strArr) {
        if (isOpen || DinamicXEngine.isDebug()) {
            Log.d(TAG_BASELINE, joinString(strArr));
        }
    }

    public static void releaseLog(String... strArr) {
        if (DXABGlobalManager.isOpenReleaseLog()) {
            Log.e("DinamicXRelease", joinString(strArr));
        }
    }

    public static void logConsume(String... strArr) {
        if (DXABGlobalManager.isOpenConsumeLog()) {
            Log.e("DinamicXConsume", joinString(strArr));
        }
    }

    public static void logEventChain(String... strArr) {
        if (DXABGlobalManager.isOpenEventChainLog()) {
            Log.e("DXEventChain", joinString(strArr));
        }
    }

    public static void logNanoEventChain(String... strArr) {
        if (DXABGlobalManager.isOpenEventChainLog()) {
            Log.e("DXNanoEventChain", joinString(strArr));
        }
    }
}
