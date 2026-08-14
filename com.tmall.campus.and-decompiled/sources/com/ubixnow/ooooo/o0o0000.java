package com.ubixnow.ooooo;

import java.io.IOException;

/* JADX INFO: compiled from: UBixMaterialRealtimeResponse.java */
/* JADX INFO: loaded from: classes8.dex */
public final class o0o0000 extends oO0o0o {
    private static volatile o0o0000[] OooO0O0;
    public int OooO0OO;

    public o0o0000() {
        OooO0o0();
    }

    public static o0o0000 OooO0OO(oO00000 oo00000) throws IOException {
        return new o0o0000().OooO00o(oo00000);
    }

    public static o0o0000[] OooO0o() {
        if (OooO0O0 == null) {
            synchronized (oO000O0.OooOo0) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new o0o0000[0];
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
        int i = this.OooO0OO;
        return i != 0 ? iOooO0O0 + oO00000o.OooO0OO(1, i) : iOooO0O0;
    }

    public o0o0000 OooO0o0() {
        this.OooO0OO = 0;
        this.OooO00o = -1;
        return this;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    public void OooO00o(oO00000o oo00000o) throws IOException {
        int i = this.OooO0OO;
        if (i != 0) {
            oo00000o.OooO(1, i);
        }
        super.OooO00o(oo00000o);
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public o0o0000 OooO00o(oO00000 oo00000) throws IOException {
        while (true) {
            int iOooOo0o = oo00000.OooOo0o();
            if (iOooOo0o == 0) {
                return this;
            }
            if (iOooOo0o != 8) {
                if (!oO000OOo.OooO0O0(oo00000, iOooOo0o)) {
                    return this;
                }
            } else {
                this.OooO0OO = oo00000.OooOO0O();
            }
        }
    }

    public static o0o0000 OooO00o(byte[] bArr) throws oO000O0O {
        return (o0o0000) oO0o0o.OooO00o(new o0o0000(), bArr);
    }
}
