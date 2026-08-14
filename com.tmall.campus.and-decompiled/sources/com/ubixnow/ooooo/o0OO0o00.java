package com.ubixnow.ooooo;

import java.io.IOException;

/* JADX INFO: compiled from: MUBiXBidResponse.java */
/* JADX INFO: loaded from: classes8.dex */
public final class o0OO0o00 extends oO0o0o {
    private static volatile o0OO0o00[] OooO0O0;
    public String OooO;
    public String OooO0OO;
    public o0OO0O0[] OooO0Oo;
    public long OooO0o;
    public long OooO0o0;
    public String OooO0oO;
    public int OooO0oo;
    public String OooOO0;

    public o0OO0o00() {
        OooO0o0();
    }

    public static o0OO0o00 OooO0OO(oO00000 oo00000) throws IOException {
        return new o0OO0o00().OooO00o(oo00000);
    }

    public static o0OO0o00[] OooO0o() {
        if (OooO0O0 == null) {
            synchronized (oO000O0.OooOo0) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new o0OO0o00[0];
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
        o0OO0O0[] o0oo0o0Arr = this.OooO0Oo;
        if (o0oo0o0Arr != null && o0oo0o0Arr.length > 0) {
            int i = 0;
            while (true) {
                o0OO0O0[] o0oo0o0Arr2 = this.OooO0Oo;
                if (i >= o0oo0o0Arr2.length) {
                    break;
                }
                o0OO0O0 o0oo0o0 = o0oo0o0Arr2[i];
                if (o0oo0o0 != null) {
                    iOooO0O0 += oO00000o.OooO0O0(2, o0oo0o0);
                }
                i++;
            }
        }
        long j = this.OooO0o0;
        if (j != 0) {
            iOooO0O0 += oO00000o.OooO0O0(3, j);
        }
        long j2 = this.OooO0o;
        if (j2 != 0) {
            iOooO0O0 += oO00000o.OooO0O0(4, j2);
        }
        if (!this.OooO0oO.equals("")) {
            iOooO0O0 += oO00000o.OooO00o(6, this.OooO0oO);
        }
        int i2 = this.OooO0oo;
        if (i2 != 0) {
            iOooO0O0 += oO00000o.OooO0OO(7, i2);
        }
        if (!this.OooO.equals("")) {
            iOooO0O0 += oO00000o.OooO00o(8, this.OooO);
        }
        return !this.OooOO0.equals("") ? iOooO0O0 + oO00000o.OooO00o(9, this.OooOO0) : iOooO0O0;
    }

    public o0OO0o00 OooO0o0() {
        this.OooO0OO = "";
        this.OooO0Oo = o0OO0O0.OooO0o();
        this.OooO0o0 = 0L;
        this.OooO0o = 0L;
        this.OooO0oO = "";
        this.OooO0oo = 0;
        this.OooO = "";
        this.OooOO0 = "";
        this.OooO00o = -1;
        return this;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    public void OooO00o(oO00000o oo00000o) throws IOException {
        if (!this.OooO0OO.equals("")) {
            oo00000o.OooO0O0(1, this.OooO0OO);
        }
        o0OO0O0[] o0oo0o0Arr = this.OooO0Oo;
        if (o0oo0o0Arr != null && o0oo0o0Arr.length > 0) {
            int i = 0;
            while (true) {
                o0OO0O0[] o0oo0o0Arr2 = this.OooO0Oo;
                if (i >= o0oo0o0Arr2.length) {
                    break;
                }
                o0OO0O0 o0oo0o0 = o0oo0o0Arr2[i];
                if (o0oo0o0 != null) {
                    oo00000o.OooO0Oo(2, o0oo0o0);
                }
                i++;
            }
        }
        long j = this.OooO0o0;
        if (j != 0) {
            oo00000o.OooO0oO(3, j);
        }
        long j2 = this.OooO0o;
        if (j2 != 0) {
            oo00000o.OooO0oO(4, j2);
        }
        if (!this.OooO0oO.equals("")) {
            oo00000o.OooO0O0(6, this.OooO0oO);
        }
        int i2 = this.OooO0oo;
        if (i2 != 0) {
            oo00000o.OooO(7, i2);
        }
        if (!this.OooO.equals("")) {
            oo00000o.OooO0O0(8, this.OooO);
        }
        if (!this.OooOO0.equals("")) {
            oo00000o.OooO0O0(9, this.OooOO0);
        }
        super.OooO00o(oo00000o);
    }

    public static o0OO0o00 OooO00o(byte[] bArr) throws oO000O0O {
        return (o0OO0o00) oO0o0o.OooO00o(new o0OO0o00(), bArr);
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public o0OO0o00 OooO00o(oO00000 oo00000) throws IOException {
        while (true) {
            int iOooOo0o = oo00000.OooOo0o();
            if (iOooOo0o == 0) {
                return this;
            }
            if (iOooOo0o == 10) {
                this.OooO0OO = oo00000.OooOo0O();
            } else if (iOooOo0o == 18) {
                int iOooO00o = oO000OOo.OooO00o(oo00000, 18);
                o0OO0O0[] o0oo0o0Arr = this.OooO0Oo;
                int length = o0oo0o0Arr == null ? 0 : o0oo0o0Arr.length;
                int i = iOooO00o + length;
                o0OO0O0[] o0oo0o0Arr2 = new o0OO0O0[i];
                if (length != 0) {
                    System.arraycopy(o0oo0o0Arr, 0, o0oo0o0Arr2, 0, length);
                }
                while (length < i - 1) {
                    o0OO0O0 o0oo0o0 = new o0OO0O0();
                    o0oo0o0Arr2[length] = o0oo0o0;
                    oo00000.OooO00o(o0oo0o0);
                    oo00000.OooOo0o();
                    length++;
                }
                o0OO0O0 o0oo0o02 = new o0OO0O0();
                o0oo0o0Arr2[length] = o0oo0o02;
                oo00000.OooO00o(o0oo0o02);
                this.OooO0Oo = o0oo0o0Arr2;
            } else if (iOooOo0o == 24) {
                this.OooO0o0 = oo00000.OooOO0o();
            } else if (iOooOo0o == 32) {
                this.OooO0o = oo00000.OooOO0o();
            } else if (iOooOo0o == 50) {
                this.OooO0oO = oo00000.OooOo0O();
            } else if (iOooOo0o == 56) {
                this.OooO0oo = oo00000.OooOO0O();
            } else if (iOooOo0o == 66) {
                this.OooO = oo00000.OooOo0O();
            } else if (iOooOo0o != 74) {
                if (!oO000OOo.OooO0O0(oo00000, iOooOo0o)) {
                    return this;
                }
            } else {
                this.OooOO0 = oo00000.OooOo0O();
            }
        }
    }
}
