package com.taobao.android.dxv4common.exception;

/* JADX INFO: loaded from: classes6.dex */
public class DXParserException extends DXRuntimeException {
    public DXParserException(String str) {
        super("DXParserException: " + str);
    }

    public DXParserException(String str, Throwable th) {
        super("DXParserException: " + str, th);
    }
}
