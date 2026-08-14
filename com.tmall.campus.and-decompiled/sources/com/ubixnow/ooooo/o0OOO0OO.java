package com.ubixnow.ooooo;

import java.io.IOException;

/* JADX INFO: compiled from: MubixPresetConfigResponse.java */
/* JADX INFO: loaded from: classes8.dex */
public final class o0OOO0OO extends oO0o0o {
    private static volatile o0OOO0OO[] OooO0O0;
    public o0OO[] OooO0OO;

    public o0OOO0OO() {
        OooO0o0();
    }

    public static o0OOO0OO OooO0OO(oO00000 oo00000) throws IOException {
        return new o0OOO0OO().OooO00o(oo00000);
    }

    public static o0OOO0OO[] OooO0o() {
        if (OooO0O0 == null) {
            synchronized (oO000O0.OooOo0) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new o0OOO0OO[0];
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
        o0OO[] o0ooArr = this.OooO0OO;
        if (o0ooArr != null && o0ooArr.length > 0) {
            int i = 0;
            while (true) {
                o0OO[] o0ooArr2 = this.OooO0OO;
                if (i >= o0ooArr2.length) {
                    break;
                }
                o0OO o0oo = o0ooArr2[i];
                if (o0oo != null) {
                    iOooO0O0 += oO00000o.OooO0O0(1, o0oo);
                }
                i++;
            }
        }
        return iOooO0O0;
    }

    public o0OOO0OO OooO0o0() {
        this.OooO0OO = o0OO.OooO0o();
        this.OooO00o = -1;
        return this;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    public void OooO00o(oO00000o oo00000o) throws IOException {
        o0OO[] o0ooArr = this.OooO0OO;
        if (o0ooArr != null && o0ooArr.length > 0) {
            int i = 0;
            while (true) {
                o0OO[] o0ooArr2 = this.OooO0OO;
                if (i >= o0ooArr2.length) {
                    break;
                }
                o0OO o0oo = o0ooArr2[i];
                if (o0oo != null) {
                    oo00000o.OooO0Oo(1, o0oo);
                }
                i++;
            }
        }
        super.OooO00o(oo00000o);
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public o0OOO0OO OooO00o(oO00000 oo00000) throws IOException {
        while (true) {
            int iOooOo0o = oo00000.OooOo0o();
            if (iOooOo0o == 0) {
                return this;
            }
            if (iOooOo0o != 10) {
                if (!oO000OOo.OooO0O0(oo00000, iOooOo0o)) {
                    return this;
                }
            } else {
                int iOooO00o = oO000OOo.OooO00o(oo00000, 10);
                o0OO[] o0ooArr = this.OooO0OO;
                int length = o0ooArr == null ? 0 : o0ooArr.length;
                int i = iOooO00o + length;
                o0OO[] o0ooArr2 = new o0OO[i];
                if (length != 0) {
                    System.arraycopy(o0ooArr, 0, o0ooArr2, 0, length);
                }
                while (length < i - 1) {
                    o0OO o0oo = new o0OO();
                    o0ooArr2[length] = o0oo;
                    oo00000.OooO00o(o0oo);
                    oo00000.OooOo0o();
                    length++;
                }
                o0OO o0oo2 = new o0OO();
                o0ooArr2[length] = o0oo2;
                oo00000.OooO00o(o0oo2);
                this.OooO0OO = o0ooArr2;
            }
        }
    }

    public static o0OOO0OO OooO00o(byte[] bArr) throws oO000O0O {
        return (o0OOO0OO) oO0o0o.OooO00o(new o0OOO0OO(), bArr);
    }
}
