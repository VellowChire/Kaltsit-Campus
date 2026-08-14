package com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.c.e */
/* JADX INFO: loaded from: classes7.dex */
public final class C23258e {

    /* JADX INFO: renamed from: a */
    private static volatile c f72581a = new b();

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.c.e$b */
    public static class b implements c {
        private b() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23258e.c
        /* JADX INFO: renamed from: a */
        public <K, V> Map<K, V> mo79798a(Map<K, V> map) {
            return map == null ? new HashMap() : map;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.c.e$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        <K, V> Map<K, V> mo79798a(Map<K, V> map);
    }

    private C23258e() {
    }

    /* JADX INFO: renamed from: a */
    public static c m79797a() {
        return f72581a;
    }
}
