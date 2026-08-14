package anet.channel.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class ByteCounterInputStream extends InputStream {
    public long cnt = 0;

    /* JADX INFO: renamed from: is */
    public InputStream f156is;

    public ByteCounterInputStream(InputStream inputStream) {
        this.f156is = null;
        if (inputStream == null) {
            throw new NullPointerException("input stream cannot be null");
        }
        this.f156is = inputStream;
    }

    public long getReadByteCount() {
        return this.cnt;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        this.cnt++;
        return this.f156is.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f156is.read(bArr, i, i2);
        if (i3 != -1) {
            this.cnt += (long) i3;
        }
        return i3;
    }

    public ByteArrayOutputStream getByteArrayOutputStream(String str) {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                byte[] bArr = new byte[1024];
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int i = this.f156is.read(bArr);
                        if (i != -1) {
                            byteArrayOutputStream2.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (Throwable th) {
                                ALog.m356e("ByteCounterInputStream", "inputStream close fail, e=" + th.toString(), str, new Object[0]);
                                return byteArrayOutputStream2;
                            }
                        }
                    } catch (IOException e) {
                        e = e;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        ALog.m356e("ByteCounterInputStream", "inputStream io fail, e=" + e.toString(), str, new Object[0]);
                        try {
                            InputStream inputStream = this.f156is;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (Throwable th2) {
                            ALog.m356e("ByteCounterInputStream", "inputStream close fail, e=" + th2.toString(), str, new Object[0]);
                        }
                        return byteArrayOutputStream;
                    }
                }
                InputStream inputStream2 = this.f156is;
                if (inputStream2 == null) {
                    return byteArrayOutputStream2;
                }
                inputStream2.close();
                return byteArrayOutputStream2;
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th3) {
            try {
                InputStream inputStream3 = this.f156is;
                if (inputStream3 != null) {
                    inputStream3.close();
                }
            } catch (Throwable th4) {
                ALog.m356e("ByteCounterInputStream", "inputStream close fail, e=" + th4.toString(), str, new Object[0]);
            }
            throw th3;
        }
    }
}
