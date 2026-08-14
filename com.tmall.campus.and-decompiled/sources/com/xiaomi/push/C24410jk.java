package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.jk */
/* JADX INFO: loaded from: classes8.dex */
public final class C24410jk extends AbstractC24411jl {

    /* JADX INFO: renamed from: a */
    public int f77781a;

    /* JADX INFO: renamed from: a */
    public byte[] f77782a;

    /* JADX INFO: renamed from: b */
    public int f77783b;

    @Override // com.xiaomi.push.AbstractC24411jl
    /* JADX INFO: renamed from: a */
    public int mo85837a() {
        return this.f77781a;
    }

    @Override // com.xiaomi.push.AbstractC24411jl
    /* JADX INFO: renamed from: a */
    public int mo85834a(byte[] bArr, int i, int i2) {
        int iMo85841b = mo85841b();
        if (i2 > iMo85841b) {
            i2 = iMo85841b;
        }
        if (i2 > 0) {
            System.arraycopy(this.f77782a, this.f77781a, bArr, i, i2);
            mo85838a(i2);
        }
        return i2;
    }

    @Override // com.xiaomi.push.AbstractC24411jl
    /* JADX INFO: renamed from: a */
    public void mo85838a(int i) {
        this.f77781a += i;
    }

    /* JADX INFO: renamed from: a */
    public void m85839a(byte[] bArr) {
        m85842b(bArr, 0, bArr.length);
    }

    @Override // com.xiaomi.push.AbstractC24411jl
    /* JADX INFO: renamed from: a */
    public void mo85835a(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.AbstractC24411jl
    /* JADX INFO: renamed from: a */
    public byte[] mo85840a() {
        return this.f77782a;
    }

    @Override // com.xiaomi.push.AbstractC24411jl
    /* JADX INFO: renamed from: b */
    public int mo85841b() {
        return this.f77783b - this.f77781a;
    }

    /* JADX INFO: renamed from: b */
    public void m85842b(byte[] bArr, int i, int i2) {
        this.f77782a = bArr;
        this.f77781a = i;
        this.f77783b = i + i2;
    }
}
