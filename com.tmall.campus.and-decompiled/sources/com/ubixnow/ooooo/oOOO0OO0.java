package com.ubixnow.ooooo;

import android.app.Application;
import android.content.Context;

/* JADX INFO: compiled from: OAIDFactory.java */
/* JADX INFO: loaded from: classes8.dex */
public final class oOOO0OO0 {
    private static oOO0O00O OooO00o;

    private oOOO0OO0() {
    }

    public static oOO0O00O OooO00o(Context context) {
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        oOO0O00O ooo0o00o = OooO00o;
        if (ooo0o00o != null) {
            return ooo0o00o;
        }
        oOO0O00O ooo0o00oOooO0O0 = OooO0O0(context);
        OooO00o = ooo0o00oOooO0O0;
        if (ooo0o00oOooO0O0 == null || !ooo0o00oOooO0O0.OooO00o()) {
            oOO0O00O ooo0o00oOooO0OO = OooO0OO(context);
            OooO00o = ooo0o00oOooO0OO;
            return ooo0o00oOooO0OO;
        }
        oOO0O0O0.OooO00o("Manufacturer interface has been found: " + OooO00o.getClass().getName());
        return OooO00o;
    }

    private static oOO0O00O OooO0O0(Context context) {
        if (oOO0O0O.OooO0oo() || oOO0O0O.OooOO0O()) {
            return new oOOO00(context);
        }
        if (oOO0O0O.OooO()) {
            return new oOOO00Oo(context);
        }
        if (oOO0O0O.OooOO0o()) {
            return new oOOO0O0o(context);
        }
        if (oOO0O0O.OooOOo() || oOO0O0O.OooOO0() || oOO0O0O.OooO0O0()) {
            return new oOOo0O00(context);
        }
        if (oOO0O0O.OooOOOo()) {
            return new oOOOOo0O(context);
        }
        if (oOO0O0O.OooOOo0()) {
            return new oOOo0000(context);
        }
        if (oOO0O0O.OooO00o()) {
            return new oOO0OO0O(context);
        }
        if (oOO0O0O.OooO0o()) {
            oOO ooo = new oOO(context);
            return ooo.OooO00o() ? ooo : new oOOO000o(context);
        }
        if (oOO0O0O.OooO0oO() || oOO0O0O.OooO0Oo()) {
            return new oOOO000o(context);
        }
        if (oOO0O0O.OooOOO() || oOO0O0O.OooOOO0()) {
            return new oOOOoo00(context);
        }
        if (oOO0O0O.OooO00o(context)) {
            return new oOO0OO(context);
        }
        if (oOO0O0O.OooO0OO()) {
            return new oOO0OOO(context);
        }
        if (oOO0O0O.OooO0o0()) {
            return new oOO0OoO0(context);
        }
        return null;
    }

    private static oOO0O00O OooO0OO(Context context) {
        oOOO00o0 oooo00o0 = new oOOO00o0(context);
        if (oooo00o0.OooO00o()) {
            oOO0O0O0.OooO00o("Mobile Security Alliance has been found: " + oOOO00o0.class.getName());
            return oooo00o0;
        }
        ooooO0O0 ooooo0o0 = new ooooO0O0(context);
        if (ooooo0o0.OooO00o()) {
            oOO0O0O0.OooO00o("Google Play Service has been found: " + ooooO0O0.class.getName());
            return ooooo0o0;
        }
        oOO0Oo00 ooo0oo00 = new oOO0Oo00();
        oOO0O0O0.OooO00o("OAID/AAID was not supported: " + oOO0Oo00.class.getName());
        return ooo0oo00;
    }
}
