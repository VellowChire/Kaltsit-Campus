package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.jl */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24411jl {
    /* JADX INFO: renamed from: a */
    public int mo85837a() {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo85834a(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: a */
    public void mo85838a(int i) {
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo85835a(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: a */
    public byte[] mo85840a() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public int mo85841b() {
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public int m85843b(byte[] bArr, int i, int i2) throws C24412jm {
        int i3 = 0;
        while (i3 < i2) {
            int iMo85834a = mo85834a(bArr, i + i3, i2 - i3);
            if (iMo85834a <= 0) {
                throw new C24412jm("Cannot read. Remote side has closed. Tried to read " + i2 + " bytes, but only got " + i3 + " bytes.");
            }
            i3 += iMo85834a;
        }
        return i3;
    }
}
