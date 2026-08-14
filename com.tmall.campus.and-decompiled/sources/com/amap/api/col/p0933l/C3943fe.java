package com.amap.api.col.p0933l;

import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.fe */
/* JADX INFO: compiled from: AESMD5Util.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3943fe {
    /* JADX INFO: renamed from: a */
    public static byte[] m4266a() {
        try {
            return m4267a("16,99,86,77,511,98,86,97,511,99,86,77,511,18,48,97,511,99,86,77,511,58,601,77,511,58,48,77,511,58,86,87,511,18,48,97,511,58,86,87,511,18,48,97,511,98,48,87,511,98,48,97,511,99,86,77,511,58,221,77,511,98,601,87");
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMU", "grk");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m4269b() {
        try {
            return m4267a("16,18,86,97,511,18,48,97,511,18,86,97,511,58,86,77,511,18,86,97,511,58,48,77,511,18,86,97,511,58,601,77,511,18,86,97,511,58,221,77,511,18,86,97,511,58,86,87,511,18,86,97,511,58,48,87,511,18,86,97,511,58,601,87");
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMU", "giv");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m4267a(String str) {
        try {
            String[] strArrSplit = new StringBuffer(str).reverse().toString().split(SymbolExpUtil.SYMBOL_COMMA);
            int length = strArrSplit.length;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = Byte.parseByte(strArrSplit[i]);
            }
            String[] strArrSplit2 = new StringBuffer(new String(C3975gj.m4716a(new String(bArr)), "UTF-8")).reverse().toString().split(SymbolExpUtil.SYMBOL_COMMA);
            byte[] bArr2 = new byte[strArrSplit2.length];
            for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
                bArr2[i2] = Byte.parseByte(strArrSplit2[i2]);
            }
            return bArr2;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMU", "rcs");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m4268a(byte[] bArr) {
        try {
            return C3949fk.m4448b(m4266a(), bArr, m4269b());
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m4270b(byte[] bArr) {
        try {
            return C3949fk.m4445a(m4266a(), bArr, m4269b());
        } catch (Exception unused) {
            return new byte[0];
        }
    }
}
