package com.byazt.enx;

import com.byazt.eyk.C7723a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.byazt.enx.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1345, 15})
public class C7658t {
    /* JADX INFO: renamed from: vf */
    public static long m33243vf(String str, String str2) {
        File fileM33242t = m33242t(str, str2);
        if (fileM33242t.exists()) {
            return fileM33242t.length();
        }
        File fileM33241a = m33241a(str, str2);
        if (fileM33241a.exists()) {
            return fileM33241a.length();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public static File m33241a(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2 + ".temp");
    }

    /* JADX INFO: renamed from: t */
    public static File m33242t(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33244vf(RandomAccessFile randomAccessFile, byte[] bArr, long j, int i) throws IOException {
        try {
            randomAccessFile.seek(j);
            randomAccessFile.write(bArr, 0, i);
            return true;
        } catch (Throwable th) {
            C7723a.m33732vf("VideoFilesUtils", "append failed", th);
            return false;
        }
    }
}
