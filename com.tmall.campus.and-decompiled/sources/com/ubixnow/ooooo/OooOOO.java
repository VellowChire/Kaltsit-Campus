package com.ubixnow.ooooo;

/* JADX INFO: compiled from: InterstitalCacheManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class OooOOO {
    private static OooOOO OooO00o;

    public static OooOOO OooO00o() {
        if (OooO00o == null) {
            synchronized (OooOOO.class) {
                try {
                    if (OooO00o == null) {
                        OooO00o = new OooOOO();
                    }
                } finally {
                }
            }
        }
        return OooO00o;
    }
}
