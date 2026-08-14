package com.kwad.sdk.pngencrypt;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C15512k {
    public final int bkO;
    public final int bkP;
    public final boolean bkQ;
    public final boolean bkR;
    public final boolean bkS;
    public final boolean bkT;
    public final int bkU;
    public final int bkV;
    public final int bkW;
    public final int bkX;
    public final int bkY;
    public final int bkv;
    public final int bkw;
    private long bkZ = -1;
    private long bla = -1;

    public C15512k(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        this.bkw = i;
        this.bkv = i2;
        this.bkQ = z;
        this.bkS = z3;
        this.bkR = z2;
        if (z2 && z3) {
            throw new PngjException("palette and greyscale are mutually exclusive");
        }
        int i4 = (z2 || z3) ? z ? 2 : 1 : z ? 4 : 3;
        this.bkP = i4;
        this.bkO = i3;
        boolean z4 = i3 < 8;
        this.bkT = z4;
        int i5 = i4 * i3;
        this.bkU = i5;
        this.bkV = (i5 + 7) / 8;
        int i6 = ((i5 * i) + 7) / 8;
        this.bkW = i6;
        int i7 = i4 * i;
        this.bkX = i7;
        this.bkY = z4 ? i6 : i7;
        if (i3 == 1 || i3 == 2 || i3 == 4) {
            if (!z3 && !z2) {
                throw new PngjException("only indexed or grayscale can have bitdepth=" + i3);
            }
        } else if (i3 != 8) {
            if (i3 != 16) {
                throw new PngjException("invalid bitdepth=" + i3);
            }
            if (z3) {
                throw new PngjException("indexed can't have bitdepth=" + i3);
            }
        }
        if (i <= 0 || i > 16777216) {
            throw new PngjException("invalid cols=" + i + " ???");
        }
        if (i2 > 0 && i2 <= 16777216) {
            if (i7 <= 0) {
                throw new PngjException("invalid image parameters (overflow?)");
            }
        } else {
            throw new PngjException("invalid rows=" + i2 + " ???");
        }
    }

    public final String toString() {
        return "ImageInfo [cols=" + this.bkw + ", rows=" + this.bkv + ", bitDepth=" + this.bkO + ", channels=" + this.bkP + ", alpha=" + this.bkQ + ", greyscale=" + this.bkR + ", indexed=" + this.bkS + "]";
    }

    public final int hashCode() {
        return (((((((((((this.bkQ ? 1231 : 1237) + 31) * 31) + this.bkO) * 31) + this.bkw) * 31) + (this.bkR ? 1231 : 1237)) * 31) + (this.bkS ? 1231 : 1237)) * 31) + this.bkv;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C15512k.class != obj.getClass()) {
            return false;
        }
        C15512k c15512k = (C15512k) obj;
        return this.bkQ == c15512k.bkQ && this.bkO == c15512k.bkO && this.bkw == c15512k.bkw && this.bkR == c15512k.bkR && this.bkS == c15512k.bkS && this.bkv == c15512k.bkv;
    }
}
