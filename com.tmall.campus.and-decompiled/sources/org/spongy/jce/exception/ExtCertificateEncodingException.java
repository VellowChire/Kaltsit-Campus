package org.spongy.jce.exception;

import java.security.cert.CertificateEncodingException;

/* JADX INFO: loaded from: classes9.dex */
public class ExtCertificateEncodingException extends CertificateEncodingException {
    private Throwable cause;

    public ExtCertificateEncodingException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
