package com.alibaba.sdk.android.oss.common.utils;

import android.util.Base64;

/* JADX INFO: loaded from: classes2.dex */
public class BinaryUtil {
    public static String toBase64String(byte[] bArr) {
        return new String(Base64.encode(bArr, 0)).trim();
    }
}
