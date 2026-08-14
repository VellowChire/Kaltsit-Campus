package com.ubixnow.ooooo;

import android.content.Context;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: compiled from: DBManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00OO {
    private static o00OO OooO00o;
    private static o00OOO0O OooO0O0;
    private static o00OOO00 OooO0OO;

    private o00OO() {
        if (BaseUtils.getContext() != null) {
            OooO00o(BaseUtils.getContext());
        }
    }

    public static o00OO OooO00o() {
        if (OooO00o == null) {
            OooO00o = new o00OO();
        }
        return OooO00o;
    }

    public synchronized String OooO0O0(String str) {
        try {
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return "";
        }
        return OooO0O0.OooO00o(str);
    }

    public synchronized void OooO00o(Context context) {
        OooO0O0 = new o00OOO0O(context);
        OooO0OO = new o00OOO00(context);
    }

    public synchronized void OooO00o(o0o0Oo o0o0oo) {
        try {
            OooO0O0.OooO00o(o0o0oo);
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public synchronized void OooO00o(o00OOO0 o00ooo0) {
        try {
            OooO0OO.OooO00o(o00ooo0);
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public synchronized void OooO00o(String... strArr) {
        try {
            OooO0OO.OooO00o(strArr);
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public synchronized String OooO00o(String str) {
        try {
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return "";
        }
        return OooO0OO.OooO00o(str);
    }
}
