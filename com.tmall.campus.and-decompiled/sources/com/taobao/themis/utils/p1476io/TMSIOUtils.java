package com.taobao.themis.utils.p1476io;

/* JADX INFO: loaded from: classes7.dex */
public class TMSIOUtils {
    public static final TMSByteArrayPool sByteArrayPool = new TMSByteArrayPool(20480);

    public static TMSByteArrayPool getByteArrayPool() {
        return sByteArrayPool;
    }

    public static byte[] getBuf(int i) {
        return getByteArrayPool().getBuf(i);
    }
}
