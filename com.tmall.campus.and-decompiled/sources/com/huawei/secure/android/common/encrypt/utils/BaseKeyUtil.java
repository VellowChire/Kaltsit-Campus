package com.huawei.secure.android.common.encrypt.utils;

import android.annotation.SuppressLint;
import com.huawei.secure.android.common.encrypt.hash.PBKDF2;

/* JADX INFO: loaded from: classes5.dex */
public class BaseKeyUtil {

    /* JADX INFO: renamed from: M */
    private static final int f53787M = 16;

    /* JADX INFO: renamed from: N */
    private static final int f53788N = 16;

    /* JADX INFO: renamed from: O */
    private static final int f53789O = 10000;
    private static final String TAG = "BaseKeyUtil";

    /* JADX INFO: renamed from: a */
    private static int m57432a(int i, int i2, int i3) {
        if (i2 < i) {
            i = i2;
        }
        return i3 < i ? i3 : i;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57433a(int i) {
        return i >= 16;
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, boolean z) {
        return exportRootKey(str, str2, str3, bArr, 16, z);
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, int i, boolean z) {
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray3 = HexUtil.hexStr2ByteArray(str3);
        int iM57432a = m57432a(bArrHexStr2ByteArray.length, bArrHexStr2ByteArray2.length, bArrHexStr2ByteArray3.length);
        if (!m57434a(iM57432a, bArr)) {
            throw new IllegalArgumentException("key length must be more than 128bit.");
        }
        char[] cArr = new char[iM57432a];
        for (int i2 = 0; i2 < iM57432a; i2++) {
            cArr[i2] = (char) ((bArrHexStr2ByteArray[i2] ^ bArrHexStr2ByteArray2[i2]) ^ bArrHexStr2ByteArray3[i2]);
        }
        if (!z) {
            C12763b.m57455d(TAG, "exportRootKey: sha1");
            return PBKDF2.pbkdf2(cArr, bArr, 10000, i * 8);
        }
        C12763b.m57455d(TAG, "exportRootKey: sha256");
        return PBKDF2.pbkdf2SHA256(cArr, bArr, 10000, i * 8);
    }

    public static byte[] exportRootKey(String str, String str2, String str3, String str4, int i, boolean z) {
        return exportRootKey(str, str2, str3, HexUtil.hexStr2ByteArray(str4), i, z);
    }

    public static String exportHexRootKey(String str, String str2, String str3, byte[] bArr, int i, boolean z) {
        return HexUtil.byteArray2HexStr(exportRootKey(str, str2, str3, bArr, i, z));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57434a(int i, byte[] bArr) {
        return m57433a(i) & m57435e(bArr);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m57435e(byte[] bArr) {
        return bArr.length >= 16;
    }
}
