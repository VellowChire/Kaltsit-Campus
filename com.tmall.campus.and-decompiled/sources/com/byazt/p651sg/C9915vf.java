package com.byazt.p651sg;

import com.byazt.p323dg.C7503a;
import com.byazt.p388gh.C7973t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.byazt.sg.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 634, 16})
public class C9915vf {
    /* JADX INFO: renamed from: vf */
    public static String m47903vf(String str, String str2) {
        return str + File.separator + str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: vf */
    public static byte[] m47904vf(C7973t c7973t) {
        FileInputStream fileInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream2;
        ByteArrayOutputStream byteArrayOutputStream2;
        ByteArrayOutputStream byteArrayOutputStream3;
        ?? cacheDir = c7973t.m35591h().getCacheDir();
        String url = c7973t.getUrl();
        if (cacheDir != 0 && url != null) {
            File file = new File((File) cacheDir, url);
            if (file.exists()) {
                ?? IsFile = file.isFile();
                try {
                    if (IsFile != 0) {
                        try {
                            FileInputStream fileInputStream3 = new FileInputStream(file);
                            try {
                                byteArrayOutputStream3 = new ByteArrayOutputStream();
                            } catch (OutOfMemoryError e) {
                                e = e;
                                byteArrayOutputStream2 = null;
                                fileInputStream2 = fileInputStream3;
                            } catch (Throwable th) {
                                th = th;
                                byteArrayOutputStream = null;
                                fileInputStream = fileInputStream3;
                            }
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = fileInputStream3.read(bArr);
                                    if (i != -1) {
                                        byteArrayOutputStream3.write(bArr, 0, i);
                                    } else {
                                        return byteArrayOutputStream3.toByteArray();
                                    }
                                }
                            } catch (OutOfMemoryError e2) {
                                e = e2;
                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                fileInputStream2 = fileInputStream3;
                                C8826qa.m41121a("LocalResHelp", e.toString());
                                cacheDir = byteArrayOutputStream2;
                                IsFile = fileInputStream2;
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                byteArrayOutputStream = byteArrayOutputStream3;
                                fileInputStream = fileInputStream3;
                                C8826qa.m41121a("LocalResHelp", th.toString());
                                cacheDir = byteArrayOutputStream;
                                IsFile = fileInputStream;
                                return null;
                            }
                        } catch (OutOfMemoryError e3) {
                            e = e3;
                            fileInputStream2 = null;
                            byteArrayOutputStream2 = null;
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream = null;
                            byteArrayOutputStream = null;
                        }
                    }
                } finally {
                    C7503a.m32099vf(IsFile);
                    C7503a.m32099vf(cacheDir);
                }
            }
        }
        return null;
    }
}
