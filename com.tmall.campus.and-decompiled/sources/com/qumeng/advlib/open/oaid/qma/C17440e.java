package com.qumeng.advlib.open.oaid.qma;

import android.app.Application;
import android.content.Context;
import com.qumeng.advlib.open.oaid.C17431c;
import com.qumeng.advlib.open.oaid.InterfaceC17430b;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17440e {

    /* JADX INFO: renamed from: a */
    private static InterfaceC17430b f64961a;

    private C17440e() {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC17430b m76453a(Context context) {
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        InterfaceC17430b interfaceC17430b = f64961a;
        if (interfaceC17430b != null) {
            return interfaceC17430b;
        }
        InterfaceC17430b interfaceC17430bM76454b = m76454b(context);
        f64961a = interfaceC17430bM76454b;
        if (interfaceC17430bM76454b != null && interfaceC17430bM76454b.mo76412a()) {
            return f64961a;
        }
        InterfaceC17430b interfaceC17430bM76455c = m76455c(context);
        f64961a = interfaceC17430bM76455c;
        return interfaceC17430bM76455c;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC17430b m76454b(Context context) {
        if (C17431c.m76417d()) {
            return new C17438c(context);
        }
        if (C17431c.m76423j() || C17431c.m76418e() || C17431c.m76414a()) {
            return new C17445j(context);
        }
        if (C17431c.m76421h()) {
            return new C17443h(context);
        }
        if (C17431c.m76422i()) {
            return new C17444i(context);
        }
        if (C17431c.m76416c() || C17431c.m76415b()) {
            return new C17437b(context);
        }
        if (C17431c.m76420g() || C17431c.m76419f()) {
            return new C17442g(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC17430b m76455c(Context context) {
        C17439d c17439d = new C17439d(context);
        return c17439d.mo76412a() ? c17439d : new C17436a();
    }
}
