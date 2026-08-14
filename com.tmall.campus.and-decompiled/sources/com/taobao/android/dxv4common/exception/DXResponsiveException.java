package com.taobao.android.dxv4common.exception;

/* JADX INFO: loaded from: classes6.dex */
public class DXResponsiveException extends DXRuntimeException {
    public DXResponsiveException(String str) {
        super("DXResponsiveException: " + str);
    }

    public DXResponsiveException(String str, Throwable th) {
        super("DXResponsiveException: " + str, th);
    }
}
