package com.ubixnow.ooooo;

import java.io.IOException;

/* JADX INFO: compiled from: UBixMaterialHlistRequest.java */
/* JADX INFO: loaded from: classes8.dex */
public final class o0OOOO0o extends oO0o0o {
    private static volatile o0OOOO0o[] OooO0O0;
    public String OooO0OO;
    public String OooO0Oo;

    public o0OOOO0o() {
        OooO0o0();
    }

    public static o0OOOO0o OooO0OO(oO00000 oo00000) throws IOException {
        return new o0OOOO0o().OooO00o(oo00000);
    }

    public static o0OOOO0o[] OooO0o() {
        if (OooO0O0 == null) {
            synchronized (oO000O0.OooOo0) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new o0OOOO0o[0];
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
        return !this.OooO0Oo.equals("") ? iOooO0O0 + oO00000o.OooO00o(2, this.OooO0Oo) : iOooO0O0;
    }

    public o0OOOO0o OooO0o0() {
        this.OooO0OO = "";
        this.OooO0Oo = "";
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
        super.OooO00o(oo00000o);
    }

    public static o0OOOO0o OooO00o(byte[] bArr) throws oO000O0O {
        return (o0OOOO0o) oO0o0o.OooO00o(new o0OOOO0o(), bArr);
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public o0OOOO0o OooO00o(oO00000 oo00000) throws IOException {
        while (true) {
            int iOooOo0o = oo00000.OooOo0o();
            if (iOooOo0o == 0) {
                return this;
            }
            if (iOooOo0o == 10) {
                this.OooO0OO = oo00000.OooOo0O();
            } else if (iOooOo0o != 18) {
                if (!oO000OOo.OooO0O0(oo00000, iOooOo0o)) {
                    return this;
                }
            } else {
                this.OooO0Oo = oo00000.OooOo0O();
            }
        }
    }
}
