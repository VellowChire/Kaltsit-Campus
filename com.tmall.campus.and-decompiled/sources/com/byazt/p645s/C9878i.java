package com.byazt.p645s;

import com.byazt.p356et.C7703w;
import com.byazt.p513m.BaseException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1574uc.crashsdk.export.LogType;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.byazt.s.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LogType.UNEXP_OTHER, 73})
public class C9878i implements Closeable {

    /* JADX INFO: renamed from: a */
    public FileDescriptor f44471a;

    /* JADX INFO: renamed from: t */
    public RandomAccessFile f44472t;

    /* JADX INFO: renamed from: vf */
    public BufferedOutputStream f44473vf;

    public C9878i(File file, int i) throws BaseException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.f44472t = randomAccessFile;
            this.f44471a = randomAccessFile.getFD();
            if (i > 0) {
                int i2 = 8192;
                if (i >= 8192) {
                    i2 = 131072;
                    i = i > 131072 ? i2 : i;
                }
                this.f44473vf = new BufferedOutputStream(new FileOutputStream(this.f44472t.getFD()), i);
                return;
            }
            this.f44473vf = new BufferedOutputStream(new FileOutputStream(this.f44472t.getFD()));
        } catch (IOException e) {
            throw new BaseException(1039, e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47634vf(byte[] bArr, int i, int i2) throws IOException {
        this.f44473vf.write(bArr, i, i2);
    }

    /* JADX INFO: renamed from: vf */
    public void m47632vf() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.f44473vf;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.flush();
        }
        FileDescriptor fileDescriptor = this.f44471a;
        if (fileDescriptor != null) {
            fileDescriptor.sync();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47629a() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.f44473vf;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.flush();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m47631t() throws IOException {
        FileDescriptor fileDescriptor = this.f44471a;
        if (fileDescriptor != null) {
            fileDescriptor.sync();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        C7703w.m33547vf(this.f44472t, this.f44473vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m47633vf(long j) throws IOException {
        this.f44472t.seek(j);
    }

    /* JADX INFO: renamed from: a */
    public void m47630a(long j) throws IOException {
        this.f44472t.setLength(j);
    }
}
