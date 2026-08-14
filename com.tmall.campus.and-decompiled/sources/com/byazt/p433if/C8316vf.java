package com.byazt.p433if;

import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.if.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 16})
public final class C8316vf<E> implements Collection<E>, Set<E> {

    /* JADX INFO: renamed from: i */
    public static Object[] f36642i;

    /* JADX INFO: renamed from: mj */
    public static Object[] f36643mj;

    /* JADX INFO: renamed from: w */
    public static int f36645w;

    /* JADX INFO: renamed from: y */
    public static int f36646y;

    /* JADX INFO: renamed from: a */
    public int f36647a;

    /* JADX INFO: renamed from: fo */
    public AbstractC8310lg<E, E> f36648fo;

    /* JADX INFO: renamed from: g */
    public int[] f36649g;

    /* JADX INFO: renamed from: vf */
    public Object[] f36650vf;

    /* JADX INFO: renamed from: t */
    public static final int[] f36644t = new int[0];

    /* JADX INFO: renamed from: dt */
    public static final Object[] f36641dt = new Object[0];

    /* JADX INFO: renamed from: vf */
    private int m38044vf(Object obj, int i) {
        int i2 = this.f36647a;
        if (i2 == 0) {
            return -1;
        }
        int iM37944vf = C8299a.m37944vf(this.f36649g, i2, i);
        if (iM37944vf < 0 || obj.equals(this.f36650vf[iM37944vf])) {
            return iM37944vf;
        }
        int i3 = iM37944vf + 1;
        while (i3 < i2 && this.f36649g[i3] == i) {
            if (obj.equals(this.f36650vf[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iM37944vf - 1; i4 >= 0 && this.f36649g[i4] == i; i4--) {
            if (obj.equals(this.f36650vf[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* JADX INFO: renamed from: vf */
    private int m38043vf() {
        int i = this.f36647a;
        if (i == 0) {
            return -1;
        }
        int iM37944vf = C8299a.m37944vf(this.f36649g, i, 0);
        if (iM37944vf < 0 || this.f36650vf[iM37944vf] == null) {
            return iM37944vf;
        }
        int i2 = iM37944vf + 1;
        while (i2 < i && this.f36649g[i2] == 0) {
            if (this.f36650vf[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iM37944vf - 1; i3 >= 0 && this.f36649g[i3] == 0; i3--) {
            if (this.f36650vf[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    /* JADX INFO: renamed from: dt */
    private void m38042dt(int i) {
        if (i == 8) {
            synchronized (C8316vf.class) {
                try {
                    Object[] objArr = f36643mj;
                    if (objArr != null) {
                        this.f36650vf = objArr;
                        f36643mj = (Object[]) objArr[0];
                        this.f36649g = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f36646y--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i == 4) {
            synchronized (C8316vf.class) {
                try {
                    Object[] objArr2 = f36642i;
                    if (objArr2 != null) {
                        this.f36650vf = objArr2;
                        f36642i = (Object[]) objArr2[0];
                        this.f36649g = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f36645w--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f36649g = new int[i];
        this.f36650vf = new Object[i];
    }

    /* JADX INFO: renamed from: vf */
    private static void m38045vf(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C8316vf.class) {
                try {
                    if (f36646y < 10) {
                        objArr[0] = f36643mj;
                        objArr[1] = iArr;
                        for (int i2 = i - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        f36643mj = objArr;
                        f36646y++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C8316vf.class) {
                try {
                    if (f36645w < 10) {
                        objArr[0] = f36642i;
                        objArr[1] = iArr;
                        for (int i3 = i - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f36642i = objArr;
                        f36645w++;
                    }
                } finally {
                }
            }
        }
    }

    public C8316vf() {
        this(0);
    }

    public C8316vf(int i) {
        if (i == 0) {
            this.f36649g = f36644t;
            this.f36650vf = f36641dt;
        } else {
            m38042dt(i);
        }
        this.f36647a = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f36647a;
        if (i != 0) {
            m38045vf(this.f36649g, this.f36650vf, i);
            this.f36649g = f36644t;
            this.f36650vf = f36641dt;
            this.f36647a = 0;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m38049vf(int i) {
        int[] iArr = this.f36649g;
        if (iArr.length < i) {
            Object[] objArr = this.f36650vf;
            m38042dt(i);
            int i2 = this.f36647a;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f36649g, 0, i2);
                System.arraycopy(objArr, 0, this.f36650vf, 0, this.f36647a);
            }
            m38045vf(iArr, objArr, this.f36647a);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return m38048vf(obj) >= 0;
    }

    /* JADX INFO: renamed from: vf */
    public int m38048vf(Object obj) {
        return obj == null ? m38043vf() : m38044vf(obj, obj.hashCode());
    }

    /* JADX INFO: renamed from: a */
    public E m38046a(int i) {
        return (E) this.f36650vf[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f36647a <= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int iM38044vf;
        if (e == null) {
            iM38044vf = m38043vf();
            i = 0;
        } else {
            int iHashCode = e.hashCode();
            i = iHashCode;
            iM38044vf = m38044vf(e, iHashCode);
        }
        if (iM38044vf >= 0) {
            return false;
        }
        int i2 = ~iM38044vf;
        int i3 = this.f36647a;
        int[] iArr = this.f36649g;
        if (i3 >= iArr.length) {
            int i4 = 8;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.f36650vf;
            m38042dt(i4);
            int[] iArr2 = this.f36649g;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f36650vf, 0, objArr.length);
            }
            m38045vf(iArr, objArr, this.f36647a);
        }
        int i5 = this.f36647a;
        if (i2 < i5) {
            int[] iArr3 = this.f36649g;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.f36650vf;
            System.arraycopy(objArr2, i2, objArr2, i6, this.f36647a - i2);
        }
        this.f36649g[i2] = i;
        this.f36650vf[i2] = e;
        this.f36647a++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iM38048vf = m38048vf(obj);
        if (iM38048vf < 0) {
            return false;
        }
        m38047t(iM38048vf);
        return true;
    }

    /* JADX INFO: renamed from: t */
    public E m38047t(int i) {
        Object[] objArr = this.f36650vf;
        E e = (E) objArr[i];
        int i2 = this.f36647a;
        if (i2 <= 1) {
            m38045vf(this.f36649g, objArr, i2);
            this.f36649g = f36644t;
            this.f36650vf = f36641dt;
            this.f36647a = 0;
        } else {
            int[] iArr = this.f36649g;
            if (iArr.length > 8 && i2 < iArr.length / 3) {
                m38042dt(i2 > 8 ? i2 + (i2 >> 1) : 8);
                this.f36647a--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f36649g, 0, i);
                    System.arraycopy(objArr, 0, this.f36650vf, 0, i);
                }
                int i3 = this.f36647a;
                if (i < i3) {
                    int i4 = i + 1;
                    System.arraycopy(iArr, i4, this.f36649g, i, i3 - i);
                    System.arraycopy(objArr, i4, this.f36650vf, i, this.f36647a - i);
                }
            } else {
                int i5 = i2 - 1;
                this.f36647a = i5;
                if (i < i5) {
                    int i6 = i + 1;
                    System.arraycopy(iArr, i6, iArr, i, i5 - i);
                    Object[] objArr2 = this.f36650vf;
                    System.arraycopy(objArr2, i6, objArr2, i, this.f36647a - i);
                }
                this.f36650vf[this.f36647a] = null;
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f36647a;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.f36647a;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f36650vf, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f36647a) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f36647a));
        }
        System.arraycopy(this.f36650vf, 0, tArr, 0, this.f36647a);
        int length = tArr.length;
        int i = this.f36647a;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.f36647a; i++) {
                try {
                    if (!set.contains(m38046a(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f36649g;
        int i = this.f36647a;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f36647a * 14);
        sb.append(DinamicTokenizer.TokenLBR);
        for (int i = 0; i < this.f36647a; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E eM38046a = m38046a(i);
            if (eM38046a != this) {
                sb.append(eM38046a);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private AbstractC8310lg<E, E> m38041a() {
        if (this.f36648fo == null) {
            this.f36648fo = new AbstractC8310lg<E, E>() { // from class: com.byazt.if.vf.1
                @Override // com.byazt.p433if.AbstractC8310lg
                /* JADX INFO: renamed from: vf */
                public int mo38004vf() {
                    return C8316vf.this.f36647a;
                }

                @Override // com.byazt.p433if.AbstractC8310lg
                /* JADX INFO: renamed from: vf */
                public Object mo38006vf(int i, int i2) {
                    return C8316vf.this.f36650vf[i];
                }

                @Override // com.byazt.p433if.AbstractC8310lg
                /* JADX INFO: renamed from: vf */
                public int mo38005vf(Object obj) {
                    return C8316vf.this.m38048vf(obj);
                }

                @Override // com.byazt.p433if.AbstractC8310lg
                /* JADX INFO: renamed from: a */
                public Map<E, E> mo38000a() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // com.byazt.p433if.AbstractC8310lg
                /* JADX INFO: renamed from: vf */
                public void mo38007vf(int i) {
                    C8316vf.this.m38047t(i);
                }

                @Override // com.byazt.p433if.AbstractC8310lg
                /* JADX INFO: renamed from: t */
                public void mo38003t() {
                    C8316vf.this.clear();
                }
            };
        }
        return this.f36648fo;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return m38041a().m38002dt().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        m38049vf(this.f36647a + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.f36647a - 1; i >= 0; i--) {
            if (!collection.contains(this.f36650vf[i])) {
                m38047t(i);
                z = true;
            }
        }
        return z;
    }
}
