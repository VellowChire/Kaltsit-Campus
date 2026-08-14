package com.smartdigimkt.p1385p3;

import android.graphics.Bitmap;
import com.smartdigimkt.p1398r3.C18800a;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.p3.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18474i {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f68290a;

    /* JADX INFO: renamed from: b */
    public int f68291b;

    /* JADX INFO: renamed from: c */
    public final int f68292c;

    /* JADX INFO: renamed from: d */
    public int f68293d;

    /* JADX INFO: renamed from: e */
    public int f68294e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C18478m f68295f;

    public C18474i(C18478m c18478m, int i) {
        this.f68295f = c18478m;
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f68292c = i;
        this.f68290a = new LinkedHashMap(0, 0.75f, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
    
        r5.f68291b = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        throw new java.lang.IllegalStateException(com.smartdigimkt.p1385p3.C18474i.class.getName() + ".sizeOf() is reporting inconsistent results! --> size: " + r5.f68291b + ", map.isEmpty(): " + r5.f68290a.isEmpty());
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77454a(int i) {
        Object key;
        Object value;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f68291b < 0 || (this.f68290a.isEmpty() && this.f68291b != 0)) {
                        break;
                    }
                    if (this.f68291b <= i) {
                        return;
                    }
                    Map.Entry entry = this.f68290a.entrySet().size() > 0 ? (Map.Entry) this.f68290a.entrySet().iterator().next() : null;
                    if (entry == null) {
                        return;
                    }
                    key = entry.getKey();
                    value = entry.getValue();
                    this.f68290a.remove(key);
                    this.f68291b -= m77453a(key, value);
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            m77455a(key, value, null);
        }
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.f68293d;
            i2 = this.f68294e + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f68292c), Integer.valueOf(this.f68293d), Integer.valueOf(this.f68294e), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    /* JADX INFO: renamed from: a */
    public final void m77455a(Object obj, Object obj2, C18800a c18800a) {
        Bitmap bitmap;
        String str = (String) obj;
        C18800a c18800a2 = (C18800a) obj2;
        if (c18800a2 != null) {
            try {
                bitmap = (Bitmap) c18800a2.f68806a.get();
            } catch (Exception unused) {
                return;
            }
        } else {
            bitmap = null;
        }
        Map map = this.f68295f.f68306a;
        if (map != null) {
            map.remove(str);
        }
        if (c18800a2 == null || c18800a2.equals(c18800a) || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    /* JADX INFO: renamed from: a */
    public final int m77453a(Object obj, Object obj2) {
        int iIntValue;
        String str = (String) obj;
        C18800a c18800a = (C18800a) obj2;
        Bitmap bitmap = c18800a != null ? (Bitmap) c18800a.f68806a.get() : null;
        C18478m c18478m = this.f68295f;
        if (c18478m.f68306a == null) {
            c18478m.f68306a = new HashMap(8);
        }
        if (bitmap != null) {
            iIntValue = bitmap.getHeight() * bitmap.getRowBytes();
            this.f68295f.f68306a.put(str, Integer.valueOf(iIntValue));
        } else {
            Integer num = (Integer) this.f68295f.f68306a.get(str);
            iIntValue = num != null ? num.intValue() : 0;
        }
        if (iIntValue >= 0) {
            return iIntValue;
        }
        throw new IllegalStateException("Negative size: " + obj + "=" + obj2);
    }
}
