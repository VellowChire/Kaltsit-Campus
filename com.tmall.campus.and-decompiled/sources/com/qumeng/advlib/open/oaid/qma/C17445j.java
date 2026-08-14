package com.qumeng.advlib.open.oaid.qma;

import android.annotation.SuppressLint;
import android.content.Context;
import com.qumeng.advlib.open.oaid.InterfaceC17429a;
import com.qumeng.advlib.open.oaid.InterfaceC17430b;
import com.qumeng.advlib.open.oaid.OAIDException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.j */
/* JADX INFO: loaded from: classes6.dex */
class C17445j implements InterfaceC17430b {

    /* JADX INFO: renamed from: a */
    private final Context f64971a;

    /* JADX INFO: renamed from: b */
    private Class<?> f64972b;

    /* JADX INFO: renamed from: c */
    private Object f64973c;

    @SuppressLint({"PrivateApi"})
    public C17445j(Context context) {
        this.f64971a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f64972b = cls;
            this.f64973c = cls.newInstance();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private String m76461b() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return (String) this.f64972b.getMethod("getOAID", Context.class).invoke(this.f64973c, this.f64971a);
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public boolean mo76412a() {
        return this.f64973c != null;
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public void mo76411a(InterfaceC17429a interfaceC17429a) {
        if (this.f64971a == null || interfaceC17429a == null) {
            return;
        }
        if (this.f64972b == null || this.f64973c == null) {
            interfaceC17429a.mo76407a(new OAIDException("Xiaomi IdProvider not exists"));
            return;
        }
        try {
            String strM76461b = m76461b();
            if (strM76461b == null || strM76461b.length() == 0) {
                throw new OAIDException("OAID query failed");
            }
            interfaceC17429a.mo76408a(strM76461b);
        } catch (Exception e) {
            interfaceC17429a.mo76407a(e);
        }
    }
}
