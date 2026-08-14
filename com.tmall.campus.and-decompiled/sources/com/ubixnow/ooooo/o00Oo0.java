package com.ubixnow.ooooo;

/* JADX INFO: compiled from: NativeCacheManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00Oo0 {
    private static o00Oo0 OooO00o;

    public static o00Oo0 OooO00o() {
        if (OooO00o == null) {
            synchronized (o00Oo0.class) {
                try {
                    if (OooO00o == null) {
                        OooO00o = new o00Oo0();
                    }
                } finally {
                }
            }
        }
        return OooO00o;
    }
}
