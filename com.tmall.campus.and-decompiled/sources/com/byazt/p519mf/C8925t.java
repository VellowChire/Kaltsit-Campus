package com.byazt.p519mf;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.byazt.mf.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 580, 15})
public class C8925t implements Closeable {

    /* JADX INFO: renamed from: a */
    public final Charset f39570a;

    /* JADX INFO: renamed from: dt */
    public int f39571dt;

    /* JADX INFO: renamed from: i */
    public int f39572i;

    /* JADX INFO: renamed from: t */
    public byte[] f39573t;

    /* JADX INFO: renamed from: vf */
    public final InputStream f39574vf;

    public C8925t(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public C8925t(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C8924dt.f39569vf)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f39574vf = inputStream;
        this.f39570a = charset;
        this.f39573t = new byte[i];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f39574vf) {
            try {
                if (this.f39573t != null) {
                    this.f39573t = null;
                    this.f39574vf.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m41689vf() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f39574vf) {
            try {
                if (this.f39573t == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f39571dt >= this.f39572i) {
                    m41686t();
                }
                for (int i3 = this.f39571dt; i3 != this.f39572i; i3++) {
                    byte[] bArr2 = this.f39573t;
                    if (bArr2[i3] == 10) {
                        int i4 = this.f39571dt;
                        if (i3 != i4) {
                            i2 = i3 - 1;
                            if (bArr2[i2] != 13) {
                                i2 = i3;
                            }
                        }
                        String str = new String(bArr2, i4, i2 - i4, this.f39570a.name());
                        this.f39571dt = i3 + 1;
                        return str;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f39572i - this.f39571dt) + 80) { // from class: com.byazt.mf.t.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        int i5 = ((ByteArrayOutputStream) this).count;
                        if (i5 > 0 && ((ByteArrayOutputStream) this).buf[i5 - 1] == 13) {
                            i5--;
                        }
                        try {
                            return new String(((ByteArrayOutputStream) this).buf, 0, i5, C8925t.this.f39570a.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byte[] bArr3 = this.f39573t;
                    int i5 = this.f39571dt;
                    byteArrayOutputStream.write(bArr3, i5, this.f39572i - i5);
                    this.f39572i = -1;
                    m41686t();
                    i = this.f39571dt;
                    while (i != this.f39572i) {
                        bArr = this.f39573t;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.f39571dt;
                if (i != i6) {
                    byteArrayOutputStream.write(bArr, i6, i - i6);
                }
                this.f39571dt = i + 1;
                return byteArrayOutputStream.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41688a() {
        return this.f39572i == -1;
    }

    /* JADX INFO: renamed from: t */
    private void m41686t() throws IOException {
        InputStream inputStream = this.f39574vf;
        byte[] bArr = this.f39573t;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.f39571dt = 0;
        this.f39572i = i;
    }
}
