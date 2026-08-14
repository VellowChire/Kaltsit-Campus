package com.huawei.hms.availableupdate;

import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.b */
/* JADX INFO: compiled from: RandomFileOutputStream.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12500b extends OutputStream {

    /* JADX INFO: renamed from: a */
    public RandomAccessFile f53020a;

    public C12500b(File file, int i) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
            this.f53020a = randomAccessFile;
            randomAccessFile.setLength(i);
        } catch (FileNotFoundException unused) {
            HMSLog.m57337e("RandomFileOutputStream", "create  file stream failed");
        } catch (IOException unused2) {
            IOUtils.closeQuietly(this.f53020a);
            HMSLog.m57337e("RandomFileOutputStream", "create  file stream failed");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56295a(long j) throws IOException {
        this.f53020a.seek(j);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f53020a.close();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f53020a.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }
}
