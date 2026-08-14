package com.byazt.p389gj;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: com.byazt.gj.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 57, 73})
public class C7979i extends InputStream {

    /* JADX INFO: renamed from: a */
    public HttpURLConnection f34484a;

    /* JADX INFO: renamed from: vf */
    public InputStream f34485vf;

    public C7979i(InputStream inputStream, HttpURLConnection httpURLConnection) {
        this.f34485vf = inputStream;
        this.f34484a = httpURLConnection;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        InputStream inputStream = this.f34485vf;
        if (inputStream != null) {
            return inputStream.read();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        InputStream inputStream = this.f34485vf;
        if (inputStream != null) {
            return inputStream.read(bArr);
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        InputStream inputStream = this.f34485vf;
        if (inputStream != null) {
            return inputStream.read(bArr, i, i2);
        }
        return 0;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        InputStream inputStream = this.f34485vf;
        if (inputStream != null) {
            return inputStream.skip(j);
        }
        return 0L;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.f34485vf;
        if (inputStream != null) {
            return inputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f34485vf;
        if (inputStream != null) {
            inputStream.close();
            this.f34485vf = null;
        }
        HttpURLConnection httpURLConnection = this.f34484a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.f34484a = null;
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        InputStream inputStream = this.f34485vf;
        if (inputStream != null) {
            inputStream.mark(i);
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        InputStream inputStream = this.f34485vf;
        if (inputStream != null) {
            inputStream.reset();
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        InputStream inputStream = this.f34485vf;
        if (inputStream != null) {
            return inputStream.markSupported();
        }
        return false;
    }
}
