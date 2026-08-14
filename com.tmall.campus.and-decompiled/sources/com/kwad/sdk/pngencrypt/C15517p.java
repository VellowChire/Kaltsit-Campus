package com.kwad.sdk.pngencrypt;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.p */
/* JADX INFO: loaded from: classes5.dex */
final class C15517p {
    public final C15506e bjO;
    int bkA;
    public final C15512k bkK;
    int bku;
    int bkx;
    int bky;
    int bkz;
    public final boolean blm;
    int bln;
    int blo;
    int blp;
    int blq;
    int blr;
    int bls;
    int blt;
    byte[] buf;

    public C15517p(C15512k c15512k, C15506e c15506e) {
        this.bkK = c15512k;
        this.bjO = c15506e;
        this.blm = c15506e != null;
    }

    public final void update(int i) {
        this.bln = i;
        if (this.blm) {
            this.bku = this.bjO.m70571SX();
            C15506e c15506e = this.bjO;
            this.bky = c15506e.bky;
            this.bkx = c15506e.bkx;
            this.bkA = c15506e.bkA;
            this.bkz = c15506e.bkz;
            this.blo = c15506e.m70570SW();
            this.blp = this.bjO.m70569SV();
            this.blq = this.bjO.m70572SY();
            int iM70573SZ = this.bjO.m70573SZ();
            this.blr = iM70573SZ;
            this.bls = ((this.bkK.bkU * iM70573SZ) + 7) / 8;
            return;
        }
        this.bku = 1;
        this.bkx = 1;
        this.bky = 1;
        this.bkz = 0;
        this.bkA = 0;
        this.blp = i;
        this.blo = i;
        C15512k c15512k = this.bkK;
        this.blq = c15512k.bkv;
        this.blr = c15512k.bkw;
        this.bls = c15512k.bkW;
    }

    /* JADX INFO: renamed from: h */
    public final void m70603h(byte[] bArr, int i) {
        this.buf = bArr;
        this.blt = i;
    }
}
