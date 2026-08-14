package com.ubixnow.ooooo;

/* JADX INFO: compiled from: BannerCacheManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class OooO0O0 {
    private static OooO0O0 OooO00o;

    public static OooO0O0 OooO00o() {
        if (OooO00o == null) {
            synchronized (OooO0O0.class) {
                try {
                    if (OooO00o == null) {
                        OooO00o = new OooO0O0();
                    }
                } finally {
                }
            }
        }
        return OooO00o;
    }
}
