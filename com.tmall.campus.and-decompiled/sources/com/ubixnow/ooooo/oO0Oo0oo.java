package com.ubixnow.ooooo;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldData.java */
/* JADX INFO: loaded from: classes8.dex */
public final class oO0Oo0oo {
    public final int OooO00o;
    public final byte[] OooO0O0;

    public oO0Oo0oo(int i, byte[] bArr) {
        this.OooO00o = i;
        this.OooO0O0 = bArr;
    }

    public int OooO00o() {
        return oO00000o.OooO0Oo(this.OooO00o) + this.OooO0O0.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oO0Oo0oo)) {
            return false;
        }
        oO0Oo0oo oo0oo0oo = (oO0Oo0oo) obj;
        return this.OooO00o == oo0oo0oo.OooO00o && Arrays.equals(this.OooO0O0, oo0oo0oo.OooO0O0);
    }

    public int hashCode() {
        return ((this.OooO00o + 527) * 31) + Arrays.hashCode(this.OooO0O0);
    }

    public void OooO00o(oO00000o oo00000o) throws IOException {
        oo00000o.OooOOOO(this.OooO00o);
        oo00000o.OooO0Oo(this.OooO0O0);
    }
}
