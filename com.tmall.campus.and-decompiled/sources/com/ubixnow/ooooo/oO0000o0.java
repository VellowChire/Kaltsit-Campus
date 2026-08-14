package com.ubixnow.ooooo;

/* JADX INFO: compiled from: FieldArray.java */
/* JADX INFO: loaded from: classes8.dex */
public final class oO0000o0 implements Cloneable {
    private static final oO000 OooO00o = new oO000();
    private boolean OooO0O0;
    private int[] OooO0OO;
    private oO000[] OooO0Oo;
    private int OooO0o0;

    public oO0000o0() {
        this(10);
    }

    private void OooO0O0() {
        int i = this.OooO0o0;
        int[] iArr = this.OooO0OO;
        oO000[] oo000Arr = this.OooO0Oo;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            oO000 oo000 = oo000Arr[i3];
            if (oo000 != OooO00o) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    oo000Arr[i2] = oo000;
                    oo000Arr[i3] = null;
                }
                i2++;
            }
        }
        this.OooO0O0 = false;
        this.OooO0o0 = i2;
    }

    private int OooO0Oo(int i) {
        for (int i2 = 4; i2 < 32; i2++) {
            int i3 = (1 << i2) - 12;
            if (i <= i3) {
                return i3;
            }
        }
        return i;
    }

    private int OooO0o0(int i) {
        return OooO0Oo(i * 4) / 4;
    }

    public void OooO00o(int i, oO000 oo000) {
        int iOooO00o = OooO00o(i);
        if (iOooO00o >= 0) {
            this.OooO0Oo[iOooO00o] = oo000;
            return;
        }
        int i2 = ~iOooO00o;
        int i3 = this.OooO0o0;
        if (i2 < i3) {
            oO000[] oo000Arr = this.OooO0Oo;
            if (oo000Arr[i2] == OooO00o) {
                this.OooO0OO[i2] = i;
                oo000Arr[i2] = oo000;
                return;
            }
        }
        if (this.OooO0O0 && i3 >= this.OooO0OO.length) {
            OooO0O0();
            i2 = ~OooO00o(i);
        }
        int i4 = this.OooO0o0;
        if (i4 >= this.OooO0OO.length) {
            int iOooO0o0 = OooO0o0(i4 + 1);
            int[] iArr = new int[iOooO0o0];
            oO000[] oo000Arr2 = new oO000[iOooO0o0];
            int[] iArr2 = this.OooO0OO;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            oO000[] oo000Arr3 = this.OooO0Oo;
            System.arraycopy(oo000Arr3, 0, oo000Arr2, 0, oo000Arr3.length);
            this.OooO0OO = iArr;
            this.OooO0Oo = oo000Arr2;
        }
        int i5 = this.OooO0o0 - i2;
        if (i5 != 0) {
            int[] iArr3 = this.OooO0OO;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5);
            oO000[] oo000Arr4 = this.OooO0Oo;
            System.arraycopy(oo000Arr4, i2, oo000Arr4, i6, this.OooO0o0 - i2);
        }
        this.OooO0OO[i2] = i;
        this.OooO0Oo[i2] = oo000;
        this.OooO0o0++;
    }

    public oO000 OooO0OO(int i) {
        oO000 oo000;
        int iOooO00o = OooO00o(i);
        if (iOooO00o < 0 || (oo000 = this.OooO0Oo[iOooO00o]) == OooO00o) {
            return null;
        }
        return oo000;
    }

    public int OooO0Oo() {
        if (this.OooO0O0) {
            OooO0O0();
        }
        return this.OooO0o0;
    }

    public void OooO0o(int i) {
        int iOooO00o = OooO00o(i);
        if (iOooO00o >= 0) {
            oO000[] oo000Arr = this.OooO0Oo;
            oO000 oo000 = oo000Arr[iOooO00o];
            oO000 oo0002 = OooO00o;
            if (oo000 != oo0002) {
                oo000Arr[iOooO00o] = oo0002;
                this.OooO0O0 = true;
            }
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oO0000o0)) {
            return false;
        }
        oO0000o0 oo0000o0 = (oO0000o0) obj;
        if (OooO0Oo() != oo0000o0.OooO0Oo()) {
            return false;
        }
        return OooO00o(this.OooO0OO, oo0000o0.OooO0OO, this.OooO0o0) && OooO00o(this.OooO0Oo, oo0000o0.OooO0Oo, this.OooO0o0);
    }

    public int hashCode() {
        if (this.OooO0O0) {
            OooO0O0();
        }
        int iHashCode = 17;
        for (int i = 0; i < this.OooO0o0; i++) {
            iHashCode = (((iHashCode * 31) + this.OooO0OO[i]) * 31) + this.OooO0Oo[i].hashCode();
        }
        return iHashCode;
    }

    public oO0000o0(int i) {
        this.OooO0O0 = false;
        int iOooO0o0 = OooO0o0(i);
        this.OooO0OO = new int[iOooO0o0];
        this.OooO0Oo = new oO000[iOooO0o0];
        this.OooO0o0 = 0;
    }

    public boolean OooO0OO() {
        return OooO0Oo() == 0;
    }

    public oO000 OooO0O0(int i) {
        if (this.OooO0O0) {
            OooO0O0();
        }
        return this.OooO0Oo[i];
    }

    private int OooO00o(int i) {
        int i2 = this.OooO0o0 - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            int i5 = this.OooO0OO[i4];
            if (i5 < i) {
                i3 = i4 + 1;
            } else {
                if (i5 <= i) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    private boolean OooO00o(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private boolean OooO00o(oO000[] oo000Arr, oO000[] oo000Arr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!oo000Arr[i2].equals(oo000Arr2[i2])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public final oO0000o0 clone() {
        int iOooO0Oo = OooO0Oo();
        oO0000o0 oo0000o0 = new oO0000o0(iOooO0Oo);
        System.arraycopy(this.OooO0OO, 0, oo0000o0.OooO0OO, 0, iOooO0Oo);
        for (int i = 0; i < iOooO0Oo; i++) {
            oO000 oo000 = this.OooO0Oo[i];
            if (oo000 != null) {
                oo0000o0.OooO0Oo[i] = oo000.clone();
            }
        }
        oo0000o0.OooO0o0 = iOooO0Oo;
        return oo0000o0;
    }
}
