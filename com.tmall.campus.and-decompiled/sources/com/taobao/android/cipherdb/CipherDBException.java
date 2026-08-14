package com.taobao.android.cipherdb;

/* JADX INFO: loaded from: classes6.dex */
public class CipherDBException extends RuntimeException {
    private int errorCode;

    public CipherDBException() {
    }

    public CipherDBException(String str) {
        super(str);
    }

    public CipherDBException(int i, String str) {
        super(str);
        this.errorCode = i;
    }

    public CipherDBException(int i, String str, Throwable th) {
        super(str, th);
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
