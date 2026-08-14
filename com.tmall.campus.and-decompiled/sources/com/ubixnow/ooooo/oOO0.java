package com.ubixnow.ooooo;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: DeviceID.java */
/* JADX INFO: loaded from: classes8.dex */
public final class oOO0 implements oOO0O000 {
    private Application OooO00o;
    private String OooO0O0;

    /* JADX INFO: compiled from: DeviceID.java */
    public static class OooO0O0 {
        public static final oOO0 OooO00o = new oOO0();

        private OooO0O0() {
        }
    }

    public static String OooO00o() {
        String str = OooO0O0.OooO00o.OooO0O0;
        return str == null ? "" : str;
    }

    @Override // com.ubixnow.ooooo.oOO0O000
    public void OooO00o(Throwable th) {
    }

    private oOO0() {
    }

    public static void OooO00o(Context context, oOO0O000 ooo0o000) {
        oOOO0OO0.OooO00o(context).OooO00o(ooo0o000);
    }

    public static boolean OooO00o(Context context) {
        return oOOO0OO0.OooO00o(context).OooO00o();
    }

    @Override // com.ubixnow.ooooo.oOO0O000
    public void OooO00o(String str) {
        if (TextUtils.isEmpty(str)) {
            OooO00o(new oOO0O0("OAID is empty"));
        } else {
            this.OooO0O0 = str;
        }
    }
}
