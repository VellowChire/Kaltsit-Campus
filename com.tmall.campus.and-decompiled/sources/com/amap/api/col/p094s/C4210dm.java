package com.amap.api.col.p094s;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.amap.api.col.s.dm */
/* JADX INFO: compiled from: StrictLineReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4210dm implements Closeable {

    /* JADX INFO: renamed from: a */
    public static final Charset f8749a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    public final InputStream f8750b;

    /* JADX INFO: renamed from: c */
    public final Charset f8751c;

    /* JADX INFO: renamed from: d */
    public byte[] f8752d;

    /* JADX INFO: renamed from: e */
    public int f8753e;

    /* JADX INFO: renamed from: f */
    public int f8754f;

    public C4210dm(InputStream inputStream, Charset charset) {
        this(inputStream, charset, (byte) 0);
    }

    public C4210dm(InputStream inputStream, Charset charset, byte b) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (!charset.equals(f8749a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f8750b = inputStream;
        this.f8751c = charset;
        this.f8752d = new byte[8192];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this.f8750b) {
            try {
                if (this.f8752d != null) {
                    this.f8752d = null;
                    this.f8750b.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m6410a() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f8750b) {
            try {
                if (this.f8752d == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f8753e >= this.f8754f) {
                    m6411b();
                }
                for (int i3 = this.f8753e; i3 != this.f8754f; i3++) {
                    byte[] bArr2 = this.f8752d;
                    if (bArr2[i3] == 10) {
                        int i4 = this.f8753e;
                        if (i3 != i4) {
                            i2 = i3 - 1;
                            if (bArr2[i2] != 13) {
                                i2 = i3;
                            }
                        }
                        String str = new String(bArr2, i4, i2 - i4, this.f8751c.name());
                        this.f8753e = i3 + 1;
                        return str;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f8754f - this.f8753e) + 80) { // from class: com.amap.api.col.s.dm.1
                    @Override // java.io.ByteArrayOutputStream
                    public final String toString() {
                        int i5 = ((ByteArrayOutputStream) this).count;
                        if (i5 > 0 && ((ByteArrayOutputStream) this).buf[i5 - 1] == 13) {
                            i5--;
                        }
                        try {
                            return new String(((ByteArrayOutputStream) this).buf, 0, i5, C4210dm.this.f8751c.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byte[] bArr3 = this.f8752d;
                    int i5 = this.f8753e;
                    byteArrayOutputStream.write(bArr3, i5, this.f8754f - i5);
                    this.f8754f = -1;
                    m6411b();
                    i = this.f8753e;
                    while (i != this.f8754f) {
                        bArr = this.f8752d;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.f8753e;
                if (i != i6) {
                    byteArrayOutputStream.write(bArr, i6, i - i6);
                }
                this.f8753e = i + 1;
                return byteArrayOutputStream.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6411b() throws IOException {
        InputStream inputStream = this.f8750b;
        byte[] bArr = this.f8752d;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.f8753e = 0;
        this.f8754f = i;
    }
}
