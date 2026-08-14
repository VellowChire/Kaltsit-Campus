package com.amap.api.col.p0933l;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.amap.api.col.3l.hr */
/* JADX INFO: compiled from: StrictLineReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4010hr implements Closeable {

    /* JADX INFO: renamed from: a */
    public static final Charset f7240a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    public final InputStream f7241b;

    /* JADX INFO: renamed from: c */
    public final Charset f7242c;

    /* JADX INFO: renamed from: d */
    public byte[] f7243d;

    /* JADX INFO: renamed from: e */
    public int f7244e;

    /* JADX INFO: renamed from: f */
    public int f7245f;

    public C4010hr(InputStream inputStream, Charset charset) {
        this(inputStream, charset, (byte) 0);
    }

    public C4010hr(InputStream inputStream, Charset charset, byte b) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (!charset.equals(f7240a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f7241b = inputStream;
        this.f7242c = charset;
        this.f7243d = new byte[8192];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this.f7241b) {
            try {
                if (this.f7243d != null) {
                    this.f7243d = null;
                    this.f7241b.close();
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
    public final String m4961a() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f7241b) {
            try {
                if (this.f7243d == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f7244e >= this.f7245f) {
                    m4962b();
                }
                for (int i3 = this.f7244e; i3 != this.f7245f; i3++) {
                    byte[] bArr2 = this.f7243d;
                    if (bArr2[i3] == 10) {
                        int i4 = this.f7244e;
                        if (i3 != i4) {
                            i2 = i3 - 1;
                            if (bArr2[i2] != 13) {
                                i2 = i3;
                            }
                        }
                        String str = new String(bArr2, i4, i2 - i4, this.f7242c.name());
                        this.f7244e = i3 + 1;
                        return str;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f7245f - this.f7244e) + 80) { // from class: com.amap.api.col.3l.hr.1
                    @Override // java.io.ByteArrayOutputStream
                    public final String toString() {
                        int i5 = ((ByteArrayOutputStream) this).count;
                        if (i5 > 0 && ((ByteArrayOutputStream) this).buf[i5 - 1] == 13) {
                            i5--;
                        }
                        try {
                            return new String(((ByteArrayOutputStream) this).buf, 0, i5, C4010hr.this.f7242c.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byte[] bArr3 = this.f7243d;
                    int i5 = this.f7244e;
                    byteArrayOutputStream.write(bArr3, i5, this.f7245f - i5);
                    this.f7245f = -1;
                    m4962b();
                    i = this.f7244e;
                    while (i != this.f7245f) {
                        bArr = this.f7243d;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.f7244e;
                if (i != i6) {
                    byteArrayOutputStream.write(bArr, i6, i - i6);
                }
                this.f7244e = i + 1;
                return byteArrayOutputStream.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4962b() throws IOException {
        InputStream inputStream = this.f7241b;
        byte[] bArr = this.f7243d;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.f7244e = 0;
        this.f7245f = i;
    }
}
