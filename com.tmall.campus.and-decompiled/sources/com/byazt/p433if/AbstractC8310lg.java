package com.byazt.p433if;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.if.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 68})
public abstract class AbstractC8310lg<K, V> {

    /* JADX INFO: renamed from: a */
    public AbstractC8310lg<K, V>.a f36607a;

    /* JADX INFO: renamed from: a */
    public abstract Map<K, V> mo38000a();

    /* JADX INFO: renamed from: t */
    public abstract void mo38003t();

    /* JADX INFO: renamed from: vf */
    public abstract int mo38004vf();

    /* JADX INFO: renamed from: vf */
    public abstract int mo38005vf(Object obj);

    /* JADX INFO: renamed from: vf */
    public abstract Object mo38006vf(int i, int i2);

    /* JADX INFO: renamed from: vf */
    public abstract void mo38007vf(int i);

    /* JADX INFO: renamed from: com.byazt.if.lg$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 307, MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE})
    public final class vf<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public int f36609a;

        /* JADX INFO: renamed from: dt */
        public boolean f36610dt = false;

        /* JADX INFO: renamed from: t */
        public int f36612t;

        /* JADX INFO: renamed from: vf */
        public final int f36613vf;

        public vf(int i) {
            this.f36613vf = i;
            this.f36609a = AbstractC8310lg.this.mo38004vf();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36612t < this.f36609a;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t = (T) AbstractC8310lg.this.mo38006vf(this.f36612t, this.f36613vf);
            this.f36612t++;
            this.f36610dt = true;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f36610dt) {
                throw new IllegalStateException();
            }
            int i = this.f36612t - 1;
            this.f36612t = i;
            this.f36609a--;
            this.f36610dt = false;
            AbstractC8310lg.this.mo38007vf(i);
        }
    }

    /* JADX INFO: renamed from: com.byazt.if.lg$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 307, 1303})
    public final class a implements Set<K> {
        public a() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            AbstractC8310lg.this.mo38003t();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC8310lg.this.mo38005vf(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return AbstractC8310lg.m37998vf(AbstractC8310lg.this.mo38000a(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC8310lg.this.mo38004vf() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new vf(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iMo38005vf = AbstractC8310lg.this.mo38005vf(obj);
            if (iMo38005vf < 0) {
                return false;
            }
            AbstractC8310lg.this.mo38007vf(iMo38005vf);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return AbstractC8310lg.m37996a(AbstractC8310lg.this.mo38000a(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return AbstractC8310lg.m37997t(AbstractC8310lg.this.mo38000a(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return AbstractC8310lg.this.mo38004vf();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return AbstractC8310lg.this.m38001a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC8310lg.this.m38008vf(tArr, 0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return AbstractC8310lg.m37999vf(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iMo38004vf = AbstractC8310lg.this.mo38004vf() - 1; iMo38004vf >= 0; iMo38004vf--) {
                Object objMo38006vf = AbstractC8310lg.this.mo38006vf(iMo38004vf, 0);
                iHashCode += objMo38006vf == null ? 0 : objMo38006vf.hashCode();
            }
            return iHashCode;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static <K, V> boolean m37998vf(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> boolean m37996a(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    /* JADX INFO: renamed from: t */
    public static <K, V> boolean m37997t(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    /* JADX INFO: renamed from: a */
    public Object[] m38001a(int i) {
        int iMo38004vf = mo38004vf();
        Object[] objArr = new Object[iMo38004vf];
        for (int i2 = 0; i2 < iMo38004vf; i2++) {
            objArr[i2] = mo38006vf(i2, i);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: vf */
    public <T> T[] m38008vf(T[] tArr, int i) {
        int iMo38004vf = mo38004vf();
        if (tArr.length < iMo38004vf) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iMo38004vf));
        }
        for (int i2 = 0; i2 < iMo38004vf; i2++) {
            tArr[i2] = mo38006vf(i2, i);
        }
        if (tArr.length > iMo38004vf) {
            tArr[iMo38004vf] = null;
        }
        return tArr;
    }

    /* JADX INFO: renamed from: vf */
    public static <T> boolean m37999vf(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public Set<K> m38002dt() {
        if (this.f36607a == null) {
            this.f36607a = new a();
        }
        return this.f36607a;
    }
}
