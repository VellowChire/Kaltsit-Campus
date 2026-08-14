package com.ubixnow.ooooo;

import com.ubixnow.ooooo.oO0Ooooo;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: UBixMaterialWlistResponse.java */
/* JADX INFO: loaded from: classes8.dex */
public final class o0oo0000 extends oO0o0o {
    private static volatile o0oo0000[] OooO0O0;
    public int OooO0OO;
    public Map<String, Integer> OooO0Oo;

    public o0oo0000() {
        OooO0o0();
    }

    public static o0oo0000 OooO0OO(oO00000 oo00000) throws IOException {
        return new o0oo0000().OooO00o(oo00000);
    }

    public static o0oo0000[] OooO0o() {
        if (OooO0O0 == null) {
            synchronized (oO000O0.OooOo0) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new o0oo0000[0];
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
        if (i != 0) {
            iOooO0O0 += oO00000o.OooO0OO(1, i);
        }
        Map<String, Integer> map = this.OooO0Oo;
        return map != null ? iOooO0O0 + oO000O0.OooO00o(map, 2, 9, 5) : iOooO0O0;
    }

    public o0oo0000 OooO0o0() {
        this.OooO0OO = 0;
        this.OooO0Oo = null;
        this.OooO00o = -1;
        return this;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    public void OooO00o(oO00000o oo00000o) throws IOException {
        int i = this.OooO0OO;
        if (i != 0) {
            oo00000o.OooO(1, i);
        }
        Map<String, Integer> map = this.OooO0Oo;
        if (map != null) {
            oO000O0.OooO00o(oo00000o, map, 2, 9, 5);
        }
        super.OooO00o(oo00000o);
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public o0oo0000 OooO00o(oO00000 oo00000) throws IOException {
        oO0Ooooo.OooO0OO oooO0OOOooO00o = oO0Ooooo.OooO00o();
        while (true) {
            int iOooOo0o = oo00000.OooOo0o();
            if (iOooOo0o == 0) {
                return this;
            }
            if (iOooOo0o == 8) {
                this.OooO0OO = oo00000.OooOO0O();
            } else if (iOooOo0o != 18) {
                if (!oO000OOo.OooO0O0(oo00000, iOooOo0o)) {
                    return this;
                }
            } else {
                this.OooO0Oo = oO000O0.OooO00o(oo00000, this.OooO0Oo, oooO0OOOooO00o, 9, 5, null, 10, 16);
            }
        }
    }

    public static o0oo0000 OooO00o(byte[] bArr) throws oO000O0O {
        return (o0oo0000) oO0o0o.OooO00o(new o0oo0000(), bArr);
    }
}
