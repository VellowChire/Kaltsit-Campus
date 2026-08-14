package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15515n;
import com.kwad.sdk.pngencrypt.PngjException;
import java.io.ByteArrayInputStream;
import java.util.zip.CRC32;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15485d {
    public final byte[] blB;
    private CRC32 blE;

    /* JADX INFO: renamed from: id */
    public final String f59703id;
    public final int len;
    public byte[] data = null;
    private long blC = 0;
    public byte[] blD = new byte[4];

    public C15485d(int i, String str, boolean z) {
        this.len = i;
        this.f59703id = str;
        this.blB = C15483b.m70523hp(str);
        for (int i2 = 0; i2 < 4; i2++) {
            byte b = this.blB[i2];
            if (b < 65 || b > 122 || (b > 90 && b < 97)) {
                new PngjException("Bad id chunk: must be ascii letters " + str);
            }
        }
        if (z) {
            m70531Tn();
        }
    }

    /* JADX INFO: renamed from: Tn */
    private void m70531Tn() {
        byte[] bArr = this.data;
        if (bArr == null || bArr.length < this.len) {
            this.data = new byte[this.len];
        }
    }

    /* JADX INFO: renamed from: ck */
    public final void m70535ck(boolean z) {
        int value = (int) this.blE.getValue();
        int iM70592g = C15515n.m70592g(this.blD, 0);
        if (value != iM70592g) {
            String str = String.format("Bad CRC in chunk: %s (offset:%d). Expected:%x Got:%x", this.f59703id, Long.valueOf(this.blC), Integer.valueOf(iM70592g), Integer.valueOf(value));
            if (z) {
                new PngjException(str);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m70536e(byte[] bArr, int i, int i2) {
        if (this.blE == null) {
            this.blE = new CRC32();
        }
        this.blE.update(bArr, i, i2);
    }

    /* JADX INFO: renamed from: To */
    public final ByteArrayInputStream m70532To() {
        return new ByteArrayInputStream(this.data);
    }

    /* JADX INFO: renamed from: Tp */
    public final long m70533Tp() {
        return this.blC;
    }

    /* JADX INFO: renamed from: aZ */
    public final void m70534aZ(long j) {
        this.blC = j;
    }

    public final String toString() {
        return "chunkid=" + C15483b.m70528m(this.blB) + " len=" + this.len;
    }

    public final int hashCode() {
        String str = this.f59703id;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.blC;
        return ((iHashCode + 31) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C15485d.class != obj.getClass()) {
            return false;
        }
        C15485d c15485d = (C15485d) obj;
        String str = this.f59703id;
        if (str == null) {
            if (c15485d.f59703id != null) {
                return false;
            }
        } else if (!str.equals(c15485d.f59703id)) {
            return false;
        }
        return this.blC == c15485d.blC;
    }
}
