package org.android.spdy;

/* JADX INFO: loaded from: classes8.dex */
public class SpdyErrorException extends RuntimeException {
    private int error;

    public SpdyErrorException(int i) {
        this.error = i;
    }

    public SpdyErrorException(String str, int i) {
        super(str);
        this.error = i;
    }

    public SpdyErrorException(String str, Throwable th, int i) {
        super(str, th);
        this.error = i;
    }

    public SpdyErrorException(Throwable th, int i) {
        super(th);
        this.error = i;
    }

    public int SpdyErrorGetCode() {
        return this.error;
    }
}
