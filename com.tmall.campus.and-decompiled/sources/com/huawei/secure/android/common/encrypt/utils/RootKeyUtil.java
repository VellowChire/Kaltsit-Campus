package com.huawei.secure.android.common.encrypt.utils;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes5.dex */
public class RootKeyUtil {
    private static final String TAG = "RootKeyUtil";

    /* JADX INFO: renamed from: T */
    private byte[] f53794T = null;

    private RootKeyUtil() {
    }

    public static RootKeyUtil newInstance(String str, String str2, String str3, String str4) {
        RootKeyUtil rootKeyUtil = new RootKeyUtil();
        rootKeyUtil.m57439a(str, str2, str3, str4);
        return rootKeyUtil;
    }

    public static RootKeyUtil newInstance(String str, String str2, String str3, byte[] bArr) {
        RootKeyUtil rootKeyUtil = new RootKeyUtil();
        rootKeyUtil.m57440a(str, str2, str3, bArr);
        return rootKeyUtil;
    }

    /* JADX INFO: renamed from: a */
    private void m57439a(String str, String str2, String str3, String str4) {
        m57440a(str, str2, str3, HexUtil.hexStr2ByteArray(str4));
    }

    public byte[] getRootKey() {
        return (byte[]) this.f53794T.clone();
    }

    public String getRootKeyHex() {
        return HexUtil.byteArray2HexStr(this.f53794T);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    private void m57440a(String str, String str2, String str3, byte[] bArr) {
        C12763b.m57455d(TAG, "initRootKey: sha256");
        this.f53794T = BaseKeyUtil.exportRootKey(str, str2, str3, bArr, true);
    }
}
