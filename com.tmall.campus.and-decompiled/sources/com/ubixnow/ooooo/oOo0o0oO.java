package com.ubixnow.ooooo;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: compiled from: DbAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOo0o0oO {
    private static oOo0o0oO OooO00o;
    private final ooOOO0Oo OooO0O0;
    private oO0O0Oo0 OooO0OO;

    private oOo0o0oO(Context context, String str) {
        this.OooO0O0 = ooOOO0Oo.OooO00o(str);
        this.OooO0OO = new ooOOO00O(context.getApplicationContext());
    }

    public static oOo0o0oO OooO00o(Context context, String str) {
        if (OooO00o == null) {
            OooO00o = new oOo0o0oO(context, str);
        }
        return OooO00o;
    }

    public static oOo0o0oO OooO0O0() {
        oOo0o0oO ooo0o0oo = OooO00o;
        if (ooo0o0oo != null) {
            return ooo0o0oo;
        }
        throw new IllegalStateException("The static method getInstance(Context context, String packageName) should be called before calling getInstance()");
    }

    public int OooO0OO() {
        return this.OooO0OO.OooO0O0(this.OooO0O0.OooO());
    }

    public int OooO00o(JSONObject jSONObject) {
        int iOooO00o = this.OooO0OO.OooO00o(this.OooO0O0.OooO(), jSONObject);
        return iOooO00o == 0 ? this.OooO0OO.OooO0O0(this.OooO0O0.OooO()) : iOooO00o;
    }

    public void OooO00o() {
        this.OooO0OO.OooO00o(this.OooO0O0.OooO(), ooOOO0Oo.OooOoO);
    }

    public int OooO00o(String str) {
        this.OooO0OO.OooO00o(this.OooO0O0.OooO(), str);
        return this.OooO0OO.OooO0O0(this.OooO0O0.OooO());
    }

    public String[] OooO00o(String str, int i) {
        try {
            return this.OooO0OO.OooO00o(this.OooO0O0.OooO(), i);
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
            return null;
        }
    }
}
