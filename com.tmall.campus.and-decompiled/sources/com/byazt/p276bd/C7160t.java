package com.byazt.p276bd;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.byazt.bd.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_UNKNOWN_ERR, 15})
public class C7160t {

    /* JADX INFO: renamed from: vf */
    public final byte[] f29862vf = new byte[2];

    /* JADX INFO: renamed from: a */
    public final byte[] f29861a = new byte[4];

    /* JADX INFO: renamed from: vf */
    public int m29289vf(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.f29861a);
        return m29284a(this.f29861a);
    }

    /* JADX INFO: renamed from: a */
    public int m29288a(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.f29862vf);
        return m29286vf(this.f29862vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m29292vf(RandomAccessFile randomAccessFile, int i) throws IOException {
        m29287vf(this.f29862vf, i);
        randomAccessFile.write(this.f29862vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m29290vf(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        m29287vf(this.f29862vf, i);
        byteArrayOutputStream.write(this.f29862vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m29291vf(OutputStream outputStream, int i) throws IOException {
        m29285a(this.f29861a, i);
        outputStream.write(this.f29861a);
    }

    /* JADX INFO: renamed from: vf */
    private int m29286vf(byte[] bArr) {
        return ((bArr[1] & 255) << 8) | (bArr[0] & 255);
    }

    /* JADX INFO: renamed from: a */
    private int m29284a(byte[] bArr) {
        return ((((bArr[3] & 255) << 8) | (bArr[2] & 255)) << 16) | (bArr[0] & 255) | ((bArr[1] & 255) << 8);
    }

    /* JADX INFO: renamed from: vf */
    private void m29287vf(byte[] bArr, int i) {
        bArr[1] = (byte) (i >>> 8);
        bArr[0] = (byte) (i & 255);
    }

    /* JADX INFO: renamed from: a */
    private void m29285a(byte[] bArr, int i) {
        bArr[3] = (byte) (i >>> 24);
        bArr[2] = (byte) (i >>> 16);
        bArr[1] = (byte) (i >>> 8);
        bArr[0] = (byte) (i & 255);
    }
}
