package org.aspectj.lang;

import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes8.dex */
public class NoAspectBoundException extends RuntimeException {
    Throwable cause;

    public NoAspectBoundException(String str, Throwable th) {
        if (th != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Exception while initializing ");
            stringBuffer.append(str);
            stringBuffer.append(ResponseProtocolType.COMMENT);
            stringBuffer.append(th);
            str = stringBuffer.toString();
        }
        super(str);
        this.cause = th;
    }

    public NoAspectBoundException() {
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
