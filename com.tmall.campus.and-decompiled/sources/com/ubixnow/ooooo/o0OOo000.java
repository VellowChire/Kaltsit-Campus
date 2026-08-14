package com.ubixnow.ooooo;

import java.io.IOException;

/* JADX INFO: compiled from: UBixMaterialRealtimeRequest.java */
/* JADX INFO: loaded from: classes8.dex */
public final class o0OOo000 extends oO0o0o {
    private static volatile o0OOo000[] OooO0O0;
    public String OooO;
    public String OooO0OO;
    public String OooO0Oo;
    public String OooO0o;
    public int OooO0o0;
    public String OooO0oO;
    public String OooO0oo;

    public o0OOo000() {
        OooO0o0();
    }

    public static o0OOo000 OooO0OO(oO00000 oo00000) throws IOException {
        return new o0OOo000().OooO00o(oo00000);
    }

    public static o0OOo000[] OooO0o() {
        if (OooO0O0 == null) {
            synchronized (oO000O0.OooOo0) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new o0OOo000[0];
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
        if (!this.OooO0Oo.equals("")) {
            iOooO0O0 += oO00000o.OooO00o(2, this.OooO0Oo);
        }
        int i = this.OooO0o0;
        if (i != 0) {
            iOooO0O0 += oO00000o.OooO0OO(3, i);
        }
        if (!this.OooO0o.equals("")) {
            iOooO0O0 += oO00000o.OooO00o(4, this.OooO0o);
        }
        if (!this.OooO0oO.equals("")) {
            iOooO0O0 += oO00000o.OooO00o(5, this.OooO0oO);
        }
        if (!this.OooO0oo.equals("")) {
            iOooO0O0 += oO00000o.OooO00o(6, this.OooO0oo);
        }
        return !this.OooO.equals("") ? iOooO0O0 + oO00000o.OooO00o(7, this.OooO) : iOooO0O0;
    }

    public o0OOo000 OooO0o0() {
        this.OooO0OO = "";
        this.OooO0Oo = "";
        this.OooO0o0 = 0;
        this.OooO0o = "";
        this.OooO0oO = "";
        this.OooO0oo = "";
        this.OooO = "";
        this.OooO00o = -1;
        return this;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    public void OooO00o(oO00000o oo00000o) throws IOException {
        if (!this.OooO0OO.equals("")) {
            oo00000o.OooO0O0(1, this.OooO0OO);
        }
        if (!this.OooO0Oo.equals("")) {
            oo00000o.OooO0O0(2, this.OooO0Oo);
        }
        int i = this.OooO0o0;
        if (i != 0) {
            oo00000o.OooO(3, i);
        }
        if (!this.OooO0o.equals("")) {
            oo00000o.OooO0O0(4, this.OooO0o);
        }
        if (!this.OooO0oO.equals("")) {
            oo00000o.OooO0O0(5, this.OooO0oO);
        }
        if (!this.OooO0oo.equals("")) {
            oo00000o.OooO0O0(6, this.OooO0oo);
        }
        if (!this.OooO.equals("")) {
            oo00000o.OooO0O0(7, this.OooO);
        }
        super.OooO00o(oo00000o);
    }

    public static o0OOo000 OooO00o(byte[] bArr) throws oO000O0O {
        return (o0OOo000) oO0o0o.OooO00o(new o0OOo000(), bArr);
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public o0OOo000 OooO00o(oO00000 oo00000) throws IOException {
        while (true) {
            int iOooOo0o = oo00000.OooOo0o();
            if (iOooOo0o == 0) {
                return this;
            }
            if (iOooOo0o == 10) {
                this.OooO0OO = oo00000.OooOo0O();
            } else if (iOooOo0o == 18) {
                this.OooO0Oo = oo00000.OooOo0O();
            } else if (iOooOo0o == 24) {
                this.OooO0o0 = oo00000.OooOO0O();
            } else if (iOooOo0o == 34) {
                this.OooO0o = oo00000.OooOo0O();
            } else if (iOooOo0o == 42) {
                this.OooO0oO = oo00000.OooOo0O();
            } else if (iOooOo0o == 50) {
                this.OooO0oo = oo00000.OooOo0O();
            } else if (iOooOo0o != 58) {
                if (!oO000OOo.OooO0O0(oo00000, iOooOo0o)) {
                    return this;
                }
            } else {
                this.OooO = oo00000.OooOo0O();
            }
        }
    }
}
