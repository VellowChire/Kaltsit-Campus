package com.beizi.fusion;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.beizi.fusion.u8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6626u8 implements InterfaceC6461oa {

    /* JADX INFO: renamed from: com.beizi.fusion.u8$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6626u8 f26578a = new C6626u8();
    }

    /* JADX INFO: renamed from: a */
    private static void m24723a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                AbstractC6556rm.m24193a(e);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m24724c(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (IOException e) {
            e = e;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        } catch (Throwable th) {
            th = th;
            gZIPOutputStream = null;
            byteArrayOutputStream = byteArrayOutputStream2;
            gZIPOutputStream2 = gZIPOutputStream;
            m24723a(gZIPOutputStream2);
            m24723a(byteArrayOutputStream);
            throw th;
        }
        try {
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        } catch (IOException e2) {
            e = e2;
            gZIPOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            m24723a(gZIPOutputStream2);
            m24723a(byteArrayOutputStream);
            throw th;
        }
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            m24723a(gZIPOutputStream);
            m24723a(byteArrayOutputStream);
            return byteArray;
        } catch (IOException e3) {
            e = e3;
            try {
                AbstractC6556rm.m24193a(e);
                m24723a(gZIPOutputStream);
                m24723a(byteArrayOutputStream);
                return null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream2 = byteArrayOutputStream;
                byteArrayOutputStream = byteArrayOutputStream2;
                gZIPOutputStream2 = gZIPOutputStream;
                m24723a(gZIPOutputStream2);
                m24723a(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            gZIPOutputStream2 = gZIPOutputStream;
            m24723a(gZIPOutputStream2);
            m24723a(byteArrayOutputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m24725d(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream2;
        ByteArrayOutputStream byteArrayOutputStream;
        Closeable closeable;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream2;
        Closeable closeable2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream);
                } catch (IOException e) {
                    e = e;
                    gZIPInputStream2 = null;
                } catch (Throwable th2) {
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    th = th2;
                    gZIPInputStream2 = null;
                }
            } catch (IOException e2) {
                e = e2;
                gZIPInputStream2 = null;
                byteArrayInputStream = null;
            } catch (Throwable th3) {
                closeable = byteArrayOutputStream;
                th = th3;
                gZIPInputStream2 = null;
            }
            try {
                byte[] bArr2 = new byte[2048];
                while (true) {
                    int i = gZIPInputStream2.read(bArr2);
                    if (i < 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        m24723a(gZIPInputStream2);
                        m24723a(byteArrayInputStream);
                        m24723a(byteArrayOutputStream);
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i);
                }
            } catch (IOException e3) {
                e = e3;
                try {
                    AbstractC6556rm.m24193a(e);
                    m24723a(gZIPInputStream2);
                    m24723a(byteArrayInputStream);
                    m24723a(byteArrayOutputStream);
                    return null;
                } catch (Throwable th4) {
                    ByteArrayOutputStream byteArrayOutputStream3 = byteArrayOutputStream;
                    gZIPInputStream = gZIPInputStream2;
                    th = th4;
                    closeable2 = byteArrayOutputStream3;
                    GZIPInputStream gZIPInputStream3 = gZIPInputStream;
                    th = th;
                    gZIPInputStream2 = gZIPInputStream3;
                    ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
                    closeable = closeable2;
                    closeable2 = byteArrayInputStream2;
                    m24723a(gZIPInputStream2);
                    m24723a(closeable2);
                    m24723a(closeable);
                    throw th;
                }
            } catch (Throwable th5) {
                byteArrayOutputStream2 = byteArrayOutputStream;
                th = th5;
                closeable2 = byteArrayInputStream;
                closeable = byteArrayOutputStream2;
                m24723a(gZIPInputStream2);
                m24723a(closeable2);
                m24723a(closeable);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            gZIPInputStream2 = null;
            byteArrayOutputStream = null;
            byteArrayInputStream = null;
        } catch (Throwable th6) {
            th = th6;
            gZIPInputStream = null;
            byteArrayInputStream = null;
            GZIPInputStream gZIPInputStream32 = gZIPInputStream;
            th = th;
            gZIPInputStream2 = gZIPInputStream32;
            ByteArrayInputStream byteArrayInputStream22 = byteArrayInputStream;
            closeable = closeable2;
            closeable2 = byteArrayInputStream22;
            m24723a(gZIPInputStream2);
            m24723a(closeable2);
            m24723a(closeable);
            throw th;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6461oa
    /* JADX INFO: renamed from: b */
    public byte[] mo21304b(byte[] bArr) {
        try {
            return m24724c(bArr);
        } catch (IOException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    private C6626u8() {
        if (b.f26578a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6626u8 m24722a() {
        return b.f26578a;
    }

    @Override // com.beizi.fusion.InterfaceC6461oa
    /* JADX INFO: renamed from: a */
    public byte[] mo21303a(byte[] bArr) {
        try {
            return m24725d(bArr);
        } catch (IOException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }
}
