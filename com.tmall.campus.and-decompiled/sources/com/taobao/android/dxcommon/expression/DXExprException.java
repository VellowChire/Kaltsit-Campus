package com.taobao.android.dxcommon.expression;

import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;

/* JADX INFO: loaded from: classes6.dex */
public class DXExprException extends RuntimeException {
    public DXExprException(String str) {
        super("DXExprException: " + str);
        DXLog.m78477e("DXExpressionVMNew", "DXExprException: " + str);
    }

    public DXExprException(String str, Throwable th) {
        super("DXExprException: " + str, th);
        DXLog.m78477e("DXExpressionVMNew", "DXExprException: " + DXExceptionUtil.getStackTrace(th));
    }
}
