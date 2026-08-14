package com.huawei.hms.opendevice;

import com.huawei.secure.android.common.encrypt.utils.HexUtil;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.a */
/* JADX INFO: compiled from: BaseUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12677a {
    /* JADX INFO: renamed from: a */
    public static String m57078a(byte[] bArr) {
        return HexUtil.byteArray2HexStr(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m57079a(String str) {
        return HexUtil.hexStr2ByteArray(str);
    }
}
