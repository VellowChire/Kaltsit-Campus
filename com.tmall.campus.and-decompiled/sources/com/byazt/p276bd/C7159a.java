package com.byazt.p276bd;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.mrv.C8988dt;
import com.byazt.mrv.C8989t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: renamed from: com.byazt.bd.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_UNKNOWN_ERR, 63})
public class C7159a {
    /* JADX INFO: renamed from: vf */
    public void m29283vf(C8988dt c8988dt, RandomAccessFile randomAccessFile) throws Throwable {
        if (c8988dt == null || randomAccessFile == null) {
            throw new IOException("input parameters is null, cannot finalize zip file");
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                long filePointer = randomAccessFile.getFilePointer();
                m29280vf(c8988dt, byteArrayOutputStream2);
                m29279vf(c8988dt, byteArrayOutputStream2.size(), (int) filePointer, byteArrayOutputStream2);
                randomAccessFile.write(byteArrayOutputStream2.toByteArray());
                byteArrayOutputStream2.close();
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29280vf(C8988dt c8988dt, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        if (c8988dt.m42051vf() == null || c8988dt.m42051vf().m42076vf() == null || c8988dt.m42051vf().m42076vf().size() <= 0) {
            return;
        }
        Iterator<C8989t> it = c8988dt.m42051vf().m42076vf().iterator();
        while (it.hasNext()) {
            m29281vf(it.next(), byteArrayOutputStream, c8988dt.m42049dt());
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29281vf(C8989t c8989t, ByteArrayOutputStream byteArrayOutputStream, C7160t c7160t) throws IOException {
        if (c8989t == null) {
            throw new IOException("input parameters is null, cannot write local file header");
        }
        byte[] bArr = {0, 0};
        c7160t.m29291vf((OutputStream) byteArrayOutputStream, 33639248);
        c7160t.m29290vf(byteArrayOutputStream, 0);
        c7160t.m29290vf(byteArrayOutputStream, 0);
        c7160t.m29290vf(byteArrayOutputStream, 0);
        c7160t.m29290vf(byteArrayOutputStream, c8989t.m42069vf());
        c7160t.m29290vf(byteArrayOutputStream, 2081);
        c7160t.m29290vf(byteArrayOutputStream, 545);
        c7160t.m29291vf((OutputStream) byteArrayOutputStream, (int) c8989t.m42065mj());
        c7160t.m29291vf((OutputStream) byteArrayOutputStream, (int) c8989t.m42074y());
        c7160t.m29291vf((OutputStream) byteArrayOutputStream, (int) c8989t.m42061g());
        byte[] bArrM29282vf = new byte[0];
        if (c8989t.m42064l() != null && c8989t.m42064l().trim().length() > 0) {
            bArrM29282vf = m29282vf(c8989t.m42064l());
        }
        c7160t.m29290vf(byteArrayOutputStream, bArrM29282vf.length);
        int iM42075z = c8989t.m42075z();
        c7160t.m29290vf(byteArrayOutputStream, iM42075z);
        c7160t.m29290vf(byteArrayOutputStream, 0);
        byteArrayOutputStream.write(bArr);
        byteArrayOutputStream.write(bArr);
        byteArrayOutputStream.write(bArr);
        byteArrayOutputStream.write(bArr);
        c7160t.m29291vf((OutputStream) byteArrayOutputStream, (int) c8989t.m42063ju());
        if (bArrM29282vf.length > 0) {
            byteArrayOutputStream.write(bArrM29282vf);
        }
        if (iM42075z > 0) {
            byteArrayOutputStream.write(new byte[iM42075z]);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29279vf(C8988dt c8988dt, int i, int i2, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        c8988dt.m42049dt().m29291vf((OutputStream) byteArrayOutputStream, 101010256);
        c8988dt.m42049dt().m29290vf(byteArrayOutputStream, 0);
        c8988dt.m42049dt().m29290vf(byteArrayOutputStream, 0);
        int size = c8988dt.m42051vf().m42076vf().size();
        c8988dt.m42049dt().m29290vf(byteArrayOutputStream, size);
        c8988dt.m42049dt().m29290vf(byteArrayOutputStream, size);
        c8988dt.m42049dt().m29291vf((OutputStream) byteArrayOutputStream, i);
        c8988dt.m42049dt().m29291vf((OutputStream) byteArrayOutputStream, i2);
        c8988dt.m42049dt().m29290vf(byteArrayOutputStream, 0);
    }

    /* JADX INFO: renamed from: vf */
    private byte[] m29282vf(String str) {
        return str.getBytes(Charset.forName("UTF-8"));
    }
}
