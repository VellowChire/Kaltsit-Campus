package com.byazt.ajc;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.njz.C9150vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.byazt.ajc.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 73})
public class C6989i {

    /* JADX INFO: renamed from: vf */
    public final RandomAccessFile f28335vf;

    public C6989i(File file, String str) throws vf {
        try {
            this.f28335vf = new RandomAccessFile(file, str);
        } catch (FileNotFoundException e) {
            throw new vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m26845vf(long j) throws vf {
        try {
            this.f28335vf.seek(j);
        } catch (IOException e) {
            throw new vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m26846vf(byte[] bArr, int i, int i2) throws vf {
        try {
            this.f28335vf.write(bArr, i, i2);
        } catch (IOException e) {
            throw new vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m26844vf() {
        C9150vf.m42939vf(this.f28335vf);
    }

    /* JADX INFO: renamed from: com.byazt.ajc.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 304})
    public static class vf extends Exception {
        public vf(Throwable th) {
            super(th);
        }
    }
}
