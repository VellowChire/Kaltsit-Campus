package com.android.taobao.zstd;

/* JADX INFO: loaded from: classes2.dex */
public class ZstdException extends RuntimeException {
    private final long errCode;

    public ZstdException(String message) {
        super(message);
        this.errCode = 0L;
    }

    public ZstdException(long err) {
        super(Zstd.getErrorMessage(err));
        this.errCode = err;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.errCode == 0) {
            return super.getMessage();
        }
        return super.getMessage() + " errCode=" + this.errCode;
    }
}
