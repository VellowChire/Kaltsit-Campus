package com.anythink.odopt.p222a.p223a.p224a;

import android.content.Context;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.odopt.p222a.InterfaceC5547a;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5549a {

    /* JADX INFO: renamed from: a */
    private String f20186a = C5549a.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public final void m17051a(Context context, final InterfaceC5547a interfaceC5547a) {
        if (context == null && interfaceC5547a != null) {
            interfaceC5547a.mo17048a("context is null");
        }
        new C5551c().m17063a(context, new InterfaceC5547a() { // from class: com.anythink.odopt.a.a.a.a.1
            @Override // com.anythink.odopt.p222a.InterfaceC5547a
            /* JADX INFO: renamed from: a */
            public final void mo17049a(String str, boolean z) {
                InterfaceC5547a interfaceC5547a2 = interfaceC5547a;
                if (interfaceC5547a2 != null) {
                    interfaceC5547a2.mo17049a(str, z);
                }
                C5160f.m14141a(str, "");
            }

            @Override // com.anythink.odopt.p222a.InterfaceC5547a
            /* JADX INFO: renamed from: a */
            public final void mo17048a(String str) {
                InterfaceC5547a interfaceC5547a2 = interfaceC5547a;
                if (interfaceC5547a2 != null) {
                    interfaceC5547a2.mo17048a(str);
                }
                C5160f.m14141a("", str);
            }
        });
    }
}
