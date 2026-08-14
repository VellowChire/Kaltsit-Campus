package com.byazt.p276bd;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.mrv.C8987a;
import com.byazt.mrv.C8988dt;
import com.byazt.mrv.C8989t;
import com.byazt.mrv.C8990vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.bd.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_UNKNOWN_ERR, 16})
public class C7161vf {
    /* JADX INFO: renamed from: vf */
    public C8988dt m29298vf(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(str, C13009t.f54750k);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (randomAccessFile.length() < 22) {
                throw new IOException("Zip file size less than minimum expected zip file size. Probably not a zip file or a corrupted zip file");
            }
            C8988dt c8988dt = new C8988dt(str);
            m29297vf(randomAccessFile, c8988dt);
            if (c8988dt.m42048a().m42045vf() != 0) {
                m29293a(randomAccessFile, c8988dt);
                try {
                    randomAccessFile.close();
                } catch (IOException unused) {
                }
                return c8988dt;
            }
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            return c8988dt;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29297vf(RandomAccessFile randomAccessFile, C8988dt c8988dt) throws IOException {
        randomAccessFile.seek(m29295t(randomAccessFile, c8988dt) + 4);
        C8987a c8987a = new C8987a();
        randomAccessFile.skipBytes(6);
        c8987a.m42046vf(c8988dt.m42049dt().m29288a(randomAccessFile));
        randomAccessFile.skipBytes(4);
        c8987a.m42047vf(c8988dt.m42049dt().m29289vf(randomAccessFile));
        c8988dt.m42052vf(c8987a);
    }

    /* JADX INFO: renamed from: a */
    private void m29293a(RandomAccessFile randomAccessFile, C8988dt c8988dt) throws IOException {
        C8990vf c8990vf = new C8990vf();
        ArrayList arrayList = new ArrayList();
        long jM42044a = c8988dt.m42048a().m42044a();
        long jM42045vf = c8988dt.m42048a().m42045vf();
        randomAccessFile.seek(jM42044a);
        for (int i = 0; i < jM42045vf; i++) {
            C8989t c8989t = new C8989t();
            if (c8988dt.m42049dt().m29289vf(randomAccessFile) != 33639248) {
                throw new IOException("Expected central directory entry not found (#" + (i + 1) + ")");
            }
            randomAccessFile.skipBytes(6);
            c8989t.m42070vf(c8988dt.m42049dt().m29288a(randomAccessFile));
            randomAccessFile.skipBytes(4);
            c8989t.m42071vf(c8988dt.m42049dt().m29289vf(randomAccessFile));
            c8989t.m42056a(c8988dt.m42049dt().m29289vf(randomAccessFile));
            c8989t.m42068t(c8988dt.m42049dt().m29289vf(randomAccessFile));
            int iM29288a = c8988dt.m42049dt().m29288a(randomAccessFile);
            c8989t.m42067t(iM29288a);
            c8989t.m42058dt(c8988dt.m42049dt().m29288a(randomAccessFile));
            int iM29288a2 = c8988dt.m42049dt().m29288a(randomAccessFile);
            randomAccessFile.skipBytes(8);
            c8989t.m42059dt(c8988dt.m42049dt().m29289vf(randomAccessFile));
            if (iM29288a > 0) {
                byte[] bArr = new byte[iM29288a];
                randomAccessFile.readFully(bArr);
                c8989t.m42072vf(m29296vf(bArr));
                randomAccessFile.skipBytes(c8989t.m42075z());
                if (iM29288a2 > 0) {
                    randomAccessFile.skipBytes(iM29288a2);
                }
                long filePointer = randomAccessFile.getFilePointer();
                randomAccessFile.seek(c8989t.m42063ju() + 28);
                c8989t.m42055a(c8988dt.m42049dt().m29288a(randomAccessFile));
                randomAccessFile.seek(filePointer);
                arrayList.add(c8989t);
            } else {
                throw new IOException("Invalid entry name in file header");
            }
        }
        c8990vf.m42077vf(arrayList);
        c8988dt.m42053vf(c8990vf);
    }

    /* JADX INFO: renamed from: t */
    private long m29295t(RandomAccessFile randomAccessFile, C8988dt c8988dt) throws IOException {
        long length = randomAccessFile.length();
        if (length < 22) {
            throw new IOException("Zip file size less than size of zip headers. Probably not a zip file.");
        }
        long j = length - 22;
        randomAccessFile.seek(j);
        return ((long) c8988dt.m42049dt().m29289vf(randomAccessFile)) == 101010256 ? j : m29294dt(randomAccessFile, c8988dt);
    }

    /* JADX INFO: renamed from: dt */
    private long m29294dt(RandomAccessFile randomAccessFile, C8988dt c8988dt) throws IOException {
        long length = randomAccessFile.length() - 22;
        for (long length2 = randomAccessFile.length() < 65536 ? randomAccessFile.length() : 65536L; length2 > 0 && length > 0; length2--) {
            length--;
            randomAccessFile.seek(length);
            if (c8988dt.m42049dt().m29289vf(randomAccessFile) == 101010256) {
                return length;
            }
        }
        throw new IOException("Zip headers not found. Probably not a zip file");
    }

    /* JADX INFO: renamed from: vf */
    private String m29296vf(byte[] bArr) {
        return new String(bArr, Charset.forName("UTF-8"));
    }
}
