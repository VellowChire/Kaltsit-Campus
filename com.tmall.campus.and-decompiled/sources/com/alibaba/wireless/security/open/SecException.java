package com.alibaba.wireless.security.open;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public class SecException extends Exception {
    public static final int ERROR_NULL_CONTEXT = -100;

    /* JADX INFO: renamed from: a */
    private int f4562a;

    public SecException(int i) {
        this.f4562a = i;
    }

    public SecException(String str, int i) {
        super(str);
        this.f4562a = i;
    }

    public SecException(String str, Throwable th, int i) {
        super(str, th);
        this.f4562a = i;
    }

    public SecException(Throwable th, int i) {
        super(th);
        this.f4562a = i;
    }

    public int getErrorCode() {
        return this.f4562a;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        printStream.println("ErrorCode = " + getErrorCode());
        super.printStackTrace(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        printWriter.println("ErrorCode = " + getErrorCode());
        super.printStackTrace(printWriter);
    }

    public void setErrorCode(int i) {
        this.f4562a = i;
    }
}
