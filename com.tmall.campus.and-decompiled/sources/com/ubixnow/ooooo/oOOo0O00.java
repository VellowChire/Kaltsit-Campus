package com.ubixnow.ooooo;

import android.annotation.SuppressLint;
import android.content.Context;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: XiaomiImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOOo0O00 implements oOO0O00O {
    private final Context OooO00o;
    private Class<?> OooO0O0;
    private Object OooO0OO;

    @SuppressLint({"PrivateApi"})
    public oOOo0O00(Context context) {
        this.OooO00o = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.OooO0O0 = cls;
            this.OooO0OO = cls.newInstance();
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
        }
    }

    private String OooO0O0() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return (String) this.OooO0O0.getMethod("getOAID", Context.class).invoke(this.OooO0OO, this.OooO00o);
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        return this.OooO0OO != null;
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public void OooO00o(oOO0O000 ooo0o000) {
        if (this.OooO00o == null || ooo0o000 == null) {
            return;
        }
        if (this.OooO0O0 == null || this.OooO0OO == null) {
            ooo0o000.OooO00o(new oOO0O0("Xiaomi IdProvider not exists"));
            return;
        }
        try {
            String strOooO0O0 = OooO0O0();
            if (strOooO0O0 == null || strOooO0O0.length() == 0) {
                throw new oOO0O0("OAID query failed");
            }
            oOO0O0O0.OooO00o("OAID query success: " + strOooO0O0);
            ooo0o000.OooO00o(strOooO0O0);
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
            ooo0o000.OooO00o(e);
        }
    }
}
