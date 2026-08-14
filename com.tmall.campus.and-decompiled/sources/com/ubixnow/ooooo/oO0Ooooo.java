package com.ubixnow.ooooo;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MapFactories.java */
/* JADX INFO: loaded from: classes8.dex */
public final class oO0Ooooo {
    private static volatile OooO0OO OooO00o = new OooO0O0();

    /* JADX INFO: compiled from: MapFactories.java */
    public static class OooO0O0 implements OooO0OO {
        private OooO0O0() {
        }

        @Override // com.ubixnow.ooooo.oO0Ooooo.OooO0OO
        public <K, V> Map<K, V> OooO00o(Map<K, V> map) {
            return map == null ? new HashMap() : map;
        }
    }

    /* JADX INFO: compiled from: MapFactories.java */
    public interface OooO0OO {
        <K, V> Map<K, V> OooO00o(Map<K, V> map);
    }

    private oO0Ooooo() {
    }

    public static void OooO00o(OooO0OO oooO0OO) {
        OooO00o = oooO0OO;
    }

    public static OooO0OO OooO00o() {
        return OooO00o;
    }
}
