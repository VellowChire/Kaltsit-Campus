package com.byazt.p279bg;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.bg.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TTMP_DNS_PARSE_ENABLE, 73})
public class C7200i<K, V> {

    /* JADX INFO: renamed from: a */
    public static int f30019a;

    /* JADX INFO: renamed from: dt */
    public static int f30020dt;

    /* JADX INFO: renamed from: t */
    public static Object[] f30021t;

    /* JADX INFO: renamed from: vf */
    public static Object[] f30022vf;

    /* JADX INFO: renamed from: i */
    public int[] f30023i = C7198a.f30016vf;

    /* JADX INFO: renamed from: w */
    public Object[] f30025w = C7198a.f30015t;

    /* JADX INFO: renamed from: mj */
    public int f30024mj = 0;

    /* JADX INFO: renamed from: vf */
    private static int m29499vf(int[] iArr, int i, int i2) {
        try {
            return C7198a.m29493vf(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m29506vf(Object obj, int i) {
        int i2 = this.f30024mj;
        if (i2 == 0) {
            return -1;
        }
        int iM29499vf = m29499vf(this.f30023i, i2, i);
        if (iM29499vf < 0 || obj.equals(this.f30025w[iM29499vf << 1])) {
            return iM29499vf;
        }
        int i3 = iM29499vf + 1;
        while (i3 < i2 && this.f30023i[i3] == i) {
            if (obj.equals(this.f30025w[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iM29499vf - 1; i4 >= 0 && this.f30023i[i4] == i; i4--) {
            if (obj.equals(this.f30025w[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* JADX INFO: renamed from: vf */
    public int m29504vf() {
        int i = this.f30024mj;
        if (i == 0) {
            return -1;
        }
        int iM29499vf = m29499vf(this.f30023i, i, 0);
        if (iM29499vf < 0 || this.f30025w[iM29499vf << 1] == null) {
            return iM29499vf;
        }
        int i2 = iM29499vf + 1;
        while (i2 < i && this.f30023i[i2] == 0) {
            if (this.f30025w[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iM29499vf - 1; i3 >= 0 && this.f30023i[i3] == 0; i3--) {
            if (this.f30025w[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    /* JADX INFO: renamed from: dt */
    private void m29498dt(int i) {
        if (i == 8) {
            synchronized (C7202vf.class) {
                try {
                    Object[] objArr = f30021t;
                    if (objArr != null) {
                        this.f30025w = objArr;
                        f30021t = (Object[]) objArr[0];
                        this.f30023i = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f30020dt--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i == 4) {
            synchronized (C7202vf.class) {
                try {
                    Object[] objArr2 = f30022vf;
                    if (objArr2 != null) {
                        this.f30025w = objArr2;
                        f30022vf = (Object[]) objArr2[0];
                        this.f30023i = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f30019a--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f30023i = new int[i];
        this.f30025w = new Object[i << 1];
    }

    /* JADX INFO: renamed from: vf */
    private static void m29500vf(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C7202vf.class) {
                try {
                    if (f30020dt < 10) {
                        objArr[0] = f30021t;
                        objArr[1] = iArr;
                        for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        f30021t = objArr;
                        f30020dt++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C7202vf.class) {
                try {
                    if (f30019a < 10) {
                        objArr[0] = f30022vf;
                        objArr[1] = iArr;
                        for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f30022vf = objArr;
                        f30019a++;
                    }
                } finally {
                }
            }
        }
    }

    public void clear() {
        int i = this.f30024mj;
        if (i > 0) {
            int[] iArr = this.f30023i;
            Object[] objArr = this.f30025w;
            this.f30023i = C7198a.f30016vf;
            this.f30025w = C7198a.f30015t;
            this.f30024mj = 0;
            m29500vf(iArr, objArr, i);
        }
        if (this.f30024mj > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m29505vf(obj) >= 0;
    }

    /* JADX INFO: renamed from: vf */
    public int m29505vf(Object obj) {
        return obj == null ? m29504vf() : m29506vf(obj, obj.hashCode());
    }

    /* JADX INFO: renamed from: a */
    public int m29501a(Object obj) {
        int i = this.f30024mj * 2;
        Object[] objArr = this.f30025w;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public boolean containsValue(Object obj) {
        return m29501a(obj) >= 0;
    }

    public V get(Object obj) {
        int iM29505vf = m29505vf(obj);
        if (iM29505vf >= 0) {
            return (V) this.f30025w[(iM29505vf << 1) + 1];
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public K m29507vf(int i) {
        return (K) this.f30025w[i << 1];
    }

    /* JADX INFO: renamed from: a */
    public V m29502a(int i) {
        return (V) this.f30025w[(i << 1) + 1];
    }

    public boolean isEmpty() {
        return this.f30024mj <= 0;
    }

    public V put(K k, V v) {
        int i;
        int iM29506vf;
        int i2 = this.f30024mj;
        if (k == null) {
            iM29506vf = m29504vf();
            i = 0;
        } else {
            int iHashCode = k.hashCode();
            i = iHashCode;
            iM29506vf = m29506vf(k, iHashCode);
        }
        if (iM29506vf >= 0) {
            int i3 = (iM29506vf << 1) + 1;
            Object[] objArr = this.f30025w;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = ~iM29506vf;
        int[] iArr = this.f30023i;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            Object[] objArr2 = this.f30025w;
            m29498dt(i5);
            if (i2 != this.f30024mj) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f30023i;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f30025w, 0, objArr2.length);
            }
            m29500vf(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.f30023i;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.f30025w;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.f30024mj - i4) << 1);
        }
        int i7 = this.f30024mj;
        if (i2 == i7) {
            int[] iArr4 = this.f30023i;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.f30025w;
                int i8 = i4 << 1;
                objArr4[i8] = k;
                objArr4[i8 + 1] = v;
                this.f30024mj = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V remove(Object obj) {
        int iM29505vf = m29505vf(obj);
        if (iM29505vf >= 0) {
            return m29503t(iM29505vf);
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public V m29503t(int i) {
        Object[] objArr = this.f30025w;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.f30024mj;
        int i4 = 0;
        if (i3 <= 1) {
            m29500vf(this.f30023i, objArr, i3);
            this.f30023i = C7198a.f30016vf;
            this.f30025w = C7198a.f30015t;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f30023i;
            if (iArr.length > 8 && i3 < iArr.length / 3) {
                m29498dt(i3 > 8 ? i3 + (i3 >> 1) : 8);
                if (i3 != this.f30024mj) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f30023i, 0, i);
                    System.arraycopy(objArr, 0, this.f30025w, 0, i2);
                }
                if (i < i5) {
                    int i6 = i + 1;
                    int i7 = i5 - i;
                    System.arraycopy(iArr, i6, this.f30023i, i, i7);
                    System.arraycopy(objArr, i6 << 1, this.f30025w, i2, i7 << 1);
                }
            } else {
                if (i < i5) {
                    int i8 = i + 1;
                    int i9 = i5 - i;
                    System.arraycopy(iArr, i8, iArr, i, i9);
                    Object[] objArr2 = this.f30025w;
                    System.arraycopy(objArr2, i8 << 1, objArr2, i2, i9 << 1);
                }
                Object[] objArr3 = this.f30025w;
                int i10 = i5 << 1;
                objArr3[i10] = null;
                objArr3[i10 + 1] = null;
            }
            i4 = i5;
        }
        if (i3 != this.f30024mj) {
            throw new ConcurrentModificationException();
        }
        this.f30024mj = i4;
        return v;
    }

    public int size() {
        return this.f30024mj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7200i) {
            C7200i c7200i = (C7200i) obj;
            if (size() != c7200i.size()) {
                return false;
            }
            for (int i = 0; i < this.f30024mj; i++) {
                try {
                    K kM29507vf = m29507vf(i);
                    V vM29502a = m29502a(i);
                    Object obj2 = c7200i.get(kM29507vf);
                    if (vM29502a == null) {
                        if (obj2 != null || !c7200i.containsKey(kM29507vf)) {
                            return false;
                        }
                    } else if (!vM29502a.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        for (int i2 = 0; i2 < this.f30024mj; i2++) {
            try {
                K kM29507vf2 = m29507vf(i2);
                V vM29502a2 = m29502a(i2);
                Object obj3 = map.get(kM29507vf2);
                if (vM29502a2 == null) {
                    if (obj3 != null || !map.containsKey(kM29507vf2)) {
                        return false;
                    }
                } else if (!vM29502a2.equals(obj3)) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused2) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int[] iArr = this.f30023i;
        Object[] objArr = this.f30025w;
        int i = this.f30024mj;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f30024mj * 28);
        sb.append(DinamicTokenizer.TokenLBR);
        for (int i = 0; i < this.f30024mj; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K kM29507vf = m29507vf(i);
            if (kM29507vf != this) {
                sb.append(kM29507vf);
            } else {
                sb.append("(this Map)");
            }
            sb.append(C3734a.f5362h);
            V vM29502a = m29502a(i);
            if (vM29502a != this) {
                sb.append(vM29502a);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }
}
