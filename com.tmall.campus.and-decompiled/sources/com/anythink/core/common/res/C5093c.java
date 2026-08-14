package com.anythink.core.common.res;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.res.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5093c<K, V> {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap<K, V> f16958a;

    /* JADX INFO: renamed from: b */
    private int f16959b;

    /* JADX INFO: renamed from: c */
    private int f16960c;

    /* JADX INFO: renamed from: d */
    private int f16961d;

    /* JADX INFO: renamed from: e */
    private int f16962e;

    /* JADX INFO: renamed from: f */
    private int f16963f;

    /* JADX INFO: renamed from: g */
    private int f16964g;

    /* JADX INFO: renamed from: h */
    private int f16965h;

    /* JADX INFO: renamed from: b */
    private static V m13552b() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int mo13516a(K k, V v) {
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public void mo13517a(boolean z, K k, V v, V v2) {
    }

    public C5093c(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f16960c = i;
        this.f16958a = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* JADX INFO: renamed from: a */
    private void m13551a(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        synchronized (this) {
            this.f16960c = i;
        }
        m13554b(i);
    }

    /* JADX INFO: renamed from: a */
    public final V m13565a(K k) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                V v = this.f16958a.get(k);
                if (v != null) {
                    this.f16964g++;
                    return v;
                }
                this.f16965h++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final V m13567b(K k, V v) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f16961d++;
                this.f16959b += m13556c(k, v);
                vPut = this.f16958a.put(k, v);
                if (vPut != null) {
                    this.f16959b -= m13556c(k, vPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vPut != null) {
            mo13517a(false, k, vPut, v);
        }
        m13554b(this.f16960c);
        return vPut;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        r5.f16959b = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results! --> size: " + r5.f16959b + ", map.isEmpty(): " + r5.f16958a.isEmpty());
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m13554b(int i) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f16959b < 0 || (this.f16958a.isEmpty() && this.f16959b != 0)) {
                        break;
                    }
                    if (this.f16959b <= i) {
                        return;
                    }
                    Map.Entry<K, V> next = this.f16958a.entrySet().size() > 0 ? this.f16958a.entrySet().iterator().next() : null;
                    if (next == null) {
                        return;
                    }
                    key = next.getKey();
                    value = next.getValue();
                    this.f16958a.remove(key);
                    this.f16959b -= m13556c(key, value);
                    this.f16963f++;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            mo13517a(true, key, value, null);
        }
    }

    /* JADX INFO: renamed from: b */
    private V m13553b(K k) {
        V vRemove;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                vRemove = this.f16958a.remove(k);
                if (vRemove != null) {
                    this.f16959b -= m13556c(k, vRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vRemove != null) {
            mo13517a(false, k, vRemove, null);
        }
        return vRemove;
    }

    /* JADX INFO: renamed from: c */
    private int m13556c(K k, V v) {
        int iMo13516a = mo13516a(k, v);
        if (iMo13516a >= 0) {
            return iMo13516a;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    /* JADX INFO: renamed from: a */
    public final void m13566a() {
        m13554b(-1);
    }

    /* JADX INFO: renamed from: c */
    private synchronized int m13555c() {
        return this.f16959b;
    }

    /* JADX INFO: renamed from: d */
    private synchronized int m13557d() {
        return this.f16960c;
    }

    /* JADX INFO: renamed from: e */
    private synchronized int m13558e() {
        return this.f16964g;
    }

    /* JADX INFO: renamed from: f */
    private synchronized int m13559f() {
        return this.f16965h;
    }

    /* JADX INFO: renamed from: g */
    private synchronized int m13560g() {
        return this.f16962e;
    }

    /* JADX INFO: renamed from: h */
    private synchronized int m13561h() {
        return this.f16961d;
    }

    /* JADX INFO: renamed from: i */
    private synchronized int m13562i() {
        return this.f16963f;
    }

    /* JADX INFO: renamed from: j */
    private synchronized Map<K, V> m13563j() {
        return new LinkedHashMap(this.f16958a);
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.f16964g;
            i2 = this.f16965h + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f16960c), Integer.valueOf(this.f16964g), Integer.valueOf(this.f16965h), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m13564k() {
        K key;
        V value;
        synchronized (this.f16958a) {
            while (true) {
                synchronized (this) {
                    try {
                        if (this.f16959b < 0 || (this.f16958a.isEmpty() && this.f16959b != 0)) {
                            break;
                        }
                        if (this.f16959b != 0) {
                            Map.Entry<K, V> next = this.f16958a.entrySet().size() > 0 ? this.f16958a.entrySet().iterator().next() : null;
                            if (next != null) {
                                key = next.getKey();
                                value = next.getValue();
                                this.f16958a.remove(key);
                                this.f16959b -= m13556c(key, value);
                                this.f16963f++;
                            }
                        }
                    } finally {
                    }
                }
                mo13517a(true, key, value, null);
            }
            this.f16958a.clear();
        }
    }
}
