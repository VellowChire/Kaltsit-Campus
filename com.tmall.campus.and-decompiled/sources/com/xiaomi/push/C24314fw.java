package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.xiaomi.push.fw */
/* JADX INFO: loaded from: classes8.dex */
public class C24314fw extends Exception {

    /* JADX INFO: renamed from: a */
    private C24324gf f76719a;

    /* JADX INFO: renamed from: a */
    private C24325gg f76720a;

    /* JADX INFO: renamed from: a */
    private Throwable f76721a;

    public C24314fw() {
        this.f76719a = null;
        this.f76720a = null;
        this.f76721a = null;
    }

    public C24314fw(C24324gf c24324gf) {
        this.f76720a = null;
        this.f76721a = null;
        this.f76719a = c24324gf;
    }

    public C24314fw(String str) {
        super(str);
        this.f76719a = null;
        this.f76720a = null;
        this.f76721a = null;
    }

    public C24314fw(String str, Throwable th) {
        super(str);
        this.f76719a = null;
        this.f76720a = null;
        this.f76721a = th;
    }

    public C24314fw(Throwable th) {
        this.f76719a = null;
        this.f76720a = null;
        this.f76721a = th;
    }

    /* JADX INFO: renamed from: a */
    public Throwable m84947a() {
        return this.f76721a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        C24324gf c24324gf;
        C24325gg c24325gg;
        String message = super.getMessage();
        return (message != null || (c24325gg = this.f76720a) == null) ? (message != null || (c24324gf = this.f76719a) == null) ? message : c24324gf.toString() : c24325gg.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f76721a != null) {
            printStream.println("Nested Exception: ");
            this.f76721a.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f76721a != null) {
            printWriter.println("Nested Exception: ");
            this.f76721a.printStackTrace(printWriter);
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String message = super.getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(ResponseProtocolType.COMMENT);
        }
        C24325gg c24325gg = this.f76720a;
        if (c24325gg != null) {
            sb.append(c24325gg);
        }
        C24324gf c24324gf = this.f76719a;
        if (c24324gf != null) {
            sb.append(c24324gf);
        }
        if (this.f76721a != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f76721a);
        }
        return sb.toString();
    }
}
