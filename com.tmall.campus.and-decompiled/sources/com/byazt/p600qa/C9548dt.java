package com.byazt.p600qa;

import com.byakv.p250z.TTEncryptUtils;
import com.byazt.p479kg.C8607vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.byazt.qa.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 50, 71})
public class C9548dt {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m45780vf(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                if (C8607vf.m39853y()) {
                    GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream2.write(str.getBytes("UTF-8"));
                        gZIPOutputStream = gZIPOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        gZIPOutputStream = gZIPOutputStream2;
                        try {
                            C9549fo.m45783a(th);
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            if (!C8607vf.m39853y()) {
                            }
                        } catch (Throwable th2) {
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e) {
                                    C9549fo.m45783a(e);
                                }
                            }
                            throw th2;
                        }
                    }
                } else {
                    byteArrayOutputStream.write(str.getBytes("UTF-8"));
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (gZIPOutputStream != null) {
                gZIPOutputStream.close();
            }
        } catch (IOException e2) {
            C9549fo.m45783a(e2);
        }
        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
        return !C8607vf.m39853y() ? TTEncryptUtils.m26483vf(byteArray2, byteArray2.length) : byteArray2;
    }
}
