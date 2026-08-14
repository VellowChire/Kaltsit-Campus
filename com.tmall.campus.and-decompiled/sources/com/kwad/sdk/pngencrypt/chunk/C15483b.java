package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15515n;
import com.kwad.sdk.pngencrypt.p1168a.C15479a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.InflaterInputStream;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15483b {
    public static final byte[] blv = m70523hp("IHDR");
    public static final byte[] blw = m70523hp("PLTE");
    public static final byte[] blx = m70523hp("IDAT");
    public static final byte[] bly = m70523hp("IEND");
    private static byte[] blz = new byte[4096];
    public static Pattern blA = Pattern.compile("[a-zA-Z][a-zA-Z][A-Z][a-zA-Z]");

    /* JADX INFO: renamed from: hp */
    public static byte[] m70523hp(String str) {
        return str.getBytes(C15515n.bld);
    }

    /* JADX INFO: renamed from: m */
    public static String m70528m(byte[] bArr) {
        return new String(bArr, C15515n.bld);
    }

    /* JADX INFO: renamed from: c */
    public static String m70520c(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, C15515n.bld);
    }

    /* JADX INFO: renamed from: n */
    public static String m70529n(byte[] bArr) {
        return new String(bArr, C15515n.ble);
    }

    /* JADX INFO: renamed from: d */
    public static String m70521d(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, C15515n.ble);
    }

    /* JADX INFO: renamed from: hq */
    public static boolean m70524hq(String str) {
        return Character.isUpperCase(str.charAt(0));
    }

    /* JADX INFO: renamed from: hr */
    public static boolean m70525hr(String str) {
        return Character.isUpperCase(str.charAt(1));
    }

    /* JADX INFO: renamed from: hs */
    public static boolean m70526hs(String str) {
        return !Character.isUpperCase(str.charAt(3));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m70519b(byte[] bArr, int i, int i2, boolean z) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream3;
        InflaterInputStream inflaterInputStream;
        InflaterInputStream inflaterInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr, i, i2);
            try {
                inflaterInputStream = new InflaterInputStream(byteArrayInputStream);
                try {
                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                } catch (Exception unused) {
                    byteArrayOutputStream2 = null;
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream2 = null;
                }
            } catch (Exception unused2) {
                byteArrayOutputStream3 = null;
                byteArrayOutputStream2 = null;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
                byteArrayOutputStream2 = null;
            }
            try {
                m70522g(inflaterInputStream, byteArrayOutputStream2);
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                C15479a.closeQuietly(inflaterInputStream);
                C15479a.closeQuietly(byteArrayInputStream);
                C15479a.closeQuietly(byteArrayOutputStream2);
                C15479a.closeQuietly(byteArrayOutputStream2);
                return byteArray;
            } catch (Exception unused3) {
                inflaterInputStream2 = inflaterInputStream;
                byteArrayOutputStream3 = byteArrayOutputStream2;
                C15479a.closeQuietly(inflaterInputStream2);
                C15479a.closeQuietly(byteArrayInputStream);
                C15479a.closeQuietly(byteArrayOutputStream2);
                C15479a.closeQuietly(byteArrayOutputStream3);
                return new byte[0];
            } catch (Throwable th3) {
                th = th3;
                inflaterInputStream2 = inflaterInputStream;
                byteArrayOutputStream = byteArrayOutputStream2;
                C15479a.closeQuietly(inflaterInputStream2);
                C15479a.closeQuietly(byteArrayInputStream);
                C15479a.closeQuietly(byteArrayOutputStream2);
                C15479a.closeQuietly(byteArrayOutputStream);
                throw th;
            }
        } catch (Exception unused4) {
            byteArrayOutputStream3 = null;
            byteArrayOutputStream2 = null;
            byteArrayInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            byteArrayOutputStream2 = null;
            byteArrayInputStream = null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m70522g(InputStream inputStream, OutputStream outputStream) {
        synchronized (blz) {
            while (true) {
                try {
                    int i = inputStream.read(blz);
                    if (i > 0) {
                        outputStream.write(blz, 0, i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<PngChunk> m70518a(List<PngChunk> list, InterfaceC15484c interfaceC15484c) {
        ArrayList arrayList = new ArrayList();
        for (PngChunk pngChunk : list) {
            if (interfaceC15484c.mo70530a(pngChunk)) {
                arrayList.add(pngChunk);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static String m70527i(byte[] bArr, int i) {
        if (bArr == null || bArr.length < 8) {
            return "?";
        }
        return m70520c(bArr, 4, 4);
    }
}
