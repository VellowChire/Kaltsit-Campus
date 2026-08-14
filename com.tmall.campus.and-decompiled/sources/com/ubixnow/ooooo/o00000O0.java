package com.ubixnow.ooooo;

/* JADX INFO: compiled from: SplashCacheManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00000O0 {
    private static o00000O0 OooO00o;

    public static o00000O0 OooO00o() {
        if (OooO00o == null) {
            synchronized (o00000O0.class) {
                try {
                    if (OooO00o == null) {
                        OooO00o = new o00000O0();
                    }
                } finally {
                }
            }
        }
        return OooO00o;
    }
}
