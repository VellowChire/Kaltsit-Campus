package org.spongy.x509.util;

/* JADX INFO: loaded from: classes9.dex */
public class StreamParsingException extends Exception {

    /* JADX INFO: renamed from: _e */
    Throwable f78980_e;

    public StreamParsingException(String str, Throwable th) {
        super(str);
        this.f78980_e = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f78980_e;
    }
}
