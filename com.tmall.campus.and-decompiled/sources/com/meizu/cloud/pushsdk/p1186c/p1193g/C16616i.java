package com.meizu.cloud.pushsdk.p1186c.p1193g;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C16616i implements InterfaceC16611d {

    /* JADX INFO: renamed from: a */
    public final C16609b f61848a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16620m f61849b;

    /* JADX INFO: renamed from: c */
    public boolean f61850c;

    public C16616i(InterfaceC16620m interfaceC16620m) {
        this(interfaceC16620m, new C16609b());
    }

    public C16616i(InterfaceC16620m interfaceC16620m, C16609b c16609b) {
        if (interfaceC16620m == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.f61848a = c16609b;
        this.f61849b = interfaceC16620m;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m
    /* JADX INFO: renamed from: b */
    public long mo72714b(C16609b c16609b, long j) throws IOException {
        if (c16609b == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.f61850c) {
            throw new IllegalStateException("closed");
        }
        C16609b c16609b2 = this.f61848a;
        if (c16609b2.f61832b == 0 && this.f61849b.mo72714b(c16609b2, 2048L) == -1) {
            return -1L;
        }
        return this.f61848a.mo72714b(c16609b, Math.min(j, this.f61848a.f61832b));
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f61850c) {
            return;
        }
        this.f61850c = true;
        this.f61849b.close();
        this.f61848a.m72735j();
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16611d
    /* JADX INFO: renamed from: d */
    public InputStream mo72728d() {
        return new InputStream() { // from class: com.meizu.cloud.pushsdk.c.g.i.1
            @Override // java.io.InputStream
            public int available() throws IOException {
                if (C16616i.this.f61850c) {
                    throw new IOException("closed");
                }
                return (int) Math.min(C16616i.this.f61848a.f61832b, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                C16616i.this.close();
            }

            @Override // java.io.InputStream
            public int read() throws IOException {
                if (C16616i.this.f61850c) {
                    throw new IOException("closed");
                }
                if (C16616i.this.f61848a.f61832b == 0 && C16616i.this.f61849b.mo72714b(C16616i.this.f61848a, 2048L) == -1) {
                    return -1;
                }
                return C16616i.this.f61848a.m72731f() & 255;
            }

            @Override // java.io.InputStream
            public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
                if (C16616i.this.f61850c) {
                    throw new IOException("closed");
                }
                C16622o.m72768a(bArr.length, i, i2);
                if (C16616i.this.f61848a.f61832b == 0 && C16616i.this.f61849b.mo72714b(C16616i.this.f61848a, 2048L) == -1) {
                    return -1;
                }
                return C16616i.this.f61848a.m72704a(bArr, i, i2);
            }

            public String toString() {
                return C16616i.this + ".inputStream()";
            }
        };
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16611d
    /* JADX INFO: renamed from: h */
    public String mo72733h() throws IOException {
        this.f61848a.mo72706a(this.f61849b);
        return this.f61848a.mo72733h();
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16611d
    /* JADX INFO: renamed from: i */
    public byte[] mo72734i() throws IOException {
        this.f61848a.mo72706a(this.f61849b);
        return this.f61848a.mo72734i();
    }

    public String toString() {
        return "buffer(" + this.f61849b + ")";
    }
}
