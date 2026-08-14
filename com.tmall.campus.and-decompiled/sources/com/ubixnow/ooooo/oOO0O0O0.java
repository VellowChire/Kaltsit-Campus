package com.ubixnow.ooooo;

import android.util.Log;

/* JADX INFO: compiled from: OAIDLog.java */
/* JADX INFO: loaded from: classes8.dex */
public final class oOO0O0O0 {
    private static final String OooO00o = "OAID";
    private static boolean OooO0O0 = false;

    private oOO0O0O0() {
    }

    public static void OooO00o() {
        OooO0O0 = true;
    }

    public static void OooO00o(Object obj) {
        if (OooO0O0) {
            if (obj == null) {
                obj = "<null>";
            }
            Log.d("OAID", obj.toString());
        }
    }
}
