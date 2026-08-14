package com.alipay.mobile.bqcscanservice;

/* JADX INFO: loaded from: classes2.dex */
public class BQCScanError {
    public String msg;
    public ErrorType type;

    public enum ErrorType {
        NoError,
        initEngineError,
        CameraOpenError,
        CameraPreviewError,
        ScanTypeNotSupport
    }

    public BQCScanError(ErrorType errorType, String str) {
        this.type = errorType;
        this.msg = str;
    }
}
