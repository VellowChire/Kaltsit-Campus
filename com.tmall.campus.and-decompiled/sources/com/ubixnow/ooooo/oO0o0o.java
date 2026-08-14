package com.ubixnow.ooooo;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MessageNano.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class oO0o0o {
    public volatile int OooO00o = -1;

    public static final byte[] OooO00o(oO0o0o oo0o0o) {
        int iOooO0Oo = oo0o0o.OooO0Oo();
        byte[] bArr = new byte[iOooO0Oo];
        OooO0O0(oo0o0o, bArr, 0, iOooO0Oo);
        return bArr;
    }

    public static final void OooO0O0(oO0o0o oo0o0o, byte[] bArr, int i, int i2) {
        try {
            oO00000o oo00000oOooO00o = oO00000o.OooO00o(bArr, i, i2);
            oo0o0o.OooO00o(oo00000oOooO00o);
            oo00000oOooO00o.OooO00o();
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract oO0o0o OooO00o(oO00000 oo00000) throws IOException;

    public void OooO00o(oO00000o oo00000o) throws IOException {
    }

    public int OooO0O0() {
        return 0;
    }

    public int OooO0OO() {
        if (this.OooO00o < 0) {
            OooO0Oo();
        }
        return this.OooO00o;
    }

    public int OooO0Oo() {
        int iOooO0O0 = OooO0O0();
        this.OooO00o = iOooO0O0;
        return iOooO0O0;
    }

    public String toString() {
        return oO0OoOO0.OooO00o(this);
    }

    public static final <T extends oO0o0o> T OooO00o(T t, byte[] bArr) throws oO000O0O {
        return (T) OooO00o(t, bArr, 0, bArr.length);
    }

    public static final <T extends oO0o0o> T OooO00o(T t, byte[] bArr, int i, int i2) throws oO000O0O {
        try {
            oO00000 oo00000OooO00o = oO00000.OooO00o(bArr, i, i2);
            t.OooO00o(oo00000OooO00o);
            oo00000OooO00o.OooO00o(0);
            return t;
        } catch (oO000O0O e) {
            throw e;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public static final boolean OooO00o(oO0o0o oo0o0o, oO0o0o oo0o0o2) {
        int iOooO0Oo;
        if (oo0o0o == oo0o0o2) {
            return true;
        }
        if (oo0o0o == null || oo0o0o2 == null || oo0o0o.getClass() != oo0o0o2.getClass() || oo0o0o2.OooO0Oo() != (iOooO0Oo = oo0o0o.OooO0Oo())) {
            return false;
        }
        byte[] bArr = new byte[iOooO0Oo];
        byte[] bArr2 = new byte[iOooO0Oo];
        OooO0O0(oo0o0o, bArr, 0, iOooO0Oo);
        OooO0O0(oo0o0o2, bArr2, 0, iOooO0Oo);
        return Arrays.equals(bArr, bArr2);
    }

    @Override // 
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public oO0o0o clone() throws CloneNotSupportedException {
        return (oO0o0o) super.clone();
    }
}
