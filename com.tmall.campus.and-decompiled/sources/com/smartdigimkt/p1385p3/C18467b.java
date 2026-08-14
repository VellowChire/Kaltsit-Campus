package com.smartdigimkt.p1385p3;

import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.smartdigimkt.p3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18467b extends FilterOutputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18468c f68262a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18467b(C18468c c18468c, FileOutputStream fileOutputStream) {
        super(fileOutputStream);
        this.f68262a = c18468c;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            ((FilterOutputStream) this).out.close();
        } catch (IOException unused) {
            this.f68262a.f68264b = true;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final void flush() {
        try {
            ((FilterOutputStream) this).out.flush();
        } catch (IOException unused) {
            this.f68262a.f68264b = true;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        try {
            ((FilterOutputStream) this).out.write(i);
        } catch (IOException unused) {
            this.f68262a.f68264b = true;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        try {
            ((FilterOutputStream) this).out.write(bArr, i, i2);
        } catch (IOException unused) {
            this.f68262a.f68264b = true;
        }
    }
}
