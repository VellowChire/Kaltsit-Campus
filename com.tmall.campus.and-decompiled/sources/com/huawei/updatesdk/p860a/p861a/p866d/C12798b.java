package com.huawei.updatesdk.p860a.p861a.p866d;

import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12798b {

    /* JADX INFO: renamed from: b */
    private int f53977b = 1024;

    /* JADX INFO: renamed from: c */
    private int f53978c = 0;

    /* JADX INFO: renamed from: a */
    private byte[] f53976a = new byte[1024];

    /* JADX INFO: renamed from: a */
    public static String m57647a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b >>> 4) & 15];
            i += 2;
            cArr2[i2] = cArr[b & 15];
        }
        return String.valueOf(cArr2);
    }

    /* JADX INFO: renamed from: a */
    public String m57648a() {
        int i = this.f53978c;
        if (i <= 0) {
            return null;
        }
        try {
            return new String(this.f53976a, 0, i, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m57649a(byte[] bArr, int i) {
        if (i <= 0) {
            return;
        }
        byte[] bArr2 = this.f53976a;
        int length = bArr2.length;
        int i2 = this.f53978c;
        if (length - i2 >= i) {
            System.arraycopy(bArr, 0, bArr2, i2, i);
        } else {
            byte[] bArr3 = new byte[(bArr2.length + i) << 1];
            System.arraycopy(bArr2, 0, bArr3, 0, i2);
            System.arraycopy(bArr, 0, bArr3, this.f53978c, i);
            this.f53976a = bArr3;
        }
        this.f53978c += i;
    }
}
