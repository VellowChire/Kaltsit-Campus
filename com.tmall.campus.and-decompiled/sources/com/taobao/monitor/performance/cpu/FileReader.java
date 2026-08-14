package com.taobao.monitor.performance.cpu;

import com.kuaishou.weapon.p887p0.C13009t;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes6.dex */
public class FileReader {
    public final byte[] mBuffer;
    public RandomAccessFile mFile;
    public final String mPath;

    public FileReader(String str, byte[] bArr) throws ParseException {
        this.mPath = str;
        this.mBuffer = bArr;
    }

    public int read() {
        RandomAccessFile randomAccessFile = this.mFile;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.seek(0L);
            } catch (IOException unused) {
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            if (this.mFile != null) {
                return -1;
            }
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.mPath, C13009t.f54750k);
                this.mFile = randomAccessFile2;
                return randomAccessFile2.read(this.mBuffer);
            } catch (IOException e) {
                throw new ParseException("RAF err: " + e.getMessage());
            }
        } finally {
            close();
        }
    }

    public void close() {
        RandomAccessFile randomAccessFile = this.mFile;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            } catch (Throwable th) {
                this.mFile = null;
                throw th;
            }
            this.mFile = null;
        }
    }

    public void finalize() throws Throwable {
        close();
    }
}
