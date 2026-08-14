package com.p1580ut.mini.behavior.expression;

import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes8.dex */
class ExpressionException extends RuntimeException {
    private Throwable mRootCause;

    public ExpressionException() {
    }

    public ExpressionException(String str) {
        super(str);
    }

    public ExpressionException(Throwable th) {
        this.mRootCause = th;
    }

    public ExpressionException(String str, Throwable th) {
        super(str);
        this.mRootCause = th;
    }

    public Throwable getRootCause() {
        return this.mRootCause;
    }

    @Override // java.lang.Throwable
    public String toString() {
        if (getMessage() == null) {
            return this.mRootCause.toString();
        }
        if (this.mRootCause == null) {
            return getMessage();
        }
        return getMessage() + ResponseProtocolType.COMMENT + this.mRootCause;
    }
}
