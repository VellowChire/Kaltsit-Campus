package com.ubixnow.ooooo;

import com.ubixnow.ooooo.oO0000O;
import java.io.IOException;

/* JADX INFO: compiled from: ExtendableMessageNano.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class oO0000O<M extends oO0000O<M>> extends oO0o0o {
    public oO0000o0 OooO0O0;

    @Override // com.ubixnow.ooooo.oO0o0o
    public int OooO0O0() {
        if (this.OooO0O0 == null) {
            return 0;
        }
        int iOooO0O0 = 0;
        for (int i = 0; i < this.OooO0O0.OooO0Oo(); i++) {
            iOooO0O0 += this.OooO0O0.OooO0O0(i).OooO0O0();
        }
        return iOooO0O0;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public M clone() throws CloneNotSupportedException {
        M m = (M) super.clone();
        oO000O0.OooO00o((oO0000O) this, (oO0000O) m);
        return m;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    public void OooO00o(oO00000o oo00000o) throws IOException {
        if (this.OooO0O0 == null) {
            return;
        }
        for (int i = 0; i < this.OooO0O0.OooO0Oo(); i++) {
            this.OooO0O0.OooO0O0(i).OooO00o(oo00000o);
        }
    }

    public final boolean OooO0O0(oO0000Oo<M, ?> oo0000oo) {
        oO0000o0 oo0000o0 = this.OooO0O0;
        return (oo0000o0 == null || oo0000o0.OooO0OO(oO000OOo.OooO00o(oo0000oo.OooOo0)) == null) ? false : true;
    }

    public final <T> T OooO00o(oO0000Oo<M, T> oo0000oo) {
        oO000 oo000OooO0OO;
        oO0000o0 oo0000o0 = this.OooO0O0;
        if (oo0000o0 == null || (oo000OooO0OO = oo0000o0.OooO0OO(oO000OOo.OooO00o(oo0000oo.OooOo0))) == null) {
            return null;
        }
        return (T) oo000OooO0OO.OooO00o(oo0000oo);
    }

    public final <T> M OooO00o(oO0000Oo<M, T> oo0000oo, T t) {
        int iOooO00o = oO000OOo.OooO00o(oo0000oo.OooOo0);
        oO000 oo000OooO0OO = null;
        if (t == null) {
            oO0000o0 oo0000o0 = this.OooO0O0;
            if (oo0000o0 != null) {
                oo0000o0.OooO0o(iOooO00o);
                if (this.OooO0O0.OooO0OO()) {
                    this.OooO0O0 = null;
                }
            }
        } else {
            oO0000o0 oo0000o02 = this.OooO0O0;
            if (oo0000o02 == null) {
                this.OooO0O0 = new oO0000o0();
            } else {
                oo000OooO0OO = oo0000o02.OooO0OO(iOooO00o);
            }
            if (oo000OooO0OO == null) {
                this.OooO0O0.OooO00o(iOooO00o, new oO000(oo0000oo, t));
            } else {
                oo000OooO0OO.OooO00o(oo0000oo, t);
            }
        }
        return this;
    }

    public final boolean OooO00o(oO00000 oo00000, int i) throws IOException {
        oO000 oo000OooO0OO;
        int iOooO0O0 = oo00000.OooO0O0();
        if (!oo00000.OooOO0(i)) {
            return false;
        }
        int iOooO00o = oO000OOo.OooO00o(i);
        oO0Oo0oo oo0oo0oo = new oO0Oo0oo(i, oo00000.OooO00o(iOooO0O0, oo00000.OooO0O0() - iOooO0O0));
        oO0000o0 oo0000o0 = this.OooO0O0;
        if (oo0000o0 == null) {
            this.OooO0O0 = new oO0000o0();
            oo000OooO0OO = null;
        } else {
            oo000OooO0OO = oo0000o0.OooO0OO(iOooO00o);
        }
        if (oo000OooO0OO == null) {
            oo000OooO0OO = new oO000();
            this.OooO0O0.OooO00o(iOooO00o, oo000OooO0OO);
        }
        oo000OooO0OO.OooO00o(oo0oo0oo);
        return true;
    }
}
