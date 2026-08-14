package com.ubixnow.ooooo;

import java.io.IOException;

/* JADX INFO: compiled from: MubixPresetConfigRequest.java */
/* JADX INFO: loaded from: classes8.dex */
public final class o0OOO0 extends oO0o0o {
    private static volatile o0OOO0[] OooO0O0;
    public long OooO0OO;
    public String OooO0Oo;
    public long OooO0o0;

    public o0OOO0() {
        OooO0o0();
    }

    public static o0OOO0 OooO0OO(oO00000 oo00000) throws IOException {
        return new o0OOO0().OooO00o(oo00000);
    }

    public static o0OOO0[] OooO0o() {
        if (OooO0O0 == null) {
            synchronized (oO000O0.OooOo0) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new o0OOO0[0];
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
        long j = this.OooO0OO;
        if (j != 0) {
            iOooO0O0 += oO00000o.OooO0O0(1, j);
        }
        if (!this.OooO0Oo.equals("")) {
            iOooO0O0 += oO00000o.OooO00o(2, this.OooO0Oo);
        }
        long j2 = this.OooO0o0;
        return j2 != 0 ? iOooO0O0 + oO00000o.OooO0O0(3, j2) : iOooO0O0;
    }

    public o0OOO0 OooO0o0() {
        this.OooO0OO = 0L;
        this.OooO0Oo = "";
        this.OooO0o0 = 0L;
        this.OooO00o = -1;
        return this;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    public void OooO00o(oO00000o oo00000o) throws IOException {
        long j = this.OooO0OO;
        if (j != 0) {
            oo00000o.OooO0oO(1, j);
        }
        if (!this.OooO0Oo.equals("")) {
            oo00000o.OooO0O0(2, this.OooO0Oo);
        }
        long j2 = this.OooO0o0;
        if (j2 != 0) {
            oo00000o.OooO0oO(3, j2);
        }
        super.OooO00o(oo00000o);
    }

    public static o0OOO0 OooO00o(byte[] bArr) throws oO000O0O {
        return (o0OOO0) oO0o0o.OooO00o(new o0OOO0(), bArr);
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public o0OOO0 OooO00o(oO00000 oo00000) throws IOException {
        while (true) {
            int iOooOo0o = oo00000.OooOo0o();
            if (iOooOo0o == 0) {
                return this;
            }
            if (iOooOo0o == 8) {
                this.OooO0OO = oo00000.OooOO0o();
            } else if (iOooOo0o == 18) {
                this.OooO0Oo = oo00000.OooOo0O();
            } else if (iOooOo0o != 24) {
                if (!oO000OOo.OooO0O0(oo00000, iOooOo0o)) {
                    return this;
                }
            } else {
                this.OooO0o0 = oo00000.OooOO0o();
            }
        }
    }
}
