package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: renamed from: com.xiaomi.push.jj */
/* JADX INFO: loaded from: classes8.dex */
public class C24409jj extends AbstractC24411jl {

    /* JADX INFO: renamed from: a */
    public int f77779a;

    /* JADX INFO: renamed from: a */
    public C24392it f77780a;

    public C24409jj(int i) {
        this.f77780a = new C24392it(i);
    }

    @Override // com.xiaomi.push.AbstractC24411jl
    /* JADX INFO: renamed from: a */
    public int mo85834a(byte[] bArr, int i, int i2) {
        byte[] bArrM85785a = this.f77780a.m85785a();
        if (i2 > this.f77780a.m85784a() - this.f77779a) {
            i2 = this.f77780a.m85784a() - this.f77779a;
        }
        if (i2 > 0) {
            System.arraycopy(bArrM85785a, this.f77779a, bArr, i, i2);
            this.f77779a += i2;
        }
        return i2;
    }

    @Override // com.xiaomi.push.AbstractC24411jl
    /* JADX INFO: renamed from: a */
    public void mo85835a(byte[] bArr, int i, int i2) throws IOException {
        this.f77780a.write(bArr, i, i2);
    }

    /* JADX INFO: renamed from: a_ */
    public int m85836a_() {
        return this.f77780a.size();
    }
}
