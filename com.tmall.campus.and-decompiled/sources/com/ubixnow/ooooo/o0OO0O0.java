package com.ubixnow.ooooo;

import java.io.IOException;

/* JADX INFO: compiled from: MUBiXAdsAd.java */
/* JADX INFO: loaded from: classes8.dex */
public final class o0OO0O0 extends oO0o0o {
    private static volatile o0OO0O0[] OooO0O0;
    public boolean OooO;
    public String OooO0OO;
    public int OooO0Oo;
    public String OooO0o;
    public long OooO0o0;
    public int OooO0oO;
    public long OooO0oo;
    public String OooOO0;
    public long OooOO0O;

    public o0OO0O0() {
        OooO0o0();
    }

    public static o0OO0O0 OooO0OO(oO00000 oo00000) throws IOException {
        return new o0OO0O0().OooO00o(oo00000);
    }

    public static o0OO0O0[] OooO0o() {
        if (OooO0O0 == null) {
            synchronized (oO000O0.OooOo0) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new o0OO0O0[0];
                    }
                } finally {
                }
            }
        }
        return OooO0O0;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    public int OooO0O0() {
        int iOooO0O0 = super.OooO0O0();
        if (!this.OooO0OO.equals("")) {
            iOooO0O0 += oO00000o.OooO00o(1, this.OooO0OO);
        }
        int i = this.OooO0Oo;
        if (i != 0) {
            iOooO0O0 += oO00000o.OooO0OO(2, i);
        }
        long j = this.OooO0o0;
        if (j != 0) {
            iOooO0O0 += oO00000o.OooO0o0(3, j);
        }
        if (!this.OooO0o.equals("")) {
            iOooO0O0 += oO00000o.OooO00o(4, this.OooO0o);
        }
        int i2 = this.OooO0oO;
        if (i2 != 0) {
            iOooO0O0 += oO00000o.OooO0OO(5, i2);
        }
        long j2 = this.OooO0oo;
        if (j2 != 0) {
            iOooO0O0 += oO00000o.OooO0O0(6, j2);
        }
        boolean z = this.OooO;
        if (z) {
            iOooO0O0 += oO00000o.OooO00o(7, z);
        }
        if (!this.OooOO0.equals("")) {
            iOooO0O0 += oO00000o.OooO00o(8, this.OooOO0);
        }
        long j3 = this.OooOO0O;
        return j3 != 0 ? iOooO0O0 + oO00000o.OooO0o0(9, j3) : iOooO0O0;
    }

    public o0OO0O0 OooO0o0() {
        this.OooO0OO = "";
        this.OooO0Oo = 0;
        this.OooO0o0 = 0L;
        this.OooO0o = "";
        this.OooO0oO = 0;
        this.OooO0oo = 0L;
        this.OooO = false;
        this.OooOO0 = "";
        this.OooOO0O = 0L;
        this.OooO00o = -1;
        return this;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    public void OooO00o(oO00000o oo00000o) throws IOException {
        if (!this.OooO0OO.equals("")) {
            oo00000o.OooO0O0(1, this.OooO0OO);
        }
        int i = this.OooO0Oo;
        if (i != 0) {
            oo00000o.OooO(2, i);
        }
        long j = this.OooO0o0;
        if (j != 0) {
            oo00000o.OooOO0(3, j);
        }
        if (!this.OooO0o.equals("")) {
            oo00000o.OooO0O0(4, this.OooO0o);
        }
        int i2 = this.OooO0oO;
        if (i2 != 0) {
            oo00000o.OooO(5, i2);
        }
        long j2 = this.OooO0oo;
        if (j2 != 0) {
            oo00000o.OooO0oO(6, j2);
        }
        boolean z = this.OooO;
        if (z) {
            oo00000o.OooO0O0(7, z);
        }
        if (!this.OooOO0.equals("")) {
            oo00000o.OooO0O0(8, this.OooOO0);
        }
        long j3 = this.OooOO0O;
        if (j3 != 0) {
            oo00000o.OooOO0(9, j3);
        }
        super.OooO00o(oo00000o);
    }

    public static o0OO0O0 OooO00o(byte[] bArr) throws oO000O0O {
        return (o0OO0O0) oO0o0o.OooO00o(new o0OO0O0(), bArr);
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public o0OO0O0 OooO00o(oO00000 oo00000) throws IOException {
        while (true) {
            int iOooOo0o = oo00000.OooOo0o();
            if (iOooOo0o == 0) {
                return this;
            }
            if (iOooOo0o == 10) {
                this.OooO0OO = oo00000.OooOo0O();
            } else if (iOooOo0o == 16) {
                this.OooO0Oo = oo00000.OooOO0O();
            } else if (iOooOo0o == 24) {
                this.OooO0o0 = oo00000.OooOoO0();
            } else if (iOooOo0o == 34) {
                this.OooO0o = oo00000.OooOo0O();
            } else if (iOooOo0o == 40) {
                this.OooO0oO = oo00000.OooOO0O();
            } else if (iOooOo0o == 48) {
                this.OooO0oo = oo00000.OooOO0o();
            } else if (iOooOo0o == 56) {
                this.OooO = oo00000.OooO0Oo();
            } else if (iOooOo0o == 66) {
                this.OooOO0 = oo00000.OooOo0O();
            } else if (iOooOo0o != 72) {
                if (!oO000OOo.OooO0O0(oo00000, iOooOo0o)) {
                    return this;
                }
            } else {
                this.OooOO0O = oo00000.OooOoO0();
            }
        }
    }
}
