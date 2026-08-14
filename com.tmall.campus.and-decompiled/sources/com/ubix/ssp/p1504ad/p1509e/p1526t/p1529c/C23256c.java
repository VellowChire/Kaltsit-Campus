package com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c;

import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23258e;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.c.c */
/* JADX INFO: loaded from: classes7.dex */
public final class C23256c {

    /* JADX INFO: renamed from: a */
    protected static final Charset f72578a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b */
    protected static final Charset f72579b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c */
    public static final Object f72580c = new Object();

    private C23256c() {
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> int m79786a(Map<K, V> map, int i, int i2, int i3) {
        int iM79734g = C23255b.m79734g(i);
        int iM79723d = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if (key == null || value == null) {
                throw new IllegalStateException("keys and values in maps cannot be null");
            }
            int iM79696a = C23255b.m79696a(1, i2, key) + C23255b.m79696a(2, i3, value);
            iM79723d += iM79734g + iM79696a + C23255b.m79723d(iM79696a);
        }
        return iM79723d;
    }

    /* JADX INFO: renamed from: a */
    private static Object m79787a(int i) {
        switch (i) {
            case 1:
                return Double.valueOf(0.0d);
            case 2:
                return Float.valueOf(0.0f);
            case 3:
            case 4:
            case 6:
            case 16:
            case 18:
                return 0L;
            case 5:
            case 7:
            case 13:
            case 14:
            case 15:
            case 17:
                return 0;
            case 8:
                return Boolean.FALSE;
            case 9:
                return "";
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException("Type: " + i + " is not a primitive type.");
            case 12:
                return C23261h.f72589h;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <K, V> Map<K, V> m79788a(C23254a c23254a, Map<K, V> map, C23258e.c cVar, int i, int i2, V v, int i3, int i4) throws C23257d {
        Map<K, V> mapMo79798a = cVar.mo79798a(map);
        int iM79662d = c23254a.m79662d(c23254a.m79680p());
        Object objM79787a = null;
        while (true) {
            int iM79687w = c23254a.m79687w();
            if (iM79687w == 0) {
                break;
            }
            if (iM79687w == i3) {
                objM79787a = c23254a.m79664e(i);
            } else if (iM79687w == i4) {
                if (i2 == 11) {
                    c23254a.m79658a((AbstractC23259f) v);
                } else {
                    v = (V) c23254a.m79664e(i2);
                }
            } else if (!c23254a.m79671h(iM79687w)) {
                break;
            }
        }
        c23254a.m79657a(0);
        c23254a.m79660c(iM79662d);
        if (objM79787a == null) {
            objM79787a = m79787a(i);
        }
        if (v == 0) {
            v = m79787a(i2);
        }
        mapMo79798a.put(objM79787a, v);
        return mapMo79798a;
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> void m79789a(C23255b c23255b, Map<K, V> map, int i, int i2, int i3) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if (key == null || value == null) {
                throw new IllegalStateException("keys and values in maps cannot be null");
            }
            int iM79696a = C23255b.m79696a(1, i2, key) + C23255b.m79696a(2, i3, value);
            c23255b.m79775l(i, 2);
            c23255b.m79782o(iM79696a);
            c23255b.m79745b(1, i2, key);
            c23255b.m79745b(2, i3, value);
        }
    }
}
