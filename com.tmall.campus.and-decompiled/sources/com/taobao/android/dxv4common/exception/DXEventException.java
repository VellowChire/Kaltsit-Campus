package com.taobao.android.dxv4common.exception;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventException extends DXRuntimeException {
    public DXEventException(String str) {
        super("DXParserException: " + str);
    }

    public DXEventException(String str, Throwable th) {
        super("DXParserException: " + str, th);
    }
}
