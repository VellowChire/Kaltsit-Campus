package com.huawei.hms.hatool;

/* JADX INFO: renamed from: com.huawei.hms.hatool.o0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12653o0 {

    /* JADX INFO: renamed from: a */
    public byte[] f53395a;

    /* JADX INFO: renamed from: b */
    public int f53396b = 0;

    public C12653o0(int i) {
        this.f53395a = null;
        this.f53395a = new byte[i];
    }

    /* JADX INFO: renamed from: a */
    public void m56950a(byte[] bArr, int i) {
        if (i <= 0) {
            return;
        }
        byte[] bArr2 = this.f53395a;
        int length = bArr2.length;
        int i2 = this.f53396b;
        if (length - i2 >= i) {
            System.arraycopy(bArr, 0, bArr2, i2, i);
        } else {
            byte[] bArr3 = new byte[(bArr2.length + i) << 1];
            System.arraycopy(bArr2, 0, bArr3, 0, i2);
            System.arraycopy(bArr, 0, bArr3, this.f53396b, i);
            this.f53395a = bArr3;
        }
        this.f53396b += i;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m56951a() {
        int i = this.f53396b;
        if (i <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f53395a, 0, bArr, 0, i);
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public int m56952b() {
        return this.f53396b;
    }
}
