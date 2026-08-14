package com.taobao.phenix.loader.network;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkResponseException extends RuntimeException {
    private final int mExtraCode;
    private final int mHttpCode;

    public NetworkResponseException(int i, String str, int i2, Throwable th) {
        super(str, th);
        this.mHttpCode = i;
        this.mExtraCode = i2;
    }

    public NetworkResponseException(int i, String str) {
        this(i, str, 0, null);
    }

    public int getHttpCode() {
        return this.mHttpCode;
    }

    public int getExtraCode() {
        return this.mExtraCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + "(httpCode=" + this.mHttpCode + ", extraCode=" + this.mExtraCode + ", desc=" + getMessage() + ")";
    }
}
