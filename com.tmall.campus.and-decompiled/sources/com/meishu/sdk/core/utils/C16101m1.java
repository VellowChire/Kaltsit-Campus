package com.meishu.sdk.core.utils;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.m1 */
/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16101m1 {
    /* JADX INFO: renamed from: a */
    public static String m71934a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String upperCase = Integer.toHexString(b & 255).toUpperCase();
            if (upperCase.length() == 1) {
                sb.append("0");
                sb.append(upperCase);
            } else {
                sb.append(upperCase);
            }
        }
        return sb.toString();
    }
}
