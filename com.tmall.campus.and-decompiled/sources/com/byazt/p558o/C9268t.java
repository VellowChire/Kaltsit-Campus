package com.byazt.p558o;

import com.anythink.core.common.p183r.C5084g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.o.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1293, 15})
public class C9268t {

    /* JADX INFO: renamed from: vf */
    public static final char[] f41162vf = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: vf */
    public static String m43784vf(File file) {
        return m43785vf(file, 9, 8192L);
    }

    /* JADX INFO: renamed from: vf */
    public static String m43785vf(File file, int i, long j) {
        if (file != null) {
            try {
                if (file.exists()) {
                    return m43777a(file, i, j);
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public static int m43778vf(String str, File file) {
        return m43779vf(str, file, (InterfaceC9267a) null);
    }

    /* JADX INFO: renamed from: vf */
    public static int m43779vf(String str, File file, InterfaceC9267a interfaceC9267a) {
        int i;
        long j;
        String strM43777a;
        if (str == null || str.length() == 0) {
            return 2;
        }
        try {
            if (interfaceC9267a != null) {
                if (interfaceC9267a.mo43774vf() <= 0) {
                    try {
                        interfaceC9267a.mo43772a();
                    } catch (Throwable unused) {
                    }
                    return 5;
                }
            } else if (file == null || !file.exists()) {
                return 5;
            }
            try {
                vf vfVarM43780vf = m43780vf(str);
                if (vfVarM43780vf == null) {
                    i = -1;
                    j = -1;
                } else {
                    if (vfVarM43780vf.f41167vf > 1) {
                        return 3;
                    }
                    i = vfVarM43780vf.f41166t;
                    j = vfVarM43780vf.f41164dt;
                }
                vf vfVarM43780vf2 = null;
                try {
                    if (interfaceC9267a != null) {
                        strM43777a = m43783vf(interfaceC9267a, i, j);
                    } else {
                        strM43777a = m43777a(file, i, j);
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                    strM43777a = null;
                }
                if (strM43777a != null && strM43777a.length() != 0) {
                    if (vfVarM43780vf == null || (vfVarM43780vf.f41167vf == 1 && vfVarM43780vf.f41163a == 1)) {
                        if (strM43777a.equals(str)) {
                            return 0;
                        }
                    } else if (vfVarM43780vf.f41165i != null) {
                        try {
                            vfVarM43780vf2 = m43780vf(strM43777a);
                        } catch (Throwable unused2) {
                        }
                        if (vfVarM43780vf2 != null && vfVarM43780vf.f41166t == vfVarM43780vf2.f41166t && vfVarM43780vf.f41164dt == vfVarM43780vf2.f41164dt && vfVarM43780vf.f41165i.equals(vfVarM43780vf2.f41165i)) {
                            return 0;
                        }
                    }
                    return 1;
                }
                return 6;
            } catch (Throwable unused3) {
                return 4;
            }
        } catch (Throwable unused4) {
            return 99;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m43777a(File file, int i, long j) throws Exception {
        return m43783vf(new C9269vf(file), i, j);
    }

    /* JADX INFO: renamed from: vf */
    private static String m43783vf(InterfaceC9267a interfaceC9267a, int i, long j) throws Exception {
        long j2;
        int i2 = i;
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        if (messageDigest == null) {
            return "";
        }
        try {
            long jMo43774vf = interfaceC9267a.mo43774vf();
            long j3 = 0;
            if (i2 <= 0 || j <= 0 || ((long) i2) * j > (8 * jMo43774vf) / 10) {
                j2 = jMo43774vf;
                i2 = 1;
            } else {
                j2 = j;
            }
            byte[] bArr = new byte[8192];
            m43787vf(interfaceC9267a, messageDigest, bArr, 0L, j2);
            if (i2 > 2) {
                int i3 = i2 - 1;
                long j4 = (jMo43774vf - (((long) i2) * j2)) / ((long) i3);
                int i4 = 1;
                while (i4 < i3) {
                    j3 += j2 + j4;
                    m43787vf(interfaceC9267a, messageDigest, bArr, j3, j2);
                    i4++;
                    i3 = i3;
                }
            }
            if (i2 > 1) {
                m43787vf(interfaceC9267a, messageDigest, bArr, jMo43774vf - j2, j2);
            }
            String strM43786vf = m43786vf(messageDigest.digest());
            if (i2 != 1 || j2 != jMo43774vf) {
                String str = m43781vf(i2, j2) + ";" + strM43786vf;
                try {
                    interfaceC9267a.mo43772a();
                } catch (Throwable unused) {
                }
                return str;
            }
            try {
                interfaceC9267a.mo43772a();
            } catch (Throwable unused2) {
            }
            return strM43786vf;
        } catch (Throwable th) {
            try {
                interfaceC9267a.mo43772a();
            } catch (Throwable unused3) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m43787vf(InterfaceC9267a interfaceC9267a, MessageDigest messageDigest, byte[] bArr, long j, long j2) throws IOException {
        interfaceC9267a.mo43775vf(j, j2);
        long j3 = 0;
        while (j3 < j2) {
            int iMo43773vf = interfaceC9267a.mo43773vf(bArr, 0, (int) Math.min(j2 - j3, bArr.length));
            if (iMo43773vf <= 0) {
                throw new IOException("updateSample unexpected readCount <= 0, readCount = " + iMo43773vf + ", readTotalCount = " + j3 + ", sampleSize = " + j2);
            }
            messageDigest.update(bArr, 0, iMo43773vf);
            j3 += (long) iMo43773vf;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m43786vf(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        int length = bArr.length * 2;
        char[] cArr = new char[length];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f41162vf;
            cArr[i] = cArr2[(b & 255) >> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr, 0, length);
    }

    /* JADX INFO: renamed from: vf */
    private static String m43781vf(int i, long j) {
        return "ttmd5:1:1:" + m43782vf(i) + C5084g.f16817a + m43782vf(j);
    }

    /* JADX INFO: renamed from: vf */
    private static vf m43780vf(String str) throws Exception {
        if (!str.startsWith("ttmd5:")) {
            return null;
        }
        String[] strArrSplit = str.split(";");
        String[] strArrSplit2 = strArrSplit[0].split(SymbolExpUtil.SYMBOL_COLON);
        vf vfVar = new vf();
        vfVar.f41167vf = Integer.parseInt(strArrSplit2[1]);
        if (vfVar.f41167vf > 1) {
            return vfVar;
        }
        vfVar.f41163a = Integer.parseInt(strArrSplit2[2]);
        String[] strArrSplit3 = strArrSplit2[3].split(C5084g.f16817a);
        vfVar.f41166t = (int) m43776a(strArrSplit3[0]);
        vfVar.f41164dt = m43776a(strArrSplit3[1]);
        vfVar.f41165i = strArrSplit[1];
        return vfVar;
    }

    /* JADX INFO: renamed from: vf */
    private static String m43782vf(long j) {
        return Long.toHexString((j << 4) + 31);
    }

    /* JADX INFO: renamed from: a */
    private static long m43776a(String str) throws RuntimeException {
        return (Long.parseLong(str, 16) - 31) >> 4;
    }

    /* JADX INFO: renamed from: com.byazt.o.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1293, 77})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f41163a;

        /* JADX INFO: renamed from: dt */
        public long f41164dt;

        /* JADX INFO: renamed from: i */
        public String f41165i;

        /* JADX INFO: renamed from: t */
        public int f41166t;

        /* JADX INFO: renamed from: vf */
        public int f41167vf;

        private vf() {
        }
    }
}
