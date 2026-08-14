package com.byazt.p433if;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.if.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 417})
public class C8305h<K, V> {

    /* JADX INFO: renamed from: a */
    public int f36572a;

    /* JADX INFO: renamed from: dt */
    public int f36573dt;

    /* JADX INFO: renamed from: i */
    public int f36574i;

    /* JADX INFO: renamed from: mj */
    public int f36575mj;

    /* JADX INFO: renamed from: t */
    public int f36576t;

    /* JADX INFO: renamed from: vf */
    public final LinkedHashMap<K, V> f36577vf;

    /* JADX INFO: renamed from: w */
    public int f36578w;

    /* JADX INFO: renamed from: y */
    public int f36579y;

    /* JADX INFO: renamed from: a */
    public int mo33885a(K k, V v) {
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public V m37968a(K k) {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void mo33887vf(boolean z, K k, V v, V v2) {
    }

    public C8305h(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f36576t = i;
        this.f36577vf = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* JADX INFO: renamed from: vf */
    public void m37973vf(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        synchronized (this) {
            this.f36576t = i;
        }
        m37969a(i);
    }

    /* JADX INFO: renamed from: vf */
    public final V m37970vf(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                V v = this.f36577vf.get(k);
                if (v != null) {
                    this.f36575mj++;
                    return v;
                }
                this.f36579y++;
                V vM37968a = m37968a(k);
                if (vM37968a == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.f36574i++;
                        vPut = this.f36577vf.put(k, vM37968a);
                        if (vPut != null) {
                            this.f36577vf.put(k, vPut);
                        } else {
                            this.f36572a += m37967t(k, vM37968a);
                        }
                    } finally {
                    }
                }
                if (vPut != null) {
                    mo33887vf(false, k, vM37968a, vPut);
                    return vPut;
                }
                m37969a(this.f36576t);
                return vM37968a;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public final V m37971vf(K k, V v) {
        V vPut;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f36573dt++;
                this.f36572a += m37967t(k, v);
                vPut = this.f36577vf.put(k, v);
                if (vPut != null) {
                    this.f36572a -= m37967t(k, vPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vPut != null) {
            mo33887vf(false, k, vPut, v);
        }
        m37969a(this.f36576t);
        return vPut;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m37969a(int i) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f36572a < 0 || (this.f36577vf.isEmpty() && this.f36572a != 0)) {
                        break;
                    }
                    if (this.f36572a <= i || this.f36577vf.isEmpty()) {
                        break;
                    }
                    Map.Entry<K, V> next = this.f36577vf.entrySet().iterator().next();
                    key = next.getKey();
                    value = next.getValue();
                    this.f36577vf.remove(key);
                    this.f36572a -= m37967t(key, value);
                    this.f36578w++;
                } finally {
                }
            }
            mo33887vf(true, key, value, null);
        }
    }

    /* JADX INFO: renamed from: t */
    private int m37967t(K k, V v) {
        int iMo33885a = mo33885a(k, v);
        if (iMo33885a >= 0) {
            return iMo33885a;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized Map<K, V> m37972vf() {
        return new LinkedHashMap(this.f36577vf);
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized boolean m37974vf(K k, int i) {
        if (k == null || i <= 0) {
            return false;
        }
        if (!this.f36577vf.containsKey(k)) {
            return false;
        }
        int size = this.f36577vf.size();
        if (size <= i) {
            return true;
        }
        Iterator<K> it = this.f36577vf.keySet().iterator();
        int i2 = 0;
        while (it.hasNext() && !it.next().equals(k)) {
            i2++;
        }
        return i2 >= size - i;
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.f36575mj;
            i2 = this.f36579y + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f36576t), Integer.valueOf(this.f36575mj), Integer.valueOf(this.f36579y), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
