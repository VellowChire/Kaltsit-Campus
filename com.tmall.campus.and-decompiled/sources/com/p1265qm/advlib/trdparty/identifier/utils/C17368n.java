package com.p1265qm.advlib.trdparty.identifier.utils;

import android.util.Base64;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.n */
/* JADX INFO: loaded from: classes6.dex */
public class C17368n {
    /* JADX INFO: renamed from: a */
    private static byte[] m76033a(String str) {
        byte[] bytes = str.getBytes();
        for (int i = 2; i < 15; i += 2) {
            byte b = bytes[i];
            int i2 = 32 - i;
            bytes[i] = bytes[i2];
            bytes[i2] = b;
            int i3 = i + 1;
            byte b2 = bytes[i3];
            int i4 = 33 - i;
            bytes[i3] = bytes[i4];
            bytes[i4] = b2;
        }
        byte[] bArrM76034b = m76034b(new String(bytes, SymbolExpUtil.CHARSET_UTF8));
        if (bArrM76034b != null) {
            try {
                return new byte[]{bArrM76034b[1], bArrM76034b[2], bArrM76034b[3], bArrM76034b[6], bArrM76034b[7], bArrM76034b[8], bArrM76034b[10], bArrM76034b[11], bArrM76034b[13], bArrM76034b[14], bArrM76034b[16], bArrM76034b[17], bArrM76034b[18], bArrM76034b[20], bArrM76034b[21], bArrM76034b[23]};
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m76034b(String str) {
        try {
            return Base64.decode(str, 8);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m76035c(String str) {
        if (str.length() < 24) {
            return "";
        }
        int length = str.length();
        byte[] bArrM76033a = null;
        if (length != 24) {
            if (length != 32) {
                if (length != 34) {
                    if (!str.startsWith("AC") || str.length() <= 35) {
                        return "";
                    }
                    bArrM76033a = new byte[16];
                    byte[] bArrM76034b = m76034b(str);
                    if (bArrM76034b != null) {
                        System.arraycopy(bArrM76034b, 2, bArrM76033a, 0, 16);
                    }
                } else if (str.startsWith("a")) {
                    try {
                        bArrM76033a = new byte[16];
                        byte[] bArrM76034b2 = m76034b(str);
                        if (bArrM76034b2 != null) {
                            System.arraycopy(bArrM76034b2, 1, bArrM76033a, 0, 16);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            } else if (str.startsWith("T")) {
                try {
                    bArrM76033a = m76033a(str);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } else if (str.startsWith("R")) {
            try {
                bArrM76033a = new byte[16];
                byte[] bArrM76034b3 = m76034b(str);
                if (bArrM76034b3 != null) {
                    System.arraycopy(bArrM76034b3, 1, bArrM76033a, 0, 16);
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
        return bArrM76033a != null ? m76032a(bArrM76033a) : "";
    }

    /* JADX INFO: renamed from: a */
    private static String m76032a(byte[] bArr) {
        try {
            return Base64.encodeToString(bArr, 11);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
