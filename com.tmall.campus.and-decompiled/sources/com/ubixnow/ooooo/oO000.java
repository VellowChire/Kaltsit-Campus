package com.ubixnow.ooooo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FieldData.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO000 implements Cloneable {
    private oO0000Oo<?, ?> OooO00o;
    private Object OooO0O0;
    private List<oO0Oo0oo> OooO0OO;

    /* JADX WARN: Multi-variable type inference failed */
    public <T> oO000(oO0000Oo<?, T> oo0000oo, T t) {
        this.OooO00o = oo0000oo;
        this.OooO0O0 = t;
    }

    private byte[] OooO0Oo() throws IOException {
        byte[] bArr = new byte[OooO0O0()];
        OooO00o(oO00000o.OooO0O0(bArr));
        return bArr;
    }

    public void OooO00o(oO0Oo0oo oo0oo0oo) {
        this.OooO0OO.add(oo0oo0oo);
    }

    public int OooO0O0() {
        Object obj = this.OooO0O0;
        if (obj != null) {
            return this.OooO00o.OooO0O0(obj);
        }
        Iterator<oO0Oo0oo> it = this.OooO0OO.iterator();
        int iOooO00o = 0;
        while (it.hasNext()) {
            iOooO00o += it.next().OooO00o();
        }
        return iOooO00o;
    }

    public int OooO0OO() {
        List<oO0Oo0oo> list = this.OooO0OO;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public boolean equals(Object obj) {
        List<oO0Oo0oo> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oO000)) {
            return false;
        }
        oO000 oo000 = (oO000) obj;
        if (this.OooO0O0 == null || oo000.OooO0O0 == null) {
            List<oO0Oo0oo> list2 = this.OooO0OO;
            if (list2 != null && (list = oo000.OooO0OO) != null) {
                return list2.equals(list);
            }
            try {
                return Arrays.equals(OooO0Oo(), oo000.OooO0Oo());
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        oO0000Oo<?, ?> oo0000oo = this.OooO00o;
        if (oo0000oo != oo000.OooO00o) {
            return false;
        }
        if (!oo0000oo.OooOo00.isArray()) {
            return this.OooO0O0.equals(oo000.OooO0O0);
        }
        Object obj2 = this.OooO0O0;
        return obj2 instanceof byte[] ? Arrays.equals((byte[]) obj2, (byte[]) oo000.OooO0O0) : obj2 instanceof int[] ? Arrays.equals((int[]) obj2, (int[]) oo000.OooO0O0) : obj2 instanceof long[] ? Arrays.equals((long[]) obj2, (long[]) oo000.OooO0O0) : obj2 instanceof float[] ? Arrays.equals((float[]) obj2, (float[]) oo000.OooO0O0) : obj2 instanceof double[] ? Arrays.equals((double[]) obj2, (double[]) oo000.OooO0O0) : obj2 instanceof boolean[] ? Arrays.equals((boolean[]) obj2, (boolean[]) oo000.OooO0O0) : Arrays.deepEquals((Object[]) obj2, (Object[]) oo000.OooO0O0);
    }

    public int hashCode() {
        try {
            return Arrays.hashCode(OooO0Oo()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public oO0Oo0oo OooO00o(int i) {
        List<oO0Oo0oo> list = this.OooO0OO;
        if (list != null && i < list.size()) {
            return this.OooO0OO.get(i);
        }
        return null;
    }

    public oO000() {
        this.OooO0OO = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T OooO00o(oO0000Oo<?, T> oo0000oo) {
        if (this.OooO0O0 != null) {
            if (this.OooO00o != oo0000oo) {
                throw new IllegalStateException("Tried to getExtension with a differernt Extension.");
            }
        } else {
            this.OooO00o = oo0000oo;
            this.OooO0O0 = oo0000oo.OooO0OO(this.OooO0OO);
            this.OooO0OO = null;
        }
        return (T) this.OooO0O0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void OooO00o(oO0000Oo<?, T> oo0000oo, T t) {
        this.OooO00o = oo0000oo;
        this.OooO0O0 = t;
        this.OooO0OO = null;
    }

    public void OooO00o(oO00000o oo00000o) throws IOException {
        Object obj = this.OooO0O0;
        if (obj != null) {
            this.OooO00o.OooO0OO(obj, oo00000o);
            return;
        }
        Iterator<oO0Oo0oo> it = this.OooO0OO.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(oo00000o);
        }
    }

    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public final oO000 clone() {
        oO000 oo000 = new oO000();
        try {
            oo000.OooO00o = this.OooO00o;
            List<oO0Oo0oo> list = this.OooO0OO;
            if (list == null) {
                oo000.OooO0OO = null;
            } else {
                oo000.OooO0OO.addAll(list);
            }
            Object obj = this.OooO0O0;
            if (obj != null) {
                if (obj instanceof oO0o0o) {
                    oo000.OooO0O0 = ((oO0o0o) obj).clone();
                } else if (obj instanceof byte[]) {
                    oo000.OooO0O0 = ((byte[]) obj).clone();
                } else {
                    int i = 0;
                    if (obj instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) obj;
                        byte[][] bArr2 = new byte[bArr.length][];
                        oo000.OooO0O0 = bArr2;
                        while (i < bArr.length) {
                            bArr2[i] = (byte[]) bArr[i].clone();
                            i++;
                        }
                    } else if (obj instanceof boolean[]) {
                        oo000.OooO0O0 = ((boolean[]) obj).clone();
                    } else if (obj instanceof int[]) {
                        oo000.OooO0O0 = ((int[]) obj).clone();
                    } else if (obj instanceof long[]) {
                        oo000.OooO0O0 = ((long[]) obj).clone();
                    } else if (obj instanceof float[]) {
                        oo000.OooO0O0 = ((float[]) obj).clone();
                    } else if (obj instanceof double[]) {
                        oo000.OooO0O0 = ((double[]) obj).clone();
                    } else if (obj instanceof oO0o0o[]) {
                        oO0o0o[] oo0o0oArr = (oO0o0o[]) obj;
                        oO0o0o[] oo0o0oArr2 = new oO0o0o[oo0o0oArr.length];
                        oo000.OooO0O0 = oo0o0oArr2;
                        while (i < oo0o0oArr.length) {
                            oo0o0oArr2[i] = oo0o0oArr[i].clone();
                            i++;
                        }
                    }
                }
            }
            return oo000;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
