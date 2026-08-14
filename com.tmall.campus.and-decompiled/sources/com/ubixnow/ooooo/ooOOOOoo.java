package com.ubixnow.ooooo;

import java.io.IOException;

/* JADX INFO: compiled from: MUbixCollectModule.java */
/* JADX INFO: loaded from: classes8.dex */
public final class ooOOOOoo extends oO0o0o {
    private static volatile ooOOOOoo[] OooO0O0;
    public int OooO0OO;
    public OooO00o OooO0Oo;
    public String[] OooO0o0;

    /* JADX INFO: compiled from: MUbixCollectModule.java */
    public static final class OooO00o extends oO0o0o {
        private static volatile OooO00o[] OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;

        public OooO00o() {
            OooO0o0();
        }

        public static OooO00o OooO0OO(oO00000 oo00000) throws IOException {
            return new OooO00o().OooO00o(oo00000);
        }

        public static OooO00o[] OooO0o() {
            if (OooO0O0 == null) {
                synchronized (oO000O0.OooOo0) {
                    try {
                        if (OooO0O0 == null) {
                            OooO0O0 = new OooO00o[0];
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
            int i2 = this.OooO0Oo;
            return i2 != 0 ? iOooO0O0 + oO00000o.OooO0OO(2, i2) : iOooO0O0;
        }

        public OooO00o OooO0o0() {
            this.OooO0OO = 0;
            this.OooO0Oo = 0;
            this.OooO00o = -1;
            return this;
        }

        @Override // com.ubixnow.ooooo.oO0o0o
        public void OooO00o(oO00000o oo00000o) throws IOException {
            int i = this.OooO0OO;
            if (i != 0) {
                oo00000o.OooO(1, i);
            }
            int i2 = this.OooO0Oo;
            if (i2 != 0) {
                oo00000o.OooO(2, i2);
            }
            super.OooO00o(oo00000o);
        }

        public static OooO00o OooO00o(byte[] bArr) throws oO000O0O {
            return (OooO00o) oO0o0o.OooO00o(new OooO00o(), bArr);
        }

        @Override // com.ubixnow.ooooo.oO0o0o
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public OooO00o OooO00o(oO00000 oo00000) throws IOException {
            while (true) {
                int iOooOo0o = oo00000.OooOo0o();
                if (iOooOo0o == 0) {
                    return this;
                }
                if (iOooOo0o == 8) {
                    this.OooO0OO = oo00000.OooOO0O();
                } else if (iOooOo0o != 16) {
                    if (!oO000OOo.OooO0O0(oo00000, iOooOo0o)) {
                        return this;
                    }
                } else {
                    this.OooO0Oo = oo00000.OooOO0O();
                }
            }
        }
    }

    public ooOOOOoo() {
        OooO0o0();
    }

    public static ooOOOOoo OooO0OO(oO00000 oo00000) throws IOException {
        return new ooOOOOoo().OooO00o(oo00000);
    }

    public static ooOOOOoo[] OooO0o() {
        if (OooO0O0 == null) {
            synchronized (oO000O0.OooOo0) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new ooOOOOoo[0];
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
        OooO00o oooO00o = this.OooO0Oo;
        if (oooO00o != null) {
            iOooO0O0 += oO00000o.OooO0O0(2, oooO00o);
        }
        String[] strArr = this.OooO0o0;
        if (strArr == null || strArr.length <= 0) {
            return iOooO0O0;
        }
        int i2 = 0;
        int iOooO00o = 0;
        int i3 = 0;
        while (true) {
            String[] strArr2 = this.OooO0o0;
            if (i2 >= strArr2.length) {
                return iOooO0O0 + iOooO00o + i3;
            }
            String str = strArr2[i2];
            if (str != null) {
                i3++;
                iOooO00o += oO00000o.OooO00o(str);
            }
            i2++;
        }
    }

    public ooOOOOoo OooO0o0() {
        this.OooO0OO = 0;
        this.OooO0Oo = null;
        this.OooO0o0 = oO000OOo.OooOOO;
        this.OooO00o = -1;
        return this;
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    public void OooO00o(oO00000o oo00000o) throws IOException {
        int i = this.OooO0OO;
        if (i != 0) {
            oo00000o.OooO(1, i);
        }
        OooO00o oooO00o = this.OooO0Oo;
        if (oooO00o != null) {
            oo00000o.OooO0Oo(2, oooO00o);
        }
        String[] strArr = this.OooO0o0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.OooO0o0;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    oo00000o.OooO0O0(3, str);
                }
                i2++;
            }
        }
        super.OooO00o(oo00000o);
    }

    public static ooOOOOoo OooO00o(byte[] bArr) throws oO000O0O {
        return (ooOOOOoo) oO0o0o.OooO00o(new ooOOOOoo(), bArr);
    }

    @Override // com.ubixnow.ooooo.oO0o0o
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public ooOOOOoo OooO00o(oO00000 oo00000) throws IOException {
        while (true) {
            int iOooOo0o = oo00000.OooOo0o();
            if (iOooOo0o == 0) {
                return this;
            }
            if (iOooOo0o == 8) {
                this.OooO0OO = oo00000.OooOO0O();
            } else if (iOooOo0o == 18) {
                if (this.OooO0Oo == null) {
                    this.OooO0Oo = new OooO00o();
                }
                oo00000.OooO00o(this.OooO0Oo);
            } else if (iOooOo0o != 26) {
                if (!oO000OOo.OooO0O0(oo00000, iOooOo0o)) {
                    return this;
                }
            } else {
                int iOooO00o = oO000OOo.OooO00o(oo00000, 26);
                String[] strArr = this.OooO0o0;
                int length = strArr == null ? 0 : strArr.length;
                int i = iOooO00o + length;
                String[] strArr2 = new String[i];
                if (length != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length);
                }
                while (length < i - 1) {
                    strArr2[length] = oo00000.OooOo0O();
                    oo00000.OooOo0o();
                    length++;
                }
                strArr2[length] = oo00000.OooOo0O();
                this.OooO0o0 = strArr2;
            }
        }
    }
}
