package com.kwad.sdk.pngencrypt;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15506e {
    int bkA;
    int bkB;
    int bkC;
    final C15512k bkt;
    private int bkv;
    private int bkw;
    int bkx;
    int bky;
    int bkz;
    private int bku = 0;
    private int bkD = -1;
    private int bkE = -1;
    private int bkF = 0;
    private boolean bkH = false;
    int bkG = 0;

    public C15506e(C15512k c15512k) {
        this.bkt = c15512k;
        m70566fm(1);
        m70565fl(0);
    }

    /* JADX INFO: renamed from: fl */
    private void m70565fl(int i) {
        this.bkD = i;
        int i2 = (i * this.bkx) + this.bkz;
        this.bkE = i2;
        if (i2 < 0 || i2 >= this.bkt.bkv) {
            throw new PngjException("bad row - this should not happen");
        }
    }

    /* JADX INFO: renamed from: SU */
    public final boolean m70568SU() {
        int i;
        while (true) {
            this.bkF++;
            int i2 = this.bkv;
            if (i2 == 0 || (i = this.bkD) >= i2 - 1) {
                int i3 = this.bku;
                if (i3 == 7) {
                    this.bkH = true;
                    return false;
                }
                m70566fm(i3 + 1);
                if (this.bkv == 0) {
                    this.bkF--;
                } else {
                    m70565fl(0);
                    break;
                }
            } else {
                m70565fl(i + 1);
                break;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: fm */
    private void m70566fm(int i) {
        if (this.bku == i) {
            return;
        }
        this.bku = i;
        byte[] bArrM70567fn = m70567fn(i);
        byte b = bArrM70567fn[0];
        this.bky = b;
        byte b2 = bArrM70567fn[1];
        this.bkx = b2;
        byte b3 = bArrM70567fn[2];
        this.bkA = b3;
        byte b4 = bArrM70567fn[3];
        this.bkz = b4;
        C15512k c15512k = this.bkt;
        int i2 = c15512k.bkv;
        this.bkv = i2 > b4 ? (((i2 + b2) - 1) - b4) / b2 : 0;
        int i3 = c15512k.bkw;
        int i4 = i3 > b3 ? (((i3 + b) - 1) - b3) / b : 0;
        this.bkw = i4;
        if (i4 == 0) {
            this.bkv = 0;
        }
        int i5 = c15512k.bkP;
        this.bkC = b * i5;
        this.bkB = b3 * i5;
    }

    /* JADX INFO: renamed from: fn */
    private static byte[] m70567fn(int i) {
        switch (i) {
            case 1:
                return new byte[]{8, 8, 0, 0};
            case 2:
                return new byte[]{8, 8, 4, 0};
            case 3:
                return new byte[]{4, 8, 0, 4};
            case 4:
                return new byte[]{4, 4, 2, 0};
            case 5:
                return new byte[]{2, 4, 0, 2};
            case 6:
                return new byte[]{2, 2, 1, 0};
            case 7:
                return new byte[]{1, 2, 0, 1};
            default:
                throw new PngjException("bad interlace pass" + i);
        }
    }

    /* JADX INFO: renamed from: SV */
    public final int m70569SV() {
        return this.bkD;
    }

    /* JADX INFO: renamed from: SW */
    public final int m70570SW() {
        return this.bkE;
    }

    /* JADX INFO: renamed from: SX */
    public final int m70571SX() {
        return this.bku;
    }

    /* JADX INFO: renamed from: SY */
    public final int m70572SY() {
        return this.bkv;
    }

    /* JADX INFO: renamed from: SZ */
    public final int m70573SZ() {
        return this.bkw;
    }

    /* JADX INFO: renamed from: Ta */
    private int m70564Ta() {
        return m70573SZ();
    }

    /* JADX INFO: renamed from: Tb */
    public final int m70574Tb() {
        return ((this.bkt.bkU * m70564Ta()) + 7) / 8;
    }
}
