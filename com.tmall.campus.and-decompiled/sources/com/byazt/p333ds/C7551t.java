package com.byazt.p333ds;

import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ds.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1541, 15})
public class C7551t<K, V> {

    /* JADX INFO: renamed from: a */
    public int f31973a;

    /* JADX INFO: renamed from: dt */
    public int f31974dt;

    /* JADX INFO: renamed from: i */
    public int f31975i;

    /* JADX INFO: renamed from: mj */
    public int f31976mj;

    /* JADX INFO: renamed from: t */
    public int f31977t;

    /* JADX INFO: renamed from: vf */
    public final LinkedHashMap<K, SoftReference<V>> f31978vf;

    /* JADX INFO: renamed from: w */
    public int f31979w;

    /* JADX INFO: renamed from: y */
    public int f31980y;

    /* JADX INFO: renamed from: a */
    public int mo32235a(K k, V v) {
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public V m32236a(K k) {
        return null;
    }

    public C7551t(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f31977t = i;
        this.f31978vf = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* JADX INFO: renamed from: vf */
    public final V m32237vf(K k) {
        V v;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                SoftReference<V> softReference = this.f31978vf.get(k);
                if (softReference != null) {
                    v = softReference.get();
                    if (v != null) {
                        this.f31976mj++;
                        return v;
                    }
                    this.f31978vf.remove(k);
                } else {
                    v = null;
                }
                this.f31980y++;
                V vM32236a = m32236a(k);
                if (vM32236a == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.f31975i++;
                        SoftReference<V> softReferencePut = this.f31978vf.put(k, new SoftReference<>(vM32236a));
                        if (softReferencePut != null) {
                            v = softReferencePut.get();
                        }
                        if (v != null) {
                            this.f31978vf.put(k, softReferencePut);
                        } else {
                            this.f31973a += m32234t(k, vM32236a);
                        }
                    } finally {
                    }
                }
                if (v != null) {
                    return v;
                }
                m32240vf(this.f31977t);
                return vM32236a;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public final V m32238vf(K k, V v) {
        V v2;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f31974dt++;
                this.f31973a += m32234t(k, v);
                SoftReference<V> softReferencePut = this.f31978vf.put(k, new SoftReference<>(v));
                if (softReferencePut != null) {
                    v2 = softReferencePut.get();
                    if (v2 != null) {
                        this.f31973a -= m32234t(k, v2);
                    }
                } else {
                    v2 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m32240vf(this.f31977t);
        return v2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        com.byazt.p505ln.C8826qa.m41125dt("LruCache", "oom maybe occured, clear cache. size= " + r3.f31973a + ", maxSize: " + r4);
        r3.f31973a = 0;
        r3.f31978vf.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m32240vf(int i) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.f31973a < 0 || (this.f31978vf.isEmpty() && this.f31973a != 0)) {
                        break;
                    }
                    if (this.f31973a <= i) {
                        return;
                    }
                    Map.Entry<K, SoftReference<V>> next = this.f31978vf.entrySet().iterator().next();
                    if (next == null) {
                        return;
                    }
                    K key = next.getKey();
                    SoftReference<V> value = next.getValue();
                    this.f31978vf.remove(key);
                    if (value != null) {
                        this.f31973a -= m32234t(key, value.get());
                    }
                    this.f31979w++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private int m32234t(K k, V v) {
        int iMo32235a = mo32235a(k, v);
        if (iMo32235a >= 0) {
            return iMo32235a;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    /* JADX INFO: renamed from: vf */
    public final void m32239vf() {
        m32240vf(-1);
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.f31976mj;
            i2 = this.f31980y + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f31977t), Integer.valueOf(this.f31976mj), Integer.valueOf(this.f31980y), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
